#!/usr/bin/env bash
# Menu chọn bài để chạy. Biên dịch một lần lúc mở, rồi chạy đúng bài được chọn.
cd "$(dirname "$0")" || exit 1
rm -rf bin && mkdir bin                      # xóa .class cũ, tránh còn sót bản cũ
javac -encoding UTF-8 -d bin *.java || exit 1
echo "Da bien dich lai ca 7 bai vao bin/"

run() {
  java -cp bin "$1"
  echo
  read -r -p "Nhan Enter de quay lai menu..." _
}

while true; do
  echo
  echo "===== Bai 2: chon bai de chay ====="
  echo " 1) BT1  doc file data.txt (FileInputStream)"
  echo " 2) BT2  doc chuoi (ByteArrayInputStream)"
  echo " 3) BT3  mang byte + ho ten - MSSV"
  echo " 4) BT4  doc file theo khoi"
  echo " 5) TH1  in tung byte"
  echo " 6) TH2  dem chu hoa / thuong / khoang trang / khac"
  echo " 7) TH3  doc chuoi theo khoi"
  echo " 8) Chay kiem thu tu dong"
  echo " 0) Thoat"
  read -r -p "Chon: " choice || exit 0   # Ctrl+D hoặc hết stdin: thoát, không lặp mãi
  case "$choice" in
    1) run BT1 ;;
    2) run BT2 ;;
    3) run BT3 ;;
    4) run BT4 ;;
    5) run TH1 ;;
    6) run TH2 ;;
    7) run TH3 ;;
    8) ./kiem_thu.sh; read -r -p "Nhan Enter de quay lai menu..." _ ;;
    0) exit 0 ;;
    *) echo "Lua chon khong hop le: $choice" ;;
  esac
done
