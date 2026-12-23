#!/usr/bin/env bash
# Biên dịch và kiểm thử VD6-1 (đề + mở rộng) của Buổi 6.
cd "$(dirname "$0")" || exit 1
shopt -s nullglob

PASS=0; FAIL=0
check() {  # $1 = tên kiểm tra, $2 = kết quả thực tế, $3 = kết quả mong đợi
  if [ "$2" == "$3" ]; then
    PASS=$((PASS+1)); echo "PASS  $1"
  else
    FAIL=$((FAIL+1)); echo "FAIL  $1 (co: '$2', mong doi: '$3')"
  fi
}
run_limited() {
  local t="$1" cp="$2" cls="$3"
  shift 3
  perl -e 'alarm shift; exec @ARGV' "$t" java -cp "$cp" "$cls" "$@"
}
wait_log() {  # $1 = file, $2 = regex, $3 = số dòng tối thiểu (mặc định 1)
  local file="$1" pattern="$2" want="${3:-1}" i
  for i in $(seq 1 50); do
    [ "$(grep -cE "$pattern" "$file" 2>/dev/null)" -ge "$want" ] && return 0
    sleep 0.1
  done
  return 1
}
port_busy() {
  lsof -nP -iTCP:"$1" -sTCP:LISTEN >/dev/null 2>&1
}

TMP=$(mktemp -d)
SPID=""
stop_server() {
  if [ -n "$SPID" ]; then
    kill "$SPID" 2>/dev/null
    wait "$SPID" 2>/dev/null
    SPID=""
  fi
}
trap 'stop_server; rm -rf "$TMP"' EXIT

