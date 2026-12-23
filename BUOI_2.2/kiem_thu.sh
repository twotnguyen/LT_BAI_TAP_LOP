#!/usr/bin/env bash
# Biên dịch tất cả ví dụ vào bin/ rồi kiểm thử từng ví dụ theo kết quả trong đề.
cd "$(dirname "$0")" || exit 1
rm -rf bin && mkdir bin
javac -encoding UTF-8 -d bin *.java || exit 1

DU="du_lieu"
PASS=0; FAIL=0

# check <tên> <thực tế> <mong đợi>
check() {
  if [ "$2" == "$3" ]; then
    PASS=$((PASS+1)); echo "PASS  $1"
  else
    FAIL=$((FAIL+1)); echo "FAIL  $1"
    diff <(printf '%s\n' "$3") <(printf '%s\n' "$2") | sed 's/^/      /'
  fi
}
# bỏ chữ nhắc nhập (in không xuống dòng) và khoảng trắng cuối dòng
strip() { sed -E 's/Nhap [^:]*: //g; s/ +$//'; }

# ---------- VD01: luồng byte xuất ----------
java -cp bin VD01_1 >/dev/null
check "VD01-1 file dung 14 byte (khong thua byte 0)" "$(wc -c < $DU/out-data.txt | tr -d ' ')" "14"
check "VD01-1 noi dung = ITHUTECH-ILOVE" "$(cat $DU/out-data.txt)" "ITHUTECH-ILOVE"

java -cp bin VD01_2 >/dev/null
check "VD01-2 noi dung = ITHUTECH" "$(cat $DU/out-data2.txt)" "ITHUTECH"

java -cp bin VD01_3 >/dev/null
check "VD01-3 out.txt giong het input.txt" "$(cmp -s $DU/input.txt $DU/out.txt && echo same || echo diff)" "same"

# ---------- VD02: luồng ký tự ----------
check "VD02-1 in dung noi dung data.txt" "$(java -cp bin VD02_1)" "$(cat $DU/data.txt)"

check "VD02-2 mac dinh: 12 ky tu, dong dau 'T'" \
  "$(printf '\n' | java -cp bin VD02_2 | strip | head -1)" "T"
check "VD02-2 mac dinh: 12 dong (This is text)" \
  "$(printf '\n' | java -cp bin VD02_2 | wc -l | tr -d ' ')" "12"
check "VD02-2 mo rong: nhap 'AB' -> A, B" \
  "$(printf 'AB\n' | java -cp bin VD02_2 | strip | tr '\n' ' ' | sed 's/ $//')" "A B"

out=$(printf '\n' | java -cp bin VD02_3 | strip)
check "VD02-3 du lieu duoc doc = Hello file Reader-Writer" \
  "$(grep '^Du lieu duoc doc:' <<< "$out")" "Du lieu duoc doc: Hello file Reader-Writer"
check "VD02-3 co 5 khoi, khoi dau = Hello" \
  "$(grep -c '^Khoi ' <<< "$out")-$(sed -n 2p <<< "$out")" "5-Khoi 1: Hello"

# ---------- VD03: luồng lọc dữ liệu ----------
out=$(printf '\n' | java -cp bin VD03_1 | strip)
check "VD03-1 in 'Xong!!!'" "$out" "Xong!!!"
check "VD03-1 file testout.txt = LAP TRINH MANG" "$(cat $DU/testout.txt)" "LAP TRINH MANG"
check "VD03-2 doc lai = LAP TRINH MANG" "$(java -cp bin VD03_2)" "LAP TRINH MANG"

java -cp bin VD03_3 >/dev/null
out=$(java -cp bin VD03_4 | sed 's/ *$//')
check "VD03-4 so nguyen 0..5" "$(sed -n 1p <<< "$out")" "0 1 2 3 4 5"
check "VD03-4 chuoi" "$(sed -n 2p <<< "$out")" "XIN CHÀO VIỆT NAM"
check "VD03-4 so thuc" "$(sed -n 3p <<< "$out")" "100.75"

out=$(printf '5 Nguyen 100.75 7 Hello\n' | java -cp bin VD03_4MR | strip)
check "VD03-4 mo rong: so nguyen" "$(sed -n 1p <<< "$out")" "So nguyen: 5 7"
check "VD03-4 mo rong: chuoi" "$(sed -n 2p <<< "$out")" "Chuoi: Nguyen Hello"
check "VD03-4 mo rong: so thuc" "$(sed -n 3p <<< "$out")" "So thuc: 100.75"

# ---------- VD04: luồng đệm ----------
out=$(java -cp bin VD04_1)
check "VD04-1 co 2 dong thoi gian (ms)" \
  "$(grep -cE '^Ghi (co vung dem|KHONG co vung dem): [0-9]+ ms$' <<< "$out")" "2"

# ---------- VD05: Scanner / PrintWriter ----------
check "VD05-1 loi chao" \
  "$(printf 'Nguyễn Văn A\n15\n' | java -cp bin VD05_1 | strip)" "Xin chao Nguyễn Văn A, ban 15 tuoi."
java -cp bin VD05_2 >/dev/null
check "VD05-2 ketqua.txt dung 3 dong" "$(cat $DU/ketqua.txt)" "$(printf 'Ket qua Bai 2\nDiem: 9.5\ntrue')"

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
