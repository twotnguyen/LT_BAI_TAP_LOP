#!/usr/bin/env bash
# Biên dịch từng thư mục VD*/ rồi kiểm thử các ví dụ của VD1 (đề và phần mở rộng).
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
# Mac không có timeout: dùng alarm (giây). Tham số: $1 = giây, $2 = thư mục bin, $3 = class
run_limited() { perl -e 'alarm shift; exec @ARGV' "$1" java -cp "$2" "$3"; }
now() { perl -MTime::HiRes=time -e 'printf "%.2f\n", time'; }
ge() { awk -v a="$1" -v b="$2" 'BEGIN{print (a>=b) ? "yes" : "no"}'; }  # a >= b ?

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
# ---------- VD1-1 ----------
out=$(run_limited 6 $B VD1_1)
# Đếm dòng có "Thread-k <số>" (bỏ khoảng trắng đầu dòng, bỏ dòng tiêu đề của bản MR)
count_thread() { sed 's/^ *//' <<< "$1" | grep -cE "^Thread-$2 +[0-9]+ *$"; }
check "VD1-1: 2 thread x 500 dong" "$(wc -l <<< "$out" | tr -d ' ')" 1000
check "VD1-1: Thread-0 in 500 dong" "$(count_thread "$out" 0)" 500
check "VD1-1: Thread-1 in 500 dong" "$(count_thread "$out" 1)" 500
check "VD1-1: Thread-0 bat dau tu 0" "$(sed 's/^ *//' <<< "$out" | grep -m1 -E '^Thread-0 +[0-9]+ *$' | tr -s ' ')" "Thread-0 0"

s=$(now); out=$(run_limited 10 $B VD1_1_MR); e=$(now)
check "VD1-1-MR: 3 thread x 500 dong" "$(wc -l <<< "$out" | tr -d ' ')" 1500
check "VD1-1-MR: Thread-2 in 500 dong" "$(count_thread "$out" 2)" 500
check "VD1-1-MR: chay it nhat 2s (thread 3 tre 2s)" "$(ge "$(awk -v a="$e" -v b="$s" 'BEGIN{print a-b}')" 2)" yes

# Bỏ dòng nhắc "Nhap so pha (...): " khỏi đầu ra trước khi đếm
strip_prompt() { sed 's/^Nhap so pha[^:]*: //'; }

# VD1-1.2: theo pha (CyclicBarrier). Enter = 500 pha. Mỗi pha 2 dòng cùng số i, khác thread. Chạy ~50s.
out12=$(printf '\n' | run_limited 70 $B VD1_1_2 | strip_prompt)
check "VD1-1.2: Enter = 500 pha (1000 dong)" "$(wc -l <<< "$out12" | tr -d ' ')" 1000
check "VD1-1.2: moi pha 2 dong cung i, khac thread" \
  "$(awk 'NR%2==1{a=$1;ai=$2} NR%2==0{ if ($2==ai && $1!=a) ok++ } END{print ok+0}' <<< "$out12")" 500
out=$(printf '3\n' | run_limited 10 $B VD1_1_2 | strip_prompt)
check "VD1-1.2: nhap 3 = 3 pha (6 dong)" "$(wc -l <<< "$out" | tr -d ' ')" 6

# VD1-1-MR.2: mỗi pha cách 1s, Thread-2 bắt đầu sau 2 pha (kiểm tra trong 4s đầu).
out=$(printf '\n' | run_limited 4 $B VD1_1_MR_2 | strip_prompt)
check "VD1-1-MR.2: 4 dong dau chi co Thread-0/1" "$(head -4 <<< "$out" | grep -c 'Thread-2')" 0
check "VD1-1-MR.2: Thread-2 xuat hien sau 2 pha" "$(grep -n -m1 'Thread-2' <<< "$out" | cut -d: -f1 | awk '$1>=5{print 1; exit}')" 1

# ---------- VD1-2: đồng hồ 10 lần; MR nghỉ 3s rồi in đủ 10 lần ----------
out=$(run_limited 20 $B VD1_2)
check "VD1-2: in dung 10 dong ngay" "$(grep -c . <<< "$out")" 10

s=$(now); out=$(run_limited 25 $B VD1_2_MR); e=$(now)
check "VD1-2-MR: in dung 10 dong ngay" "$(grep -v 'nghỉ' <<< "$out" | grep -c .)" 10
check "VD1-2-MR: tong thoi gian >= 12s (nghi 3s)" "$(ge "$(awk -v a="$e" -v b="$s" 'BEGIN{print a-b}')" 12)" yes

# ---------- VD1-3: interrupt() ----------
out=$(run_limited 8 $B VD1_3)
check "VD1-3: co thong bao interrupt" "$(grep -c '^Thread bi dung boi interrupt()' <<< "$out")" 1
check "VD1-3: dem cuoi = so dong da in" \
  "$(sed -E 's/.*dem cuoi = //' <<< "$(grep 'dem cuoi' <<< "$out")")" "$(grep -c '^Dang chay' <<< "$out")"

