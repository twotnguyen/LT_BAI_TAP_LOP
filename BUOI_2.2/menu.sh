#!/usr/bin/env bash
# Menu chọn ví dụ để chạy. Mỗi lần mở đều xóa bin/ và biên dịch lại mã nguồn mới nhất.
cd "$(dirname "$0")" || exit 1
rm -rf bin && mkdir bin
javac -encoding UTF-8 -d bin *.java || exit 1
echo "Da bien dich lai tat ca vi du vao bin/"

run() {
  java -cp bin "$1"
  echo
  read -r -p "Nhan Enter de quay lai menu..." _ || exit 0
}

while true; do
  echo
  echo "===== Bai 2 (Buoi 2.2): chon vi du de chay ====="
  echo " 1) VD01-1  ghi 2 byte + chuoi vao file (write(int), write(byte[]))"
  echo " 2) VD01-2  ghi 2 byte + chuoi (getBytes)"
  echo " 3) VD01-3  copy file input.txt -> out.txt"
  echo " 4) VD02-1  doc file data.txt bang FileReader"
  echo " 5) VD02-2  doc mang char bang CharArrayReader (co mo rong nhap ban phim)"
  echo " 6) VD02-3  ghi roi doc lai file theo khoi 5 ky tu (co mo rong)"
  echo " 7) VD03-1  ghi chuoi bang FilterOutputStream (co mo rong)"
  echo " 8) VD03-2  doc lai testout.txt bang BufferedInputStream (chay VD03-1 truoc)"
  echo " 9) VD03-3  ghi so nguyen, chuoi, so thuc bang DataOutputStream"
  echo "10) VD03-4  doc lai du lieu bang DataInputStream (chay VD03-3 truoc)"
  echo "11) VD03-4 MR  nhap ban phim, phan loai so nguyen / chuoi / so thuc"
  echo "12) VD04-1  so sanh thoi gian ghi co / khong co vung dem"
  echo "13) VD05-1  Scanner nhap ten va tuoi"
  echo "14) VD05-2  PrintWriter ghi ket qua"
  echo "15) Chay kiem thu tu dong"
  echo " 0) Thoat"
  read -r -p "Chon: " choice || exit 0   # Ctrl+D hoặc hết stdin: thoát, không lặp mãi
  case "$choice" in
    1) run VD01_1 ;;
    2) run VD01_2 ;;
    3) run VD01_3 ;;
    4) run VD02_1 ;;
    5) run VD02_2 ;;
    6) run VD02_3 ;;
    7) run VD03_1 ;;
    8) run VD03_2 ;;
    9) run VD03_3 ;;
    10) run VD03_4 ;;
    11) run VD03_4MR ;;
    12) run VD04_1 ;;
    13) run VD05_1 ;;
    14) run VD05_2 ;;
    15) ./kiem_thu.sh; read -r -p "Nhan Enter de quay lai menu..." _ || exit 0 ;;
    0) exit 0 ;;
    *) echo "Lua chon khong hop le: $choice" ;;
  esac
done
