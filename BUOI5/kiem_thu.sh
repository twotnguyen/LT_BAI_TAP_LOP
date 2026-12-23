#!/usr/bin/env bash
# Biên dịch từng thư mục VD*/ rồi kiểm thử các ví dụ của Buổi 5.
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

B=VD1/bin

# ---------- VD1-1 (đề: TCPTimeClient) ----------
out=$(run_limited 15 "$B" VD1_1 2>&1)
check "VD1-1: ket noi time.nist.gov in ngay gio" \
  "$(grep -cE '^(Mon|Tue|Wed|Thu|Fri|Sat|Sun) ' <<< "$out")" 1

out=$(run_limited 10 "$B" VD1_1 "ten mien loi!" 2>&1)
check "VD1-1: host loi bao Unable to communicate with server." \
  "$(grep -c '^Unable to communicate with server\.$' <<< "$out")" 1

# ---------- VD1-1-MR (mở rộng) ----------
sleep 7
out=$(run_limited 15 "$B" VD1_1_MR 2>&1)
check "VD1-1-MR: in so giay va ngay gio giai ma" \
  "$(grep -cE '^Ket qua nhan duoc la: [0-9]+$' <<< "$out")-$(grep -cE '^Giai ma ngay gio: (Mon|Tue|Wed|Thu|Fri|Sat|Sun) ' <<< "$out")" \
  "1-1"

out=$(run_limited 10 "$B" VD1_1_MR "ten mien loi!" 2>&1)
check "VD1-1-MR: host loi bao Unable to communicate with server." \
  "$(grep -c '^Unable to communicate with server\.$' <<< "$out")" 1

# ---------- VD2: Daytime Protocol (RFC867) ----------
B2=VD2/bin
sleep 7
out=$(run_limited 15 "$B2" VD2_1 2>&1)
check "VD2-1: ket noi time.nist.gov cong 13 in thoi gian NIST" \
  "$(grep -cE '^It is .+UTC\(NIST\).* at time\.nist\.gov$' <<< "$out")" 1

# ---------- VD2-1-MR ----------
sleep 7
out=$(run_limited 15 "$B2" VD2_1_MR 2>&1)
check "VD2-1-MR: in ket qua NIST va giai ma dd/MM/yyyy HH:mm:ss" \
  "$(grep -cE '^Ket qua nhan duoc la: .+UTC\(NIST\)' <<< "$out")-$(grep -cE '^Giai ma ngay gio: [0-9]{2}/[0-9]{2}/[0-9]{4} [0-9]{2}:[0-9]{2}:[0-9]{2}$' <<< "$out")" \
  "1-1"

# ---------- VD3: Thông tin Socket (cổng 80) ----------
B3=VD3/bin
out=$(printf 'hutech.edu.vn\n' | run_limited 15 "$B3" VD3_1 2>&1)
check "VD3-1: hutech.edu.vn in thong tin cuc bo va dich cong 80" \
  "$(grep -c 'Dia chi cuc bo: ' <<< "$out")-$(grep -c 'Cong cuc bo: ' <<< "$out")-$(grep -c 'Cong may dich: 80' <<< "$out")" \
  "1-1-1"

out=$(printf 'ten mien loi!\n' | run_limited 10 "$B3" VD3_1 2>&1)
check "VD3-1: ten mien loi bao Khong tim thay may chu!" \
  "$(grep -c 'Khong tim thay may chu!' <<< "$out")" 1

out=$(printf 'hutech.edu.vn\n' | run_limited 15 "$B3" VD3_1_MR 2>&1)
check "VD3-1-MR: in them Dia chi IP WAN" \
  "$(grep -cE '^Dia chi IP WAN: [0-9]+\.[0-9]+\.[0-9]+\.[0-9]+$' <<< "$out")-$(grep -c 'Cong may dich: 80' <<< "$out")" \
  "1-1"

# ---------- VD4: TCP Client/Server chuyển chữ in hoa (cổng 2007) ----------
B4=VD4/bin
SLOG=$(mktemp)
java -cp "$B4" VD4_1_Server > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(printf 'chao ban\nexit\n' | run_limited 5 "$B4" VD4_1_Client 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
check "VD4-1: Client nhan CHAO BAN tu Server" \
  "$(grep -c 'Server connected !' <<< "$out")-$(grep -c '^CHAO BAN$' <<< "$out")" \
  "1-1"

java -cp "$B4" VD4_1_Server_MR > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(printf 'chao ban\nexit\n' | run_limited 5 "$B4" VD4_1_Client_MR 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
slog=$(cat "$SLOG"); rm -f "$SLOG"
check "VD4-1-MR: Server va Client hien thi chi tiet" \
  "$(grep -c 'Server listening\.\.\.' <<< "$slog")-$(grep -c 'Da nhan chuoi: chao ban' <<< "$slog")-$(grep -c 'Nhan phan hoi tu server: CHAO BAN' <<< "$out")" \
  "1-1-1"

# ---------- VD5: TCP Client/Server tính toán 2 số (cổng 1234) ----------
B5=VD5/bin
SLOG=$(mktemp)
java -cp "$B5" VD5_1_Server > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(printf '12\n5\n+\n' | run_limited 5 "$B5" VD5_1_Client 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
check "VD5-1: 12 + 5 = 17" "$(grep -c 'Ket qua: 17$' <<< "$out")" 1

java -cp "$B5" VD5_1_Server_MR > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(printf 'abc\n12\n5\n?\n+\n' | run_limited 5 "$B5" VD5_1_Client_MR 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
slog=$(cat "$SLOG"); rm -f "$SLOG"
check "VD5-1-MR: kiem soat loi nhap va in ket qua Server/Client" \
  "$(grep -c 'Gia tri khong hop le!' <<< "$out")-$(grep -c 'Phep toan khong hop le!' <<< "$out")-$(grep -c 'Nhan ket qua: 17$' <<< "$out")-$(grep -c 'Ket qua tinh toan: 17$' <<< "$slog")" \
  "1-1-1-1"

# ---------- VD6: TCP Time Server/Client nội bộ (cổng 2021) ----------
B6=VD6/bin
SLOG=$(mktemp)
java -cp "$B6" VD6_1_Server > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(run_limited 5 "$B6" VD6_1_Client 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
slog=$(cat "$SLOG")
check "VD6-1: Server gui ngay gio va Client nhan duoc" \
  "$(grep -c 'Server is listening on port 2021' <<< "$slog")-$(grep -c 'New client connected' <<< "$slog")-$(grep -cE '^(Mon|Tue|Wed|Thu|Fri|Sat|Sun) ' <<< "$out")" \
  "1-1-1"

java -cp "$B6" VD6_1_Server_MR > "$SLOG" 2>&1 &
SPID=$!; sleep 0.5
out=$(run_limited 5 "$B6" VD6_1_Client_MR 2>&1)
kill $SPID 2>/dev/null; wait $SPID 2>/dev/null
slog=$(cat "$SLOG"); rm -f "$SLOG"
check "VD6-1-MR: Server in Hien tai la va Client in Du lieu nhan duoc" \
  "$(grep -c '^Hien tai la: ' <<< "$slog")-$(grep -c '^Du lieu nhan duoc: ' <<< "$out")" \
  "1-1"

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
