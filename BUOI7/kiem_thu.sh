#!/usr/bin/env bash
# Biên dịch từng thư mục VD*/ rồi kiểm thử VD1..VD6 (VD07-1..VD07-6) của Buổi 7.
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

# ---------- VD1: DatagramPacket (VD07-1) ----------
B1=VD1/bin
out=$(run_limited 10 "$B1" VD1_1 2>&1)
check "VD1-1: in Address, Port 7, Length 12, Hello Hutech" \
  "$(grep -c '^Address: www.hutech.edu.vn/' <<< "$out")-$(grep -c '^Port: 7$' <<< "$out")-$(grep -c '^Length: 12$' <<< "$out")-$(grep -c '^Hello Hutech$' <<< "$out")" \
  "1-1-1-1"

out=$(printf 'https://vnexpress.net\n2000\n' | run_limited 10 "$B1" VD1_1_MR 2>&1)
check "VD1-1-MR: nhap URL va UDP Port, in Web Port 443 va ho ten" \
  "$(grep -c 'Address: vnexpress.net/' <<< "$out")-$(grep -c '^Web Port: 443$' <<< "$out")-$(grep -c '^UDP Port: 2000$' <<< "$out")-$(grep -c '^Nguyen Ngoc Tinh$' <<< "$out")" \
  "1-1-1-1"

# ---------- VD2: UDP Client/Server chữ in hoa (VD07-2) ----------
B2=VD2/bin
java -cp "$B2" VD2_1_Server > "$TMP/vd2-base.log" 2>&1 &
SPID=$!; sleep 0.4
out=$(printf 'hello\n' | run_limited 5 "$B2" VD2_1_Client 2>&1 | tr -d '\000')
stop_server
check "VD2-1: hello -> FROM SERVER: HELLO (cong 9876)" \
  "$(grep -c '^FROM SERVER: HELLO$' <<< "$out")" 1

java -cp "$B2" VD2_1_Server_MR > "$TMP/vd2-mr.log" 2>&1 &
SPID=$!; sleep 0.4
out=$(printf 'hello udp\n' | run_limited 5 "$B2" VD2_1_Client_MR 2>&1)
sleep 0.2
stop_server
check "VD2-1-MR: cong 8000 Server/Client in dung mau" \
  "$(grep -c '^-Đang lắng nghe từ cổng 8000$' "$TMP/vd2-mr.log")-$(grep -c '^-Kết quả xử lý: HELLO UDP$' "$TMP/vd2-mr.log")-$(grep -c -- '-Kết quả nhận được: HELLO UDP$' <<< "$out")" \
  "1-1-1"

# ---------- VD3: UDP Chat 2 chiều (VD07-3, cổng 8888) ----------
B3=VD3/bin
{ printf 'Minh nghe day\nbye\n'; } | java -cp "$B3" VD3_1_Server > "$TMP/vd3-s.log" 2>&1 &
SPID=$!; sleep 0.4
out=$(printf 'Chao ban\nbye\n' | run_limited 5 "$B3" VD3_1_Client 2>&1)
sleep 0.2
stop_server
check "VD3-1: chat 2 chieu qua UDP cong 8888" \
  "$(grep -c 'Server connect port 8888' "$TMP/vd3-s.log")-$(grep -c 'Client: Chao ban' "$TMP/vd3-s.log")-$(grep -c 'Server: Minh nghe day' <<< "$out")" \
  "1-1-1"

# ---------- VD4: UDP Port Scanner (VD07-4) ----------
B4=VD4/bin
out=$(printf '53000\n53010\n' | run_limited 10 "$B4" VD4_1_MR 2>&1)
check "VD4-1-MR: quet khoang cong 53000..53010 va thong ke" \
  "$(grep -c 'Tong cong khong bind duoc: [0-9]\+' <<< "$out")" 1

# ---------- VD5: UDP Server đa tuyến (VD07-5, cổng 9877) ----------
B5=VD5/bin
java -cp "$B5" VD5_1_Server > "$TMP/vd5-s.log" 2>&1 &
SPID=$!; sleep 0.4
out1=$(printf 'cntt-hutech\nexit\n' | run_limited 5 "$B5" VD5_1_Client 2>&1)
out2=$(printf 'lap trinh mang\nexit\n' | run_limited 5 "$B5" VD5_1_Client 2>&1)
sleep 0.2
stop_server
check "VD5-1: Server da tuyen xu ly 2 Client" \
  "$(grep -c 'Server tra loi: CNTT-HUTECH' <<< "$out1")-$(grep -c 'Server tra loi: LAP TRINH MANG' <<< "$out2")-$(grep -c 'Da xu ly va tra loi cho' "$TMP/vd5-s.log")" \
  "1-1-2"

java -cp "$B5" VD5_1_Server_MR > "$TMP/vd5-mr-s.log" 2>&1 &
SPID=$!; sleep 0.4
out=$(printf '\n\nhello lan\nexit\n' | run_limited 5 "$B5" VD5_1_Client_MR 2>&1)
sleep 0.2
stop_server
check "VD5-1-MR: nhap IP/port mac dinh va nhan ket qua" \
  "$(grep -c '^Server IP: ' "$TMP/vd5-mr-s.log")-$(grep -c 'Server tra loi: HELLO LAN' <<< "$out")" \
  "1-1"

# ---------- VD6: FTP qua UDP (VD07-6, cổng 9878) ----------
B6=VD6/bin
java -cp "$B6" VD6_1_Server > "$TMP/vd6-s.log" 2>&1 &
SPID=$!; sleep 0.4
out_err=$(printf 'khong_ton_tai.txt\n' | run_limited 5 "$B6" VD6_1_Client 2>&1)
stop_server
check "VD6-1: file khong ton tai bao LOI" \
  "$(grep -c 'LOI: Khong tim thay tap tin!' <<< "$out_err")" 1

# Chạy Server và Client trong thư mục VD6 để tên file không chứa dấu /
(cd VD6 && exec java -cp bin VD6_1_Server) > "$TMP/vd6-s2.log" 2>&1 &
SPID=$!; sleep 0.4
out_ok=$(cd VD6 && printf 'mau_ftp.txt\n' | run_limited 5 bin VD6_1_Client 2>&1)
stop_server
check "VD6-1: tai mau_ftp.txt va luu nhan_mau_ftp.txt" \
  "$(grep -c 'Da nhan va luu thanh cong: nhan_mau_ftp.txt' <<< "$out_ok")-$(cmp -s VD6/mau_ftp.txt VD6/nhan_mau_ftp.txt && echo ok || echo sai)" \
  "1-ok"
rm -f VD6/nhan_mau_ftp.txt

# Bản mở rộng: upload file từ Client lên Server
rm -rf nhan_upload
java -cp "$B6" VD6_1_Server_MR > "$TMP/vd6-mr-s.log" 2>&1 &
SPID=$!; sleep 0.4
out_up=$(printf 'VD6/mau_ftp.txt\n' | run_limited 5 "$B6" VD6_1_Client_MR 2>&1)
sleep 0.2
stop_server
check "VD6-1-MR: Client upload mau_ftp.txt len Server" \
  "$(grep -c 'Da gui file mau_ftp.txt len server!' <<< "$out_up")-$(grep -c 'Da nhan file mau_ftp.txt va luu tai nhan_upload' "$TMP/vd6-mr-s.log")-$(cmp -s VD6/mau_ftp.txt nhan_upload/mau_ftp.txt && echo ok || echo sai)" \
  "1-1-ok"
rm -rf nhan_upload

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