# ---------- VD1-3-MR: dừng tại đếm = 10 ----------
out=$(run_limited 8 $B VD1_3_MR)
check "VD1-3-MR: in dung 10 dong Dang chay" "$(grep -c '^Dang chay' <<< "$out")" 10
check "VD1-3-MR: dung tai dem = 10" "$(sed -E 's/.*dem cuoi = //' <<< "$(grep 'dem cuoi' <<< "$out")")" 10

# ---------- VD2-1: Runnable ----------
B2=VD2/bin
out=$(run_limited 6 $B2 VD2_1)
check "VD2-1: 2 thread x 50 dong" "$(wc -l <<< "$out" | tr -d ' ')" 100
check "VD2-1: Thread-0 in 50 dong" "$(grep -c '^Thread-0 ' <<< "$out")" 50

s=$(now); out=$(run_limited 10 $B2 VD2_1_MR); e=$(now)
check "VD2-1-MR: 3 thread x 50 dong" "$(wc -l <<< "$out" | tr -d ' ')" 150
check "VD2-1-MR: chay it nhat 3s (thread 2 tre 3s)" "$(ge "$(awk -v a="$e" -v b="$s" 'BEGIN{print a-b}')" 3)" yes

# ---------- VD4-1: PipedInputStream/PipedOutputStream (~11s mỗi bài) ----------
B4=VD4/bin
out=$(run_limited 25 $B4 VD4_1)
check "VD4-1: 11 dong ghi + 11 dong doc" "$(wc -l <<< "$out" | tr -d ' ')" 22
check "VD4-1: doc dung 50..60 theo thu tu" \
  "$(grep -o 'Reading i = [0-9]*' <<< "$out" | awk '{print $4}' | tr '\n' ' ')" "$(seq 50 60 | tr '\n' ' ')"

out=$(run_limited 25 $B4 VD4_1_MR)
check "VD4-1-MR: 11 dong doc" "$(grep -c 'Reading' <<< "$out")" 11
check "VD4-1-MR: chan/le dung voi tung so" \
  "$(awk '/Reading/{ v=$5; t=$6; if ((v%2==0 && t=="(chan)") || (v%2==1 && t=="(le)")) ok++ } END{print ok+0}' <<< "$out")" 11

# ---------- VD4-2: Producer-Consumer (wait/notify) ----------
out=$(run_limited 10 $B4 VD4_2)
check "VD4-2: 5 cap produce/consume" "$(wc -l <<< "$out" | tr -d ' ')" 10
check "VD4-2: moi produce duoc consume ngay sau do, dung gia tri" \
  "$(awk 'NR%2==1{ if ($1!="produce:") bad++; p=$2 } NR%2==0{ if ($1!="consume:" || $2!=p) bad++ } END{print bad+0}' <<< "$out")" 0

# ---------- VD3-1: đồng bộ, biến static x ----------
B3=VD3/bin
out=$(run_limited 10 $B3 VD3_1)
check "VD3-1: co dong 'x = ' va ket thuc" "$(grep -c '^x = ' <<< "$out")" "$(wc -l <<< "$out" | tr -d ' ')"

out=$(run_limited 10 $B3 VD3_1_MR)
check "VD3-1-MR: khong co x am" "$(grep -c 'x = -' <<< "$out")" 0
check "VD3-1-MR: moi dong co ten thread" "$(grep -c '^Thread-[0-9]: x = ' <<< "$out")" "$(wc -l <<< "$out" | tr -d ' ')"
check "VD3-1-MR: dong cuoi la x = 0" "$(tail -1 <<< "$out" | grep -c ': x = 0$')" 1

# ---------- VD3-2: không đồng bộ / MR in lần lượt ----------
out=$(run_limited 10 $B3 VD3_2)
check "VD3-2: 2 thread x 5 dong" "$(wc -l <<< "$out" | tr -d ' ')" 10

out=$(run_limited 10 $B3 VD3_2_MR)
check "VD3-2-MR: 5 dong bang 5 truoc" "$(head -5 <<< "$out" | grep -c '^   5 x ')" 5
check "VD3-2-MR: 5 dong bang 100 sau" "$(tail -5 <<< "$out" | grep -c '^ 100 x ')" 5

# ---------- VD3-3: đồng bộ, mỗi thread in trọn khối ----------
out=$(run_limited 15 $B3 VD3_3)
check "VD3-3: 2 khoi, khong xen ke" "$(awk '{print $1}' <<< "$out" | uniq | wc -l | tr -d ' ')" 2

out=$(run_limited 50 $B3 VD3_3_MR)
check "VD3-3-MR: 90 dong (9 bang x 10)" "$(wc -l <<< "$out" | tr -d ' ')" 90
check "VD3-3-MR: thu tu bang 2..10" "$(awk '{print $1}' <<< "$out" | uniq | tr '\n' ' ')" "2 3 4 5 6 7 8 9 10 "

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
