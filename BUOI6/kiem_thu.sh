#!/usr/bin/env bash
# Biên dịch từng thư mục VD*/ rồi kiểm thử VD1 (VD06-1) và VD2 (VD06-2) của Buổi 6.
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

# ---------- VD1: TCP Echo Server/Client đa tiến trình (VD06-1) ----------
B1=VD1/bin

# Bản đề - cổng 2008
SLOG="$TMP/vd1-base-server.log"
started=0
if ! port_busy 2008; then
  java -cp "$B1" VD1_1_Server > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^TCP/Server : ' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  { printf 'tien trinh 1\n'; sleep 2; printf 'exit\n'; } | run_limited 10 "$B1" VD1_1_Client > "$TMP/vd1-base-c1.log" 2>&1 &
  C1=$!
  wait_log "$TMP/vd1-base-c1.log" '^Received: TIEN TRINH 1$' || true
  printf 'tien trinh 2\nexit\n' | run_limited 10 "$B1" VD1_1_Client > "$TMP/vd1-base-c2.log" 2>&1 &
  C2=$!
  concurrent=0
  for i in $(seq 1 15); do
    if grep -q '^Received: TIEN TRINH 2$' "$TMP/vd1-base-c2.log" 2>/dev/null; then
      concurrent=1
      break
    fi
    sleep 0.1
  done
  check "VD1-1-Server: xu ly Client 2 khi Client 1 con mo" "$concurrent" 1
  wait "$C2" 2>/dev/null || true
  wait "$C1" 2>/dev/null || true
  wait_log "$SLOG" '^Disconnected with\.\.' 2 || true
  stop_server

  check "VD1-1-Server: in thong tin may va cong 2008" \
    "$(grep -cE '^TCP/Server : .+ ,Port 2008$' "$SLOG")" 1
  check "VD1-1-Server: phuc vu 2 Client va tra ket qua" \
    "$(grep -c '^Serving: Socket\[' "$SLOG")-$(grep -c '^Received: tien trinh 1$' "$SLOG")-$(grep -c '^Received: tien trinh 2$' "$SLOG")" \
    "2-1-1"
  check "VD1-1-Client: nhan dung TIEN TRINH 1 va thoat" \
    "$(grep -c '^Received: TIEN TRINH 1$' "$TMP/vd1-base-c1.log")-$(grep -c '^EOF\.\.\.exit$' "$TMP/vd1-base-c1.log")" \
    "1-1"
else
  check "VD1-1-Server: cong 2008 dang ban" ban ranh
fi

# Bản mở rộng - cổng 100
SLOG="$TMP/vd1-mr-server.log"
started=0
if ! port_busy 100; then
  java -cp "$B1" VD1_1_Server_MR > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^Server đang lắng nghe tại cổng 100$' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  { printf '127.0.0.1\n100\ntien trinh 1\n'; sleep 2; printf 'exit\n'; } | run_limited 10 "$B1" VD1_1_Client_MR > "$TMP/vd1-mr-c1.log" 2>&1 &
  C1=$!
  wait_log "$TMP/vd1-mr-c1.log" 'Nhận kết quả: TIEN TRINH 1' || true
  printf '127.0.0.1\n100\ntien trinh 2\nexit\n' | run_limited 10 "$B1" VD1_1_Client_MR > "$TMP/vd1-mr-c2.log" 2>&1 &
  C2=$!
  concurrent=0
  for i in $(seq 1 15); do
    if grep -q 'Nhận kết quả: TIEN TRINH 2' "$TMP/vd1-mr-c2.log" 2>/dev/null; then
      concurrent=1
      break
    fi
    sleep 0.1
  done
  check "VD1-1-Server-MR: xu ly dong thoi 2 Client cong 100" "$concurrent" 1
  wait "$C2" 2>/dev/null || true
  wait "$C1" 2>/dev/null || true
  wait_log "$SLOG" '^KQ xử lý: TIEN TRINH 2$' || true
  stop_server

  check "VD1-1-Server-MR: in thong tin Server/Client va KQ" \
    "$(grep -c '^Server: ' "$SLOG")-$(grep -c '^Nhận yêu cầu từ: client' "$SLOG")-$(grep -c '^KQ xử lý: TIEN TRINH 1$' "$SLOG")-$(grep -c '^KQ xử lý: TIEN TRINH 2$' "$SLOG")" \
    "1-2-1-1"
  check "VD1-1-Client-MR: nhap IP/port va nhan dung ket qua" \
    "$(grep -c '^Client <' "$TMP/vd1-mr-c1.log")-$(grep -c '^Đã kết nối Server <' "$TMP/vd1-mr-c1.log")-$(grep -c 'Nhận kết quả: TIEN TRINH 1' "$TMP/vd1-mr-c1.log")" \
    "1-1-1"
