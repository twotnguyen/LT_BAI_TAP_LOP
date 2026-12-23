---
name: giai-bai-tap
description: Dùng khi làm bài tập Java của một buổi trong LT_BAI_TAP_LOP từ file PDF đề (VD01.pdf, VD02.pdf...). Lấy code mẫu nguyên văn trong PDF làm phần đề, rồi làm phần mở rộng bằng thay đổi ít nhất. Kèm kiểm thử tự động, menu, và cập nhật README của buổi.
---

# Giải bài tập buổi (code mẫu trước, mở rộng bằng thay đổi tối thiểu)

## Khi nào dùng

- Người dùng đưa một PDF đề và nhờ làm bài, hoặc nhờ làm phần mở rộng, hoặc nhờ thêm biến thể (`.2`).
- Không dùng để viết báo cáo (việc đó là skill `viet-bao-cao`).

## Đọc trước

- `LT_BAI_TAP_LOP/AGENTS.md`: quy ước tên, nguyên tắc, quy tắc với file người dùng.
- `BUOI_X/README.md`: danh sách bài đã làm và cách chạy.

## Quy trình

### 1. Đọc đề

- Đọc toàn bộ PDF bằng Read. Liệt kê mọi bài (VD, BT, TH) và mọi mục **Mở rộng**.
- Với mỗi bài, ghi lại: code mẫu nguyên văn, kết quả mẫu, và yêu cầu mở rộng.
- Nếu PDF không có phần mở rộng cho một bài, không tự tạo file MR. Nói rõ với người dùng.
- Nếu đề thiếu hoặc mâu thuẫn (ví dụ "thread thứ 2 chạy sau thread thứ 3 ba giây"), chọn cách hiểu hợp lý nhất, ghi rõ trong README và trong báo cáo cuối việc đã chọn cách nào.

### 2. Đặt tên và tổ chức thư mục

- Mỗi nhóm `VDnn` trong PDF là một thư mục `VDn/` (không có số 0 đứng đầu).
- File: `VDn-k.java` (đề), `VDn-k-MR.java` (mở rộng), `VDn-k.2.java` (biến thể đề), `VDn-k-MR.2.java` (biến thể mở rộng).
- Class đặt tên bằng `_` thay cho `-` và `.`: `VDn-k.2` thành `VDn_k_2`.
- Không dùng `public` class khi tên file có `-` hoặc `.`.
- Class phụ lồng bên trong dạng `static class`, để các file cùng thư mục không đụng tên (ví dụ hai file đều có `MyThread`).

### 3. Viết phần đề

- Giữ nguyên code mẫu trong PDF. Chỉ được đổi tên class cho khớp file, thêm `import` nếu thiếu, và chuyển class phụ vào trong.
- Nếu code mẫu sai so với đề (ví dụ `count++ == 10` in 11 dòng trong khi đề yêu cầu 10), **không tự sửa lặng lẽ**. Hỏi người dùng hoặc giữ nguyên và ghi chú. Nếu người dùng đã chọn sửa thì sửa và ghi chú trong README.
- Nếu người dùng đã tự chỉnh file (xem thông báo "changed on disk"), coi trạng thái trên đĩa là đúng, không hoàn tác.

### 4. Viết phần mở rộng

- Xuất phát từ đúng code đề (đã có ở file `-MR` trước đó hoặc file đề), làm thay đổi nhỏ nhất đạt yêu cầu.
- Thói quen tốt đã kiểm chứng:
  - Thêm một đoạn `sleep` hoặc một nhánh `if` thay vì viết lại vòng lặp.
  - Muốn `main` đọc được bộ đếm của thread: đưa biến cục bộ thành field `volatile` (hoặc `AtomicInteger`). Biến cục bộ trong `run()` không đọc được từ thread khác.
  - Dừng theo điều kiện (ví dụ bộ đếm đạt 10), không dừng theo thời gian (`sleep(5000)`). Thời gian không đảm bảo số lần lặp.
  - Đếm "sau khi in" hoặc "trước khi in" phải khớp với yêu cầu. Kiểm tra số dòng trên đầu ra thật, vì `i++ == N` và `++i == N` khác nhau một lần.
- Đầu vào từ bàn phím (nếu đề yêu cầu hoặc người dùng muốn): Enter cho giá trị mặc định, nhập số để dùng số đó, nhập sai thì dùng mặc định và báo. Bộ đọc: `BufferedReader` trên `System.in`, xử lý `readLine()` trả về `null`.
- Không thêm tính năng ngoài đề. Không đổi các phần không liên quan. Không tự thêm `try-catch`, `.trim()` hay giá trị mặc định khi nhấn Enter nếu đề gốc và yêu cầu mở rộng không nhắc tới.
- Với bài mạng (`InetAddress.getAllByName()`): tên miền có thể trả về cả IPv6 (16 byte). Phải kiểm tra `b.length == 4` trước khi xét lớp mạng A/B/C theo `b[0]` để tránh nhận nhầm IPv6 là lớp A.

