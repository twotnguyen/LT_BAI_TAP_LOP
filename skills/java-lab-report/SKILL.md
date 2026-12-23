---
name: java-lab-report
description: Use when the user asks to do Java lab exercises (Java I/O streams, byte/char streams, Scanner, PrintWriter, DataOutputStream, BufferedStream from a HUTECH-style "BUỔI" PDF), set up runnable Java files with a test script, a menu, a README, and build a grading .docx report whose result column has terminal-style screenshots of real runs. Trigger on "làm bài tập buổi", "báo cáo .docx chụp kết quả", "menu chọn bài", "kiem_thu", "BAO_CAO_BUOI".
---

# Java lab: code + tests + menu + README + report

Quy trình đã dùng cho BUOI_2 (luồng byte nhập, thực hành) và BUOI_2.2 (luồng byte xuất, ký tự, lọc, đệm, Scanner/PrintWriter).

## 1. Đọc đề

- Đọc PDF đề (Read tool). Liệt kê mọi ví dụ (VD / BT / TH) và mọi mục **Mở rộng**.
- Đề có đường dẫn Windows (`E:\LTM\...`). Đổi sang thư mục dữ liệu trong project (`du_lieu/`) và ghi lý do vào README.
- Đề có lỗi thì sửa và ghi lại (đã gặp):
  - Ghi cả mảng 15 byte khi chỉ có 12 byte dữ liệu → file thừa 3 byte `0`. Ghi `write(b, 0, len)`.
  - Ví dụ ghi đè file dữ liệu của ví dụ khác (ví dụ `data.txt`). Ghi sang file riêng.
  - Thiếu byte trong mảng so với kết quả đề ghi (thiếu dấu `.`). Thêm byte.

## 2. Viết code (mỗi ví dụ một file .java, class đúng tên file)

- Mọi đường dẫn file: hằng `DIR` trỏ tới `du_lieu/` (absolute, vì máy là macOS).
- Dùng `try-with-resources`. Đọc stdin bằng `new InputStreamReader(System.in, "UTF-8")`.
- Mở rộng nhập từ bàn phím: Enter = giá trị mặc định trong đề.
- Vòng lặp đọc theo khối: **kiểm tra kích thước khối > 0**. `read(byte[0])` trả về 0 mãi, gây treo vô hạn.
- Nhập số sai: hỏi lại, không crash (`NumberFormatException`).
- stdin kết thúc (`readLine()` = null): gán mặc định, không NPE.
- Nếu đầu vào có `\uFFFD` (bộ gõ tiếng Việt hay chèn): in cảnh báo, vẫn chạy.
- Ví dụ đọc theo byte: giữ đúng hành vi đề (`(char) byte`), chữ có dấu sẽ hiện nhiều dòng. Ghi chú trong README.

## 3. Test (kiem_thu.sh)

- Biên dịch vào `bin/`, rồi `check "<tên>" "<thực tế>" "<mong đợi>"` (PASS/FAIL và diff).
- Kỳ vọng tính độc lập: `od -An -tu1` cho byte UTF-8, `awk` cho đếm, `wc -c` cho kích thước file.
- Test treo: `perl -e 'alarm 5; exec @ARGV' java ...` (Mac không có `timeout`).
- Lỗi thường gặp trong test (tự kiểm tra trước khi báo):
  - `grep -c .` bỏ qua dòng trống. Dùng `wc -l` khi output có dòng trống.
  - Câu nhắc (`Nhap ...:`) có thể nằm giữa dòng. Lọc bằng `sed -E 's/Nhap [^:]*: //g'`, không dùng `^`.
  - Dòng output có khoảng đệm (`%4d`). Lọc khoảng trắng đầu dòng trước khi so sánh.
- Kết thúc bằng `TONG KET: N pass, M fail`, `exit $FAIL`.

## 4. Menu (menu.sh)

- Mỗi lần mở: `rm -rf bin && mkdir bin && javac -encoding UTF-8 -d bin *.java`.
- Chọn số → `java -cp bin <CLASS>`, rồi `read -r -p "Nhan Enter..." _ || exit 0`.
- `read ... || exit 0` để Ctrl+D không lặp vô hạn.
- Mục chạy kiểm thử: `./kiem_thu.sh`.

## 5. README.md

- Cách chạy nhanh (menu), chạy test, danh sách file, thư mục dữ liệu, các chỗ đã sửa so với đề, ghi chú từng ví dụ (phụ thuộc thứ tự chạy, cách hiểu mở rộng).

## 6. Báo cáo .docx

Dựng bằng `scripts/build_report.py` với file cấu hình JSON (xem `examples/buoi2-2.json`):

```bash
python3 ~/.claude/skills/java-lab-report/scripts/build_report.py <config.json>
```

- Mẫu là file bảng chấm `CHẤM BÀI BUỔI x-y.docx` (4 cột: Bài tập, Code, Kết quả, Điểm). Script giữ bảng, đổi tiêu đề (`title_old` → `title_new`), điền họ tên, MSSV.
- Cột Code: mã nguồn đầy đủ. Cột Kết quả: mỗi lần chạy (`runs`) một ảnh kiểu Terminal, chạy thật trong pseudo-terminal, có echo phần nhập.
- Output dài hơn 16 dòng được rút gọn ở giữa, ghi `... (bỏ N dòng ở giữa) ...`.
- Cột Điểm để trống (giáo viên chấm).
- Kiểm tra: validate bằng `docx/scripts/office/validate.py --original <mẫu>` nếu có skill docx.
- Không render được PDF nếu máy không có LibreOffice. Nói rõ với người dùng là chưa xem bố cục trong Word.

## Lưu ý khi báo cáo cho người dùng

- Ảnh là output **thật** từ pseudo-terminal, nhưng **không phải** ảnh chụp màn hình. Nói rõ.
- Nếu Word đang mở file báo cáo, sẽ có file khóa `~$...docx`. Yêu cầu đóng Word trước khi mở lại.
- Chữ có dấu tiếng Việt khi đọc theo byte hiện nhiều dòng, không phải lỗi code. Nếu bạn thấy ký tự lạ (`ï¿½`) khi gõ trực tiếp, nguyên nhân thường là bộ gõ, không phải code. Gợi ý copy/dán hoặc kiểm tra bằng `read s; printf '%s' "$s" | od -An -tu1`.
- File do `DataOutputStream` ghi là nhị phân. Mở bằng trình soạn thảo sẽ thấy gần như trống. Dùng `od -c` hoặc chạy chương trình đọc lại để xem.

## Ví dụ tham chiếu

- Dự án BUOI_2 và BUOI_2.2 trong `/Users/twot/Documents/CODE/LTM/BAI_TAP_LOP/` là bản đầy đủ của quy trình này.
- `examples/buoi2-2.json` là cấu hình báo cáo của BUOI_2.2.
