#!/usr/bin/env bash
# Biên dịch tất cả bài vào bin/ rồi kiểm thử từng bài.
# Dữ liệu test là tiếng Việt có dấu; các bài đọc theo byte UTF-8 nên kết quả mong đợi tính theo byte (od/awk).
cd "$(dirname "$0")" || exit 1
rm -rf bin && mkdir bin
javac -encoding UTF-8 -d bin *.java || exit 1

PASS=0; FAIL=0
TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT

VN='Nguyễn Ngọc Tình'

# check <tên> <thực tế> <mong đợi>
check() {
  if [ "$2" == "$3" ]; then
    PASS=$((PASS+1)); echo "PASS  $1"
  else
    FAIL=$((FAIL+1)); echo "FAIL  $1"
    diff <(printf '%s\n' "$3") <(printf '%s\n' "$2") | sed 's/^/      /'
  fi
}
# expect_error <tên> <lệnh...>: lệnh phải thoát với mã khác 0
expect_error() {
  local name=$1; shift
  if "$@" >/dev/null 2>&1; then FAIL=$((FAIL+1)); echo "FAIL  $name (lẽ ra phải lỗi)"
  else PASS=$((PASS+1)); echo "PASS  $name"; fi
}
# bỏ chữ nhắc nhập (in không xuống dòng) để so sánh
strip() { sed -E 's/Nhap [^:]*: //g'; }
# tham chiếu: từng byte UTF-8 của một chuỗi, mỗi byte một dòng
bytes_of() { printf '%s' "$1" | od -An -v -tu1 | tr -s ' ' '\n' | sed '/^$/d'; }
# tham chiếu: số lượng chữ hoa / thường / khoảng trắng / khác, tính theo byte
counts_of() {
  bytes_of "$1" | awk '{b=$1; if(b>=65&&b<=90)h++; else if(b>=97&&b<=122)t++; else if(b==32)s++; else k++}
    END{printf "%-20s%d\n", "So chu hoa:", h+0; printf "%-20s%d\n", "So chu thuong:", t+0;
        printf "%-20s%d\n", "So khoang trang:", s+0; printf "%-20s%d\n", "So ky tu khac:", k+0}'
}
# tham chiếu: số byte của từng khối khi đọc khối k
blocks_of() { bytes_of "$1" | awk -v k="$2" '{n=int((NR-1)/k)+1; c[n]++} END{for(i=1;i<=n;i++) print c[i]}'; }

# ---------- BT1: FileInputStream ----------
printf 'AB' > "$TMP/ab.txt"; : > "$TMP/rong.txt"; printf '%s' "$VN" > "$TMP/vn.txt"
check "BT1 file 'AB'" "$(java -cp bin BT1 "$TMP/ab.txt")" "$(printf '  65 = A\n  66 = B')"
check "BT1 file rong" "$(java -cp bin BT1 "$TMP/rong.txt")" ""
check "BT1 file tieng Viet: ma byte = byte UTF-8" \
  "$(java -cp bin BT1 "$TMP/vn.txt" | sed -E 's/^ +//; s/ = .*//')" "$(bytes_of "$VN")"
expect_error "BT1 file khong ton tai" java -cp bin BT1 "$TMP/khong_co.txt"

# ---------- BT2: ByteArrayInputStream + mở rộng nhập bàn phím ----------
check "BT2 nhap '$VN': ma byte = byte UTF-8" \
  "$(printf '%s\n' "$VN" | java -cp bin BT2 | strip | sed -E 's/^ +//; s/-----.*//')" "$(bytes_of "$VN")"
out=$(printf '\n' | java -cp bin BT2 | strip)
check "BT2 Enter -> mac dinh (dong dau)" "$(head -1 <<< "$out")" "  72----->H"
check "BT2 Enter -> mac dinh (dong cuoi)" "$(tail -1 <<< "$out")" "  33----->!"
check "BT2 Enter -> mac dinh (18 byte)" "$(grep -c -- '----->' <<< "$out")" "18"

# ---------- BT3: mảng byte + mở rộng Họ tên – MSSV ----------
out=$(java -cp bin BT3)
check "BT3 ghep ky tu = 'This is text.'" \
  "$(head -13 <<< "$out" | awk '{printf "%s", substr($0, index($0, " = ") + 3)}')" "This is text."
check "BT3 mo rong = 'Nguyen Ngoc Tinh - 2380614851'" \
  "$(sed -n '/--- Mo rong/,$p' <<< "$out" | tail -n +2 | awk '{printf "%s", substr($0, index($0, " = ") + 3)}')" \
  "Nguyen Ngoc Tinh - 2380614851"

# ---------- BT4: read(byte[]) + mở rộng kích thước khối từ bàn phím ----------
printf 'ABCDEFG' > "$TMP/abc.txt"
expected=$(cat <<'EOF'
---Read th: 1---
>> Number of byte read: 3

  65   65 A
  66   66 B
  67   67 C
---Read th: 2---
>> Number of byte read: 3

  68   68 D
  69   69 E
  70   70 F
---Read th: 3---
>> Number of byte read: 1

  71   71 G
EOF
)
check "BT4 khoi 3 (file ABCDEFG)" "$(printf '3\n' | java -cp bin BT4 "$TMP/abc.txt" | strip)" "$expected"
check "BT4 Enter -> khoi 5 (so lan doc)" \
  "$(printf '\n' | java -cp bin BT4 "$TMP/abc.txt" | grep -c 'Read th')" "2"