### 5. Kiểm chứng (bắt buộc)

- Biên dịch thử trong thư mục scratchpad, không để `.class` trong thư mục bài:
  ```bash
  javac -encoding UTF-8 -d <scratch>/x VD1/*.java
  ```
- Chạy từng bài, xem đầu ra thật. Với bài có `sleep` lâu, dùng alarm (Mac không có `timeout`):
  ```bash
  perl -e 'alarm 30; exec @ARGV' java -cp <dir> VD1_1
  ```
- Với bài nhận đầu vào, truyền đầu vào bằng `printf '\n' |` hoặc `printf '3\n' |`.
- Kiểm tra bằng số liệu, không bằng mắt: số dòng, số dòng của từng thread, thứ tự theo pha, giá trị dừng, thời gian tổng.
- Tránh kiểm tra sai trong bộ test:
  - `grep -c .` đếm cả dòng thông báo. Đếm đúng loại dòng cần đếm (ví dụ `grep -v 'nghỉ'`).
  - Output có câu nhắc (`Nhap ...:`) nằm cùng dòng với kết quả đầu tiên. Lọc câu nhắc trước khi đếm.
  - Biến `out` bị ghi đè giữa các lần chạy. Đặt tên biến riêng khi kiểm tra nhiều lần chạy.
  - Giới hạn alarm quá ngắn làm bài bị dừng giữa chừng và báo FAIL giả. Đặt alarm lớn hơn thời gian chạy đủ khoảng 30%.
  - Kết quả thread phụ thuộc thời gian: chỉ kiểm tra cận (ví dụ tổng thời gian ≥ 2s), không kiểm tra thứ tự cố định.
- Bài kết quả không cố định (xen kẽ, race condition): kiểm tra tính chất bất biến (không có số âm, mỗi pha đủ 2 dòng cùng `i`), không kiểm tra thứ tự cụ thể.

### 6. Cập nhật kiểm thử, menu, README

- Thêm kiểm thử tương ứng vào `kiem_thu.sh` của buổi. Bộ kiểm thử phải chạy được từ đầu đến cuối với `bash kiem_thu.sh` và kết thúc `TONG KET: N pass, 0 fail`.
- `menu.sh` tự phát hiện thư mục `VD*` và file `.java`. Kiểm tra tên hiển thị và thứ tự, nếu cần sửa hàm `classof` (đổi `-` và `.` thành `_`) và `listjava` (thứ tự: gốc, `.2`, `-MR`, `-MR.2`).
- Cập nhật `BUOI_X/README.md`: danh sách bài, nội dung từng file, ghi chú các chỗ đã chỉnh so với đề, thời gian chạy, số kiểm thử hiện tại.

### 7. Báo cáo kết quả cho người dùng

Ngắn gọn, theo thứ tự:
1. Đã làm gì (file nào, bài nào).
2. Kết quả kiểm thử (`N pass, M fail`).
3. Các lựa chọn đã đưa ra khi đề không rõ, để người dùng đổi nếu cần.
4. Chưa kiểm tra gì (ví dụ chạy trong terminal thật, mở Word).
5. Rủi ro (bài chạy lâu, phụ thuộc thời gian, báo cáo cũ không khớp code mới).

## Sai lầm đã gặp (đừng lặp lại)

- Đặt `public class VD1-1` trong file `VD1-1.java`: javac báo lỗi. Bỏ `public`.
- Hai file trong cùng thư mục cùng khai báo class `DemThread` ở mức top-level: "duplicate class". Lồng vào trong class chính.
- Đặt file `.2.java` hoặc file thử nghiệm trong thư mục gốc của buổi, làm `javac *.java` lỗi và kiểm thử không chạy. Chỉ biên dịch trong thư mục con của từng nhóm.
- Viết kiểm thử cho phiên bản cũ, sau đó đổi code làm kiểm thử FAIL. Khi đổi định dạng đầu ra, cập nhật kiểm thử cùng lúc.
- Dùng `timeout` (không có trên macOS). Dùng `perl -e 'alarm N; exec @ARGV'`.
- Dùng `grep -c '^Thread-0 '` khi đầu ra có khoảng đệm đầu dòng hoặc dòng tiêu đề. Lọc khoảng trắng trước, hoặc đếm bằng regex đầy đủ.
- Sửa điều kiện dừng mà quên kiểm tra số dòng thật. Luôn chạy và đếm.
- Test `UnknownHostException` bằng tên miền `.invalid` trên mạng có DNS hijack của nhà mạng (trả về IP trang thông báo). Dùng chuỗi sai cú pháp hostname (chứa khoảng trắng / `!`, ví dụ `"ten mien loi!"`) để kích hoạt lỗi ổn định.
