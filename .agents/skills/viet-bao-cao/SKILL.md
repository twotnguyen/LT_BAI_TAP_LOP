---
name: viet-bao-cao
description: Dùng khi cập nhật báo cáo .docx của một buổi trong LT_BAI_TAP_LOP (bảng Bài tập | Code | Kết quả | Điểm) bằng mã nguồn Java hiện có. Chỉ chép code và mô tả đề. Ảnh kết quả do người dùng tự chụp và chèn, agent không tạo ảnh và không xóa ảnh có sẵn.
---

# Viết báo cáo buổi (chỉ code và mô tả)

## Khi nào dùng

- Người dùng nói "cập nhật báo cáo", "chép code vào báo cáo", "đưa code vào docx", hoặc vừa thêm/sửa bài và cần đồng bộ báo cáo.
- Không dùng để làm bài (việc đó là skill `giai-bai-tap`) và không dùng để chụp hay tạo ảnh kết quả.

## Quy tắc không được vi phạm

1. **Không tạo ảnh kết quả.** Người dùng tự chụp và chèn. Không chạy chương trình để sinh ảnh, không dựng ảnh terminal.
2. **Không xóa hoặc thay ảnh có sẵn** trong cột Kết quả. Script đã giữ nguyên. Nếu code mới không còn khớp ảnh cũ, chỉ báo cho người dùng, không tự xóa.
3. **Sao lưu trước khi ghi.** Sao lưu vào thư mục scratchpad, không để bản sao trong thư mục bài.
4. **Không sửa cột Điểm** và dòng TỔNG ĐIỂM.
5. **Không tự thêm bài** không có trong PDF của buổi.
6. Word đang mở file thì không ghi được. Yêu cầu người dùng đóng Word (có file khóa `~$...docx`) trước.

## Quy trình

### 1. Đọc ngữ cảnh

- Đọc `LT_BAI_TAP_LOP/AGENTS.md` và `BUOI_X/README.md` để biết thư mục ví dụ, tên file, và nhóm trong PDF.
- Xác định file báo cáo: `BUOI_X/Nguyen_Ngoc_Tinh-<MSSV>.docx`. Nếu chưa có, lấy file `CHẤM BÀI BUỔI X-MAU.docx` làm mẫu và báo cho người dùng biết vì đây là bước thủ công.
- Kiểm tra bảng có đúng 4 cột, có dòng tiêu đề, dòng mục và dòng TỔNG ĐIỂM (có thể có hoặc không có dòng nhóm). Nếu file mẫu là bảng phẳng chưa có dòng nhóm và đang làm cuốn chiếu (ví dụ `BUOI4`), script sẽ giữ nguyên các hàng chưa có trong config.

### 2. Lập cấu hình

- Copy `examples/buoi3.json` làm mẫu, rồi sửa:
  - `docx`: đường dẫn báo cáo.
  - `backup_dir`: thư mục scratchpad.
  - `base_dir`: thư mục `BUOI_X` (hoặc `BUOI4`).
  - `student` *(tùy chọn)*: `{"name": "...", "mssv": "..."}` để điền tự động nếu dòng Họ tên / MSSV đang trống.
  - `groups`: mỗi nhóm có `title` (chữ in hoa đúng như mẫu), và danh sách `items`.
- Mỗi item có:
  - `label`: đúng text ở cột Bài tập (ví dụ `VD01-1`).
  - `files`: các file `.java` theo thứ tự muốn hiển thị. Đường dẫn tính từ `base_dir`.
  - `desc`: mô tả đề và mở rộng, chỉ dùng khi dòng là mới.
  - `extra_desc`: dòng bổ sung cho dòng đã có (ví dụ biến thể mới). Script không thêm trùng nếu chạy lại.
- Vai trò hiển thị của file được suy ra từ tên: `X.java` là đề, `X.2.java` là đề theo pha, `X-MR.java` là mở rộng, `X-MR.2.java` là mở rộng theo pha.

### 3. Chạy

```bash
python3 ~/Documents/CODE/LTM/LT_BAI_TAP_LOP/.agents/skills/viet-bao-cao/scripts/build_bao_cao.py <config.json>
```

Hoặc dùng đường dẫn tuyệt đối tới `scripts/build_bao_cao.py` trong thư mục dự án.

### 4. Kiểm tra (bắt buộc trước khi báo xong)

- Đếm ảnh trước và sau bằng `<w:drawing` trong `word/document.xml`. Số phải không đổi, trừ khi người dùng đã yêu cầu bỏ ảnh.
- Đếm số dòng trong bảng. Phải bằng số dòng mong đợi (header + nhóm + mục + TỔNG).
- Mỗi item phải có đúng số khối `Mã nguồn (...)` bằng số file trong `files`.
- Zip đọc được (`testzip()` trả về `None`) và XML parse được (script đã kiểm tra).
- Chạy script hai lần trên bản sao để xác nhận không trùng dòng mô tả.

### 5. Báo cáo cho người dùng

- Nêu các bài đã cập nhật code, dòng mô tả nào được thêm.
- Nêu số ảnh được giữ nguyên. Nếu code của một bài đã đổi so với ảnh đang có, nói rõ bài nào cần chụp lại.
- Nói rõ chưa mở file bằng Word (máy có thể không có LibreOffice để render). Chỉ kiểm tra cấu trúc.
- Nêu đường dẫn bản sao lưu.

## Lưu ý kỹ thuật

- Cột Code dùng Courier New cỡ 8pt. Nhãn khối bằng chữ đậm cỡ 9pt. Khối đề và mở rộng cách nhau bằng một dòng trống.
- Script xóa `w14:paraId` và `w14:textId` khi tạo dòng mới để tránh trùng. Các dòng có sẵn trong báo cáo có thể đã trùng từ trước. Không cần xử lý trừ khi Word báo lỗi.
- Tên file có dấu `-` và `.` đều hiển thị nguyên văn trong nhãn.
- Skill cũ `LT_BAI_TAP_LOP/skills/java-lab-report` tạo ảnh bằng pseudo-terminal. Không dùng nó cho quy trình này, vì yêu cầu hiện tại là người dùng tự chụp ảnh.
