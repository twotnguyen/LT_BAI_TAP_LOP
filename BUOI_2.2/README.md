# Bài 2 (Buổi 2.2): Luồng xuất, luồng ký tự, luồng lọc, luồng đệm, Scanner/PrintWriter

Bài làm Java cho các ví dụ trong `Buoi2-2.pdf`: VD01 đến VD05, kèm phần mở rộng.

## Cách chạy nhanh

Mở menu, gõ số của ví dụ rồi Enter:

```bash
cd LT_BAI_TAP_LOP/BUOI_2.2 && bash menu.sh
```

Menu tự xóa `bin/` và biên dịch lại mã nguồn mới nhất mỗi lần mở.

Chạy toàn bộ kiểm thử:

```bash
cd LT_BAI_TAP_LOP/BUOI_2.2 && bash kiem_thu.sh
```

Kết quả hiện tại: **22/22 pass**.

## Danh sách file

| File | Nội dung |
|---|---|
| `VD01_1.java` | Ghi 2 byte đơn (`write(int)`) và chuỗi đã chuyển sang `byte[]` |
| `VD01_2.java` | Ghi 2 byte đơn và chuỗi bằng `getBytes()` |
| `VD01_3.java` | Copy file `input.txt` sang `out.txt` bằng `FileInputStream`/`FileOutputStream` |
| `VD02_1.java` | Đọc từng dòng `data.txt` bằng `FileReader` + `BufferedReader` |
| `VD02_2.java` | Đọc mảng `char[]` bằng `CharArrayReader`. Mở rộng: nhập chuỗi từ bàn phím |
| `VD02_3.java` | Ghi chuỗi bằng `FileWriter`, đọc lại theo khối 5 ký tự. Mở rộng: nhập chuỗi |
| `VD03_1.java` | Ghi chuỗi qua `FilterOutputStream`. Mở rộng: nhập chuỗi |
| `VD03_2.java` | Đọc lại `testout.txt` bằng `BufferedInputStream` |
| `VD03_3.java` | Ghi số nguyên, chuỗi, số thực bằng `DataOutputStream` |
| `VD03_4.java` | Đọc lại đúng thứ tự bằng `DataInputStream` |
| `VD03_4MR.java` | Mở rộng VD03-4: nhập từ bàn phím, tự phân loại số nguyên / chuỗi / số thực |
| `VD04_1.java` | So sánh thời gian ghi có và không có `BufferedOutputStream` |
| `VD05_1.java` | `Scanner` nhập tên và tuổi, in lời chào |
| `VD05_2.java` | `PrintWriter` ghi chuỗi, số thực, boolean |
| `kiem_thu.sh` | Kiểm thử tự động |
| `menu.sh` | Menu chọn ví dụ |
| `du_lieu/` | Thư mục dữ liệu: `input.txt`, `data.txt` (giữ nguyên) và các file kết quả |

## Dữ liệu

Các ví dụ đọc và ghi trong thư mục `du_lieu/`, thay cho đường dẫn `E:\LTM\...` trong đề vì máy này không có ổ `E:`.

- `input.txt`, `data.txt`: dữ liệu gốc, chương trình không ghi đè.
- Các file kết quả (`out.txt`, `out-data.txt`, `testout.txt`, `filedata.txt`, `ketqua.txt`, ...) được tạo lại mỗi lần chạy.

## Các điểm đã sửa so với đề

- **VD01-1:** đề ghi cả mảng 15 byte nên file có thêm 3 byte `0` ở cuối. Chương trình chỉ ghi 12 byte có dữ liệu, file đúng 14 byte, nội dung `ITHUTECH-ILOVE`.
- **VD04-1:** đề ghi đè `E:/LTM/data.txt`, trùng với file dữ liệu của VD02-1. Chương trình ghi sang `du_lieu/timing.txt`.
- **Đóng file:** các ví dụ dùng `try-with-resources`, nên file được đóng kể cả khi có lỗi.
- **VD02-3:** dùng `read(char[]) != -1` thay cho `ready()`, vì `ready()` không đáng tin khi đọc file.

## Ghi chú về từng ví dụ

- **VD02-2, VD02-3, VD03-1 (mở rộng):** Enter để dùng dữ liệu mặc định trong đề.
- **VD03-2** cần chạy **VD03-1** trước. **VD03-4** cần chạy **VD03-3** trước. Menu có ghi rõ điều này.
- **VD03-4MR:** cách hiểu mở rộng của tôi. Nhập các từ cách nhau bằng khoảng trắng. Từ nào là số nguyên thì vào nhóm số nguyên, là số thực thì vào nhóm số thực, còn lại là chuỗi. Chương trình ghi theo thứ tự số nguyên → chuỗi → số thực rồi đọc lại và in.
- **VD04-1:** số mili-giây khác nhau tùy máy, nên kiểm thử chỉ kiểm tra định dạng output, không kiểm tra thời gian cụ thể.
- **VD05-1:** đề dùng `nextInt()` nên nhập tuổi không phải số sẽ gây lỗi. Ví dụ không xử lý trường hợp này, đúng với đề.