else
  check "VD1-1-Server-MR: khoi dong cong 100 (co the can sudo)" loi ok
fi

# ---------- VD2: Tuần tự hóa đối tượng ArrayObject (VD06-2, cổng 1234) ----------
B2=VD2/bin

# Bản đề
SLOG="$TMP/vd2-base-server.log"
started=0
if ! port_busy 1234; then
  java -cp "$B2" VD2_1_Server > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^Server running on port 1234$' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  out=$(run_limited 10 "$B2" VD2_1_Client 2>&1)
  wait_log "$SLOG" '^Accepting a connection from:' || true
  stop_server

  check "VD2-1: Client nhan mang 7 so 15" \
    "$(grep -c '^The result received from server\.\.\.$' <<< "$out")-$(grep -c '^15 15 15 15 15 15 15' <<< "$out")" \
    "1-1"
  check "VD2-1-Server: in thong tin ket noi cong 1234" \
    "$(grep -c '^Accepting a connection from:' "$SLOG")" 1
else
  check "VD2-1-Server: cong 1234 dang ban" ban ranh
fi

# Bản mở rộng
SLOG="$TMP/vd2-mr-server.log"
started=0
if ! port_busy 1234; then
  java -cp "$B2" VD2_1_Server_MR > "$SLOG" 2>&1 &
  SPID=$!
  if wait_log "$SLOG" '^Server running on port 1234$' && kill -0 "$SPID" 2>/dev/null; then
    started=1
  fi
fi
if [ "$started" = 1 ]; then
  out=$(printf '5\n' | run_limited 10 "$B2" VD2_1_Client_MR 2>&1)
  wait_log "$SLOG" '^Đã gửi cho Client$' || true
  stop_server

  m1=$(grep 'Sinh mảng 1 ngẫu nhiên gồm 5 phần tử:' <<< "$out" | sed 's/.*: //')
  m2=$(grep 'Sinh mảng 2 ngẫu nhiên gồm 5 phần tử:' <<< "$out" | sed 's/.*: //')
  got=$(grep 'Kết quả nhận được:' <<< "$out" | sed 's/.*: //')
  exp=$(awk -F, -v a="$m1" -v b="$m2" 'BEGIN{split(a,x,",");split(b,y,",");for(i=1;i<=5;i++){printf "%s%d",(i>1?",":""),x[i]*y[i]}}')
  check "VD2-1-MR: tich tung phan tu dung giua Client va Server" \
    "$([ "$got" = "$exp" ] && [ -n "$got" ] && echo ok || echo "sai:$got!=$exp")-$(grep -c '^Đã gửi cho Client$' "$SLOG")" \
    "ok-1"
  check "VD2-1-Server-MR: in du 2 mang va ket qua" \
    "$(grep -c "^Nhận mảng 1: $m1$" "$SLOG")-$(grep -c "^Nhận mảng 2: $m2$" "$SLOG")-$(grep -c "^Kết quả tính toán: $exp$" "$SLOG")" \
    "1-1-1"
else
  check "VD2-1-Server-MR: cong 1234 dang ban" ban ranh
fi

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
