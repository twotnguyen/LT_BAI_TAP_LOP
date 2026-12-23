#!/usr/bin/env bash
# Menu Bài 3: chọn thư mục ví dụ (VD1, VD2, VD3...), rồi chọn file trong thư mục đó để chạy.
cd "$(dirname "$0")" || exit 1
shopt -s nullglob

# Biên dịch lại thư mục $1 vào $1/bin, mỗi lần chạy đều làm mới.
compile() {
  rm -rf "$1/bin" && mkdir -p "$1/bin"
  javac -encoding UTF-8 -d "$1/bin" "$1"/*.java
}

# Tên class = tên file bỏ .java, dấu - đổi thành _ (VD1-1-MR.java -> VD1_1_MR).
classof() { basename "$1" .java | tr '.-' '__'; }

# In các file .java của thư mục $1 theo thứ tự: gốc, .2, -MR, -MR.2 (VD1-1, VD1-1.2, VD1-1-MR, VD1-1-MR.2, VD1-2...).
listjava() {
  local f b base r
  for f in "$1"/*.java; do
    b=$(basename "$f" .java)
    case "$b" in
      *-MR.2) base=${b%-MR.2}; r=3 ;;
      *-MR)   base=${b%-MR};   r=2 ;;
      *.2)    base=${b%.2};    r=1 ;;
      *)      base=$b;         r=0 ;;
    esac
    printf '%s %s %s\n' "$base" "$r" "$f"
  done | sort -V -k1,1 -k2,2n | cut -d' ' -f3-
}

count_java() { local f n=0; for f in "$1"/*.java; do n=$((n+1)); done; echo "$n"; }

chon_file() {
  local dir="$1" files=() f desc i choice
  while IFS= read -r f; do files+=("$f"); done < <(listjava "$dir")
  while true; do
    echo
    echo "===== $dir: chon vi du de chay ====="
    if [ ${#files[@]} -eq 0 ]; then
      echo "  (chua co file .java nao)"
      read -r -p "Nhan Enter de quay lai..." _ || exit 0
      return
    fi
    i=0
    for f in "${files[@]}"; do
      i=$((i+1))
      desc=$(grep -m1 '^//' "$f" | sed 's#^// *##')
      printf " %d) %-14s %s\n" "$i" "$(basename "$f")" "$desc"
    done
    echo " 0) Quay lai"
    read -r -p "Chon: " choice || exit 0
    [ "$choice" = 0 ] && return
    if [[ "$choice" =~ ^[0-9]+$ ]] && [ "$choice" -ge 1 ] && [ "$choice" -le "${#files[@]}" ]; then
      f="${files[$((choice-1))]}"
      if compile "$dir"; then
        java -cp "$dir/bin" "$(classof "$f")"
      fi
      echo
      read -r -p "Nhan Enter de quay lai menu..." _ || exit 0
    else
      echo "Lua chon khong hop le: $choice"
    fi
  done
}

while true; do
  echo
  echo "===== Bai 3 (Buoi 3): chon thu muc vi du ====="
  dirs=(VD*/)
  i=0
  for d in "${dirs[@]}"; do
    i=$((i+1))
    n=$(count_java "${d%/}")
    printf " %d) %-6s (%s file)\n" "$i" "${d%/}" "$n"
  done
  echo " K) Chay kiem thu tu dong"
  echo " 0) Thoat"
  read -r -p "Chon: " choice || exit 0
  case "$choice" in
    0) exit 0 ;;
    [Kk]) ./kiem_thu.sh; read -r -p "Nhan Enter de quay lai menu..." _ || exit 0 ;;
    *)
      if [[ "$choice" =~ ^[0-9]+$ ]] && [ "$choice" -ge 1 ] && [ "$choice" -le "${#dirs[@]}" ]; then
        chon_file "${dirs[$((choice-1))]%/}"
      else
        echo "Lua chon khong hop le: $choice"
      fi
      ;;
  esac
done
