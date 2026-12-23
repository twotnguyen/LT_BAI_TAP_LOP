#!/usr/bin/env bash
# Biên dịch từng thư mục VD*/ rồi kiểm thử các ví dụ của Buổi 4.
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
run_limited() { perl -e 'alarm shift; exec @ARGV' "$1" java -cp "$2" "$3"; }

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
out=$(printf '8.8.8.8\n' | run_limited 5 $B VD1_1)
check "VD1-1: 8.8.8.8 thuoc lop A" "$(grep -c 'Dia chi thuoc lop A' <<< "$out")" 1

out=$(printf '172.16.0.1\n' | run_limited 5 $B VD1_1)
check "VD1-1: 172.16.0.1 thuoc lop B" "$(grep -c 'Dia chi thuoc lop B' <<< "$out")" 1

out=$(printf '192.168.1.1\n' | run_limited 5 $B VD1_1)
check "VD1-1: 192.168.1.1 thuoc lop C" "$(grep -c 'Dia chi thuoc lop C' <<< "$out")" 1

out=$(printf 'ten mien loi!\n' | run_limited 5 $B VD1_1)
check "VD1-1: ten mien loi bao Khong tim thay dia chi!" "$(grep -c 'Khong tim thay dia chi!' <<< "$out")" 1

# ---------- VD1-1-MR ----------
out=$(printf '8.8.8.8\n' | run_limited 5 $B VD1_1_MR)
check "VD1-1-MR: 8.8.8.8 in IP 1 va lop A" "$(grep -c 'IP 1: 8.8.8.8' <<< "$out")-$(grep -c 'lop A' <<< "$out")" "1-1"

out=$(printf '\n' | run_limited 10 $B VD1_1_MR)
check "VD1-1-MR: Enter mac dinh hutech.edu.vn" "$(grep -c 'Host name: hutech.edu.vn' <<< "$out")" 1

# ---------- VD1-2 ----------
out=$(run_limited 10 $B VD1_2)
check "VD1-2: co thong tin localhost, hutech, google" \
  "$(grep -c '^Host name:' <<< "$out")-$(grep -c 'www.hutech.edu.vn' <<< "$out")-$(grep -c 'All Address of google:' <<< "$out")" \
  "2-1-1"

# ---------- VD1-2-MR ----------
out=$(printf '127.0.0.1\nlocalhost\n' | run_limited 5 $B VD1_2_MR)
check "VD1-2-MR: nhap 2 ten mien tu ban phim" \
  "$(grep -c 'IP Address: 127.0.0.1' <<< "$out")-$(grep -c 'All Address of localhost:' <<< "$out")" \
  "1-1"

# ---------- VD1-3 ----------
out=$(printf 'localhost\n127.0.0.1\n' | run_limited 5 $B VD1_3)
check "VD1-3: cung IP" "$(grep -c 'Hai ten mien co cung dia chi IP: 127.0.0.1' <<< "$out")" 1

out=$(printf '8.8.8.8\n1.1.1.1\n' | run_limited 5 $B VD1_3)
check "VD1-3: khac IP" "$(grep -c 'Hai ten mien khong cung dia chi IP.' <<< "$out")" 1

out=$(printf 'ten mien loi!\n1.1.1.1\n' | run_limited 5 $B VD1_3 2>&1)
check "VD1-3: ten mien loi" "$(grep -c 'Loi: Khong the tim thay dia chi IP' <<< "$out")" 1

# ---------- VD1-3-MR ----------
out=$(printf 'localhost\n127.0.0.1\n' | run_limited 5 $B VD1_3_MR)
check "VD1-3-MR: cung IP dung format" "$(grep -c 'Ten mien localhost va ten mien 127.0.0.1 co cung IP: 127.0.0.1' <<< "$out")" 1

out=$(printf '8.8.8.8\n1.1.1.1\n' | run_limited 5 $B VD1_3_MR)
check "VD1-3-MR: khac IP dung format" \
  "$(grep -c 'Ten mien 8.8.8.8 - IP: 8.8.8.8' <<< "$out")-$(grep -c 'Ten mien 1.1.1.1 - IP: 1.1.1.1' <<< "$out")-$(grep -c 'Hai ten mien khong cung IP' <<< "$out")" \
  "1-1-1"

# ---------- VD2: URL ----------
B2=VD2/bin
out=$(run_limited 5 $B2 VD2_1)
check "VD2-1: protocol/host/port" \
  "$(grep -c 'The protocol is: https' <<< "$out")-$(grep -c 'The host is: www.hutech.edu.vn' <<< "$out")-$(grep -c 'The port is: 443' <<< "$out")" \
  "1-1-1"

out=$(run_limited 5 $B2 VD2_1_MR)
check "VD2-1-MR: 2 port khac nhau (80 va 8080)" \
  "$(grep -c 'The port is: 80$' <<< "$out")-$(grep -c 'The port is: 8080$' <<< "$out")" \
  "1-1"

