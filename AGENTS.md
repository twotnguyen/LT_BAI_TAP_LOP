# AGENTS.md — Hướng dẫn làm việc với thư mục LT_BAI_TAP_LOP

Thư mục này chứa bài tập môn Lập trình mạng máy tính, chia theo buổi học. Đọc file này trước khi sửa bất kỳ thứ gì.

## 1. Cấu trúc

```
LT_BAI_TAP_LOP/
├── README.md              # Tổng quan toàn bộ thư mục, danh sách buổi
├── AGENTS.md              # File này
├── .agents/skills/        # 2 skill: giai-bai-tap, viet-bao-cao
├── BUOI_2/, BUOI_2.2/, BUOI_3/, BUOI4/, ...
│   ├── README.md          # BẮT BUỘC: mô tả chi tiết nội dung từng bài và cách chạy
│   ├── *.pdf              # Đề của buổi (nguồn, không sửa)
│   ├── menu.sh, kiem_thu.sh
│   ├── <thư mục ví dụ>/   # Ví dụ: VD1/, VD2/... (BUOI_3); mỗi thư mục là một nhóm VD trong PDF
│   └── CHẤM BÀI BUỔI x-MAU.docx, Nguyen_Ngoc_Tinh-<MSSV>.docx   # Mẫu chấm và báo cáo
```

- Thư mục `BUOI_X` (hoặc `BUOI4`) đặt thống nhất theo buổi; mỗi buổi **phải có `README.md`**. Khi thêm, sửa hoặc xóa bài trong buổi đó, cập nhật README của buổi ngay trong cùng lần làm việc. README phải có: danh sách bài, nội dung từng bài (đề gốc và phần mở rộng), cách chạy bằng menu, cách chạy kiểm thử, và các chỗ đã chỉnh so với đề.
- Khi thêm buổi mới, tạo `BUOI_X/README.md` cùng lúc với bài đầu tiên.
- README tổng quan (`LT_BAI_TAP_LOP/README.md`) chỉ liệt kê buổi và trạng thái, không copy nội dung từng bài.

## 2. Quy ước đặt tên (theo buổi và thư mục ví dụ)

Với PDF có mã `VDnn-k` (ví dụ `VD01-1` trong `VD01.pdf`), thư mục và file đặt như sau:

| Loại | Thư mục | File | Class bên trong |
|---|---|---|---|
| Ví dụ `VD01` (PDF), bài 1 | `VD1/` | `VD1-1.java` | `VD1_1` |
| Phần mở rộng | `VD1/` | `VD1-1-MR.java` | `VD1_1_MR` |
| Biến thể đề (ví dụ theo pha) | `VD1/` | `VD1-1.2.java` | `VD1_1_2` |
| Biến thể mở rộng của biến thể | `VD1/` | `VD1-1-MR.2.java` | `VD1_1_MR_2` |

- Tên class = tên file, bỏ `.java`, đổi `-` và `.` thành `_`.
- Vì tên file có `-` hoặc `.` nên **không** khai báo `public` class. Chỉ được dùng `public` khi tên file trùng tên class.
- Class phụ (`MyThread`, `DemThread`...) lồng bên trong class chính dạng `static class`, để nhiều file trong cùng thư mục không đụng tên.
- Thư mục `VD1`, `VD2`... phải khớp với nhóm trong PDF (không dùng `VD01` trong tên thư mục). Menu và kiểm thử tự phát hiện mọi thư mục có tên `VD*`.

## 3. Nguyên tắc khi làm bài

- **Giữ code mẫu trong PDF** làm phần đề. Chỉ đổi tên class và thêm `import` nếu thiếu. Nếu code mẫu sai (ví dụ `count++ == 10` in 11 dòng), giữ nguyên và ghi chú trong README, không tự sửa lặng lẽ.
- **Phần mở rộng** phát triển từ chính code mẫu với thay đổi nhỏ nhất đạt yêu cầu. Không viết lại cấu trúc, không thêm tính năng ngoài đề.
- Biên dịch để kiểm tra trong thư mục tạm (scratchpad), không để `.class` trong thư mục bài. Riêng `bin/` do `menu.sh` và `kiem_thu.sh` tạo là bình thường.
- Mọi thay đổi code phải được chạy thử. Với bài có `sleep` hoặc thread, kiểm tra số dòng, thứ tự và thời gian, không chỉ xem bằng mắt.
- Sau mỗi thay đổi trong buổi, chạy `bash kiem_thu.sh` trong thư mục buổi đó. Kết quả phải là `0 fail` trước khi báo xong. Nếu có FAIL thì nói rõ, không giấu.
- Bài kiểm thử không được che lỗi: đếm đúng loại dòng cần đếm (ví dụ không đếm dòng thông báo khi đếm dòng ngày).

## 4. Quy tắc với file của người dùng

- **Không xóa** file đề PDF, file chấm bài `CHẤM BÀI...docx`, file báo cáo `Nguyen_Ngoc_Tinh-*.docx`, và file `.java` do người dùng tự sửa, trừ khi họ yêu cầu rõ ràng và xác nhận trước.
- Được phép xóa an toàn: thư mục `bin/`, `.DS_Store`, file khóa `~$*.docx`.
- Thư mục gốc không còn chứa file `.java` (đã dọn các file `VD01_*` cũ). Không đặt file `.java` mới ở thư mục gốc.
- Không chỉnh file PDF.
- Không để lại file tạm trong thư mục dự án.

## 5. Báo cáo .docx

- Dùng skill `viet-bao-cao` khi cần cập nhật báo cáo.
- Báo cáo chỉ điền **code** và **mô tả đề**. **Hình ảnh kết quả do người dùng tự chụp và chèn**, agent không tạo ảnh và không xóa ảnh có sẵn khi chưa được hỏi.
- Luôn sao lưu báo cáo trước khi sửa, và kiểm tra file zip và XML sau khi ghi.

## 6. Ngôn ngữ và giao tiếp

- Viết tài liệu, chú thích, thông báo cho người dùng bằng tiếng Việt có dấu đầy đủ.
- Tên class, tên file, lệnh và từ khóa Java giữ nguyên.
- Khi báo cáo kết quả, nêu rõ đã kiểm tra gì, chưa kiểm tra gì, và rủi ro (ví dụ bài chạy lâu, phụ thuộc thời gian).

## 7. Môi trường

- macOS, shell zsh/bash 3.2 (không có `timeout`; dùng `perl -e 'alarm N; exec @ARGV'`).
- JDK 24 đã cài. Mã nguồn tương thích Java 8 trở lên khi có thể (ví dụ `String.repeat` cần Java 11, tránh dùng nếu không cần).
- Không có LibreOffice. Không kiểm tra được bố cục `.docx` bằng render, chỉ kiểm tra XML.