# ---------- Biên dịch mọi thư mục VD*/ ----------
for d in VD*/; do
  d=${d%/}
  rm -rf "$d/bin"; mkdir -p "$d/bin"
  if javac -encoding UTF-8 -d "$d/bin" "$d"/*.java 2>/dev/null; then
    check "$d: bien dich duoc" ok ok
  else
    check "$d: bien dich duoc" loi ok
  fi
done

B=VD6/bin

# ---------- VD6-1: TCP Echo Server/Client cổng 2008 ----------
SLOG="$TMP/base-server.log"
started=0
if ! port_busy 2008; then
  java -cp "$B" VD6_1_Server > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^TCP/Server : ' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  { printf 'tien trinh 1\n'; sleep 3; printf 'exit\n'; } | run_limited 10 "$B" VD6_1_Client > "$TMP/base-c1.log" 2>&1 &
  C1=$!
  wait_log "$TMP/base-c1.log" '^Received: TIEN TRINH 1$' || true
  printf 'tien trinh 2\nexit\n' | run_limited 10 "$B" VD6_1_Client > "$TMP/base-c2.log" 2>&1 &
  C2=$!
  concurrent=0
  for i in $(seq 1 15); do
    if grep -q '^Received: TIEN TRINH 2$' "$TMP/base-c2.log" 2>/dev/null; then
      concurrent=1
      break
    fi
    sleep 0.1
  done
  check "VD6-1-Server: xu ly Client 2 khi Client 1 con mo" "$concurrent" 1
  wait "$C2"; RC2=$?
  wait "$C1"; RC1=$?
  wait_log "$SLOG" '^From: Socket\[' 2 || true
  wait_log "$SLOG" '^\.\.\.\.Server is waiting\.\.\.$' 4 || true
  stop_server

  check "VD6-1-Server: in thong tin may va cong 2008" \
    "$(grep -cE '^TCP/Server : .+ ,Port 2008$' "$SLOG")" 1
  check "VD6-1-Server: phuc vu 2 Client, moi Client mot Serving" \
    "$(grep -c '^Serving: Socket\[' "$SLOG")" 2
  check "VD6-1-Server: in waiting sau moi lan nhan chuoi va ket thuc" \
    "$(grep -c '^\.\.\.\.Server is waiting\.\.\.$' "$SLOG")" 4
  check "VD6-1-Server: nhan va tra ket qua cua ca 2 Client" \
    "$(grep -c '^Received: tien trinh 1$' "$SLOG")-$(grep -c '^Received: tien trinh 2$' "$SLOG")-$(grep -c '^From: Socket\[' "$SLOG")" \
    "1-1-2"
  check "VD6-1-Client: in socket va loi nhac nhap chuoi" \
    "$(grep -cE '^socket = Socket\[addr=localhost/127\.0\.0\.1,port=2008,localport=[0-9]+\]$' "$TMP/base-c1.log")-$(grep -c '^Nhap chuoi (exit de ket thuc):$' "$TMP/base-c1.log")" \
    "1-2"
  check "VD6-1-Client 1: nhan dung chu hoa cua minh" \
    "$(grep -c '^Received: TIEN TRINH 1$' "$TMP/base-c1.log")-$(grep -c 'TIEN TRINH 2' "$TMP/base-c1.log")" \
    "1-0"
  check "VD6-1-Client 2: nhan dung chu hoa cua minh" \
    "$(grep -c '^Received: TIEN TRINH 2$' "$TMP/base-c2.log")-$(grep -c 'TIEN TRINH 1' "$TMP/base-c2.log")" \
    "1-0"
  check "VD6-1-Client: thoat khi nhap exit" "$RC1-$RC2" "0-0"
else
  check "VD6-1-Server: khoi dong va bind cong 2008 (cong phai trong)" loi ok
  stop_server
fi

# ---------- VD6-1-MR: Server cổng 100, Client nhập IP/port ----------
SLOG="$TMP/mr-server.log"
started=0
if ! port_busy 100; then
  java -cp "$B" VD6_1_Server_MR > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^Server đang lắng nghe tại cổng 100$' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  { printf ' 127.0.0.1 \n 100 \ntien trinh 1\n'; sleep 3; printf 'exit\n'; } | run_limited 10 "$B" VD6_1_Client_MR > "$TMP/mr-c1.log" 2>&1 &
  C1=$!
  wait_log "$TMP/mr-c1.log" 'Nhận kết quả: TIEN TRINH 1' || true
  printf '127.0.0.1\n100\ntien trinh 2\nexit\n' | run_limited 10 "$B" VD6_1_Client_MR > "$TMP/mr-c2.log" 2>&1 &
  C2=$!
  concurrent=0
  for i in $(seq 1 15); do
    if grep -q 'Nhận kết quả: TIEN TRINH 2' "$TMP/mr-c2.log" 2>/dev/null; then
      concurrent=1
      break
    fi
    sleep 0.1
  done
  check "VD6-1-Server-MR: xu ly Client 2 khi Client 1 con mo" "$concurrent" 1
  wait "$C2"; RC2=$?
  wait "$C1"; RC1=$?
  wait_log "$SLOG" '^Server đang lắng nghe tại cổng 100$' 3 || true
  stop_server

  check "VD6-1-Server-MR: in ten/IP va lang nghe cong 100" \
    "$(grep -cE '^Server: .+ / .+$' "$SLOG")-$(grep -c '^Server đang lắng nghe tại cổng 100$' "$SLOG")" \
    "1-3"
  check "VD6-1-Server-MR: nhan 2 Client kem ten/IP/port" \
    "$(grep -cE '^Nhận yêu cầu từ: client \(.+ / 127\.0\.0\.1 / [0-9]+\)$' "$SLOG")" 2
  check "VD6-1-Server-MR: xu ly dung chuoi cua ca 2 Client" \
    "$(grep -c '^Chuỗi nhận được: tien trinh 1$' "$SLOG")-$(grep -c '^Chuỗi nhận được: tien trinh 2$' "$SLOG")-$(grep -c '^KQ xử lý: TIEN TRINH 1$' "$SLOG")-$(grep -c '^KQ xử lý: TIEN TRINH 2$' "$SLOG")" \
    "1-1-1-1"
  check "VD6-1-Client-MR: in Client, nhap IP/port va bao da ket noi" \
    "$(grep -cE '^Client <.+ / .+ / [0-9]+>$' "$TMP/mr-c1.log")-$(grep -c 'Nhập IP Server:' "$TMP/mr-c1.log")-$(grep -c 'Nhập port Server:' "$TMP/mr-c1.log")-$(grep -cE '^Đã kết nối Server <.+ / 127\.0\.0\.1 / Port 100>$' "$TMP/mr-c1.log")" \
    "1-1-1-1"
  check "VD6-1-Client-MR 1: nhan dung ket qua cua minh" \
    "$(grep -c 'Nhận kết quả: TIEN TRINH 1' "$TMP/mr-c1.log")-$(grep -c 'TIEN TRINH 2' "$TMP/mr-c1.log")" \
    "1-0"
  check "VD6-1-Client-MR 2: nhan dung ket qua cua minh" \
    "$(grep -c 'Nhận kết quả: TIEN TRINH 2' "$TMP/mr-c2.log")-$(grep -c 'TIEN TRINH 1' "$TMP/mr-c2.log")" \
    "1-0"
  check "VD6-1-Client-MR: thoat khi nhap exit" "$RC1-$RC2" "0-0"
else
  check "VD6-1-Server-MR: khoi dong va bind cong 100 (cong phai trong)" loi ok
  stop_server
fi

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