out=$(run_limited 15 $B2 VD2_2)
check "VD2-2: doc HTML tu URL" "$(grep -ic '<html' <<< "$out" | awk '{print ($1>=1)?1:0}')" 1

rm -f VD2/trang_tai_ve.html trang_tai_ve.html
out=$(perl -e 'alarm shift; exec @ARGV' 15 java -Djava.awt.headless=true -cp $B2 VD2_2_MR)
check "VD2-2-MR: luu file HTML va thong bao" \
  "$(grep -c '^Da luu ' <<< "$out")-$([ -s trang_tai_ve.html ] && echo 1 || echo 0)-$(grep -ic '<html' trang_tai_ve.html | awk '{print ($1>=1)?1:0}')" \
  "1-1-1"
rm -f trang_tai_ve.html

# ---------- VD3: URLConnection & HttpURLConnection ----------
B3=VD3/bin
out=$(printf '1\n' | run_limited 15 $B3 VD3_1)
check "VD3-1: chon 1 doc HTML example.com" "$(grep -c 'Example Domain' <<< "$out")" 1
out=$(printf '2\n' | run_limited 15 $B3 VD3_1 2>&1)
check "VD3-1: chon 2 bao Error!" "$(grep -c 'Error!$' <<< "$out")" 1

out=$(printf '1\n' | run_limited 15 $B3 VD3_1_MR)
check "VD3-1-MR: chon 1 doc HTML example.com voi User-Agent" "$(grep -c 'Example Domain' <<< "$out")" 1
out=$(printf '2\n' | run_limited 15 $B3 VD3_1_MR 2>&1)
check "VD3-1-MR: chon 2 bao loi cu the (403)" "$(grep -c 'Loi doc du lieu.*403' <<< "$out")" 1

strip_chon() { sed 's/^Chon[^:]*: //'; }

out=$(printf '1\n' | run_limited 15 $B3 VD3_2 | strip_chon)
check "VD3-2: chon 1 in duoc header HTTP" \
  "$(grep -c '^Status: HTTP/' <<< "$out")-$(grep -c '^Content-Type:' <<< "$out")" \
  "1-1"
out=$(printf '2\n' | run_limited 15 $B3 VD3_2 2>&1)
check "VD3-2: chon 2 bao loi ket noi" "$(grep -c 'ConnectException' <<< "$out")" 1

out=$(printf '1\n' | run_limited 15 $B3 VD3_2_MR)
check "VD3-2-MR: chon 1 liet ke duoc header HTTP" \
  "$(strip_chon <<< "$out" | grep -c '^Status: HTTP/')-$(grep -c '^Content-Type:' <<< "$out")" \
  "1-1"
out=$(printf '2\n' | run_limited 15 $B3 VD3_2_MR 2>&1)
check "VD3-2-MR: chon 2 bao loi ket noi" "$(grep -c 'ConnectException' <<< "$out")" 1

out=$(printf '1\n' | run_limited 15 $B3 VD3_3 | strip_chon)
check "VD3-3: chon 1 lay duoc Last Modified Date" "$(grep -c '^Last Modified Date: ' <<< "$out")" 1
out=$(printf '2\n' | run_limited 15 $B3 VD3_3 | strip_chon)
check "VD3-3: chon 2 bao not available" "$(grep -c '^Last Modified Date is not available\.$' <<< "$out")" 1

rm -f source_code.html
out=$(printf '1\n' | run_limited 15 $B3 VD3_4)
check "VD3-4: chon 1 tai va luu source_code.html" \
  "$(grep -c "source_code.html" <<< "$out")-$([ -s source_code.html ] && echo 1 || echo 0)-$(grep -ic '<html' source_code.html | awk '{print ($1>=1)?1:0}')" \
  "1-1-1"
rm -f source_code.html
out=$(printf '2\n' | run_limited 15 $B3 VD3_4 2>&1)
check "VD3-4: chon 2 bao loi HTTP 403" "$(grep -c '403' <<< "$out" | awk '{print ($1>=1)?1:0}')" 1

out=$(printf '1\n' | run_limited 15 $B3 VD3_5 | strip_chon)
check "VD3-5: chon 1 status code 200" "$(grep -c '^Ma tra ve: 200$' <<< "$out")" 1
out=$(printf '2\n' | run_limited 15 $B3 VD3_5 | strip_chon)
check "VD3-5: chon 2 status code 403" "$(grep -c '^Ma tra ve: 403$' <<< "$out")" 1
out=$(printf '3\n' | run_limited 15 $B3 VD3_5 | strip_chon)
check "VD3-5: chon 3 status code 404" "$(grep -c '^Ma tra ve: 404$' <<< "$out")" 1
out=$(printf '4\n' | run_limited 15 $B3 VD3_5 | strip_chon)
check "VD3-5: chon 4 status code 500" "$(grep -c '^Ma tra ve: 500$' <<< "$out")" 1

echo
echo "TONG KET: $PASS pass, $FAIL fail"
exit $FAIL