check "BT4 tieng Viet khoi 5: so byte moi lan doc" \
  "$(printf '\n' | java -cp bin BT4 "$TMP/vn.txt" | grep -o 'read: [0-9]*' | sed 's/read: //')" "$(blocks_of "$VN" 5)"
check "BT4 tieng Viet khoi 5: ma byte (& 0xFF) = byte UTF-8" \
  "$(printf '\n' | java -cp bin BT4 "$TMP/vn.txt" | awk '/^ *-?[0-9]+ +[0-9]+ /{print $2}')" "$(bytes_of "$VN")"
printf '\xc3\xa9' > "$TMP/utf8.txt"   # 'é' = 2 byte UTF-8, byte có dấu âm
out=$(printf '5\n' | java -cp bin BT4 "$TMP/utf8.txt")
check "BT4 byte am -> & 0xFF (-61 195)" "$(grep -c -- '-61 \+195' <<< "$out")" "1"
expect_error "BT4 file khong ton tai" sh -c "printf '5\n' | java -cp bin BT4 '$TMP/khong_co.txt'"
# Khối 0 hoặc chữ: phải hỏi lại chứ không được treo vô hạn (perl alarm = giới hạn 5 giây)
out=$(printf '0\nabc\n3\n' | perl -e 'alarm 5; exec @ARGV' java -cp bin BT4 "$TMP/abc.txt" 2>&1)
check "BT4 khoi 0/chu -> hoi lai, roi doc khoi 3" \
  "$(grep -c 'phai la so nguyen duong' <<< "$out")" "2"
check "BT4 khoi 0/chu -> sau do doc khoi 3 (3 lan doc, file ABCDEFG)" \
  "$(grep -c 'Read th' <<< "$out")" "3"

# ---------- TH1: in từng byte theo định dạng mã-----> ký tự ----------
check "TH1 nhap '$VN': ma byte = byte UTF-8" \
  "$(printf '%s\n' "$VN" | java -cp bin TH1 | strip | sed -E 's/^ +//; s/-----.*//')" "$(bytes_of "$VN")"

# ---------- TH2: đếm chữ hoa / thường / khoảng trắng / khác ----------
check "TH2 '$VN 123' -> dem theo byte" \
  "$(printf '%s\n' "$VN 123" | java -cp bin TH2 | strip)" "$(counts_of "$VN 123")"

# ---------- TH3: đọc theo khối do người dùng nhập ----------
expected=$(cat <<'EOF'
Khoi  1 (3 byte): HUT
Khoi  2 (3 byte): ECH
Khoi  3 (3 byte):  UN
Khoi  4 (3 byte): IVE
Khoi  5 (3 byte): RSI
Khoi  6 (3 byte): TY!
EOF
)
check "TH3 'HUTECH UNIVERSITY!' khoi 3" "$(printf 'HUTECH UNIVERSITY!\n3\n' | java -cp bin TH3 | strip)" "$expected"
out=$(printf 'HUTECH UNIVERSITY!\n0\n-2\nabc\n3\n' | perl -e 'alarm 5; exec @ARGV' java -cp bin TH3 2>&1)
check "TH3 khoi 0/-2/chu -> hoi lai 3 lan" "$(grep -c 'phai la so nguyen duong' <<< "$out")" "3"
check "TH3 sau khi hoi lai van ra 6 khoi" "$(grep -c 'byte): ' <<< "$out")" "6"
out=$(printf 'Nguyễn\n' | perl -e 'alarm 5; exec @ARGV' java -cp bin TH2 2>&1)
check "TH2 UTF-8 'Nguyễn': so chu thuong dem theo byte" \
  "$(sed -n 2p <<< "$out")" "So chu thuong:      $(bytes_of 'Nguyễn' | awk '{b=$1; if(b>=97&&b<=122)t++} END{print t+0}')"
# Nội dung khối có chữ có dấu bị tách byte nên chỉ kiểm tra tiêu đề và số byte mỗi khối
check "TH3 '$VN' khoi 3: so byte moi khoi" \
  "$(printf '%s\n3\n' "$VN" | java -cp bin TH3 | strip | sed -E 's/^(Khoi +[0-9]+ \([0-9]+ byte\)):.*/\1/')" \
  "$(bytes_of "$VN" | awk '{n=int((NR-1)/3)+1; c[n]++} END{for(i=1;i<=n;i++) printf "Khoi %2d (%d byte)\n", i, c[i]}')"

# ---------- Cảnh báo ký tự thay thế U+FFFD trong đầu vào ----------
bad=$'Nguy\xef\xbf\xbdn'   # U+FFFD (EF BF BD) giữa chuỗi, giống bộ gõ chèn vào
check "BT2 canh bao khi co U+FFFD" "$(printf '%s\n' "$bad" | java -cp bin BT2 | grep -c 'Canh bao')" "1"
check "TH1 canh bao khi co U+FFFD" "$(printf '%s\n' "$bad" | java -cp bin TH1 | grep -c 'Canh bao')" "1"
check "TH2 canh bao khi co U+FFFD" "$(printf '%s\n' "$bad" | java -cp bin TH2 | grep -c 'Canh bao')" "1"
check "TH3 canh bao khi co U+FFFD" "$(printf '%s\n3\n' "$bad" | java -cp bin TH3 | grep -c 'Canh bao')" "1"
check "BT2 khong canh bao voi chuoi sach" "$(printf '%s\n' "$VN" | java -cp bin BT2 | grep -c 'Canh bao')" "0"

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
