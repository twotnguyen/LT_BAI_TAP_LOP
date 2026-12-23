# Bài 4: Quản lý địa chỉ kết nối mạng (Buổi 4)

Bài làm Java cho tài liệu `VD01.pdf` (lớp `InetAddress`), `VD02.pdf` (lớp `URL`) và `VD03-1.pdf`..`VD03-5.pdf` (lớp `URLConnection`, `HttpURLConnection`). Mỗi ví dụ có đề chính và phần mở rộng (MR nếu đề có yêu cầu).

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI4/`).
- Cần kết nối mạng khi phân giải các tên miền thật (như `hutech.edu.vn`, `www.google.com`).

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI4 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD1`, `VD2`, `VD3`), hoặc `K` để chạy kiểm thử, `0` để thoát.
2. Chọn file trong thư mục đó. Menu biên dịch lại thư mục đã chọn vào `VD*/bin/`, chạy bài, rồi chờ Enter để quay lại.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI4 && bash kiem_thu.sh
```

Script biên dịch mọi thư mục `VD*/`, rồi kiểm thử các bài `VD1-1`..`VD1-3`, `VD2-1`..`VD2-2` và `VD3-1`..`VD3-5` (đề và mở rộng). Kết quả hiện tại: **36 pass, 0 fail**.

## Cấu trúc thư mục

```
BUOI4/
├── README.md                          # File này
├── menu.sh, kiem_thu.sh               # Menu và kiểm thử
├── VD01.pdf, VD02.pdf, VD03-*.pdf     # Đề (không sửa)
├── VD1/, VD2/, VD3/                   # Các nhóm ví dụ (InetAddress, URL, URLConnection)
├── CHẤM BÀI BUỔI 4.docx               # Mẫu chấm
└── Nguyen_Ngoc_Tinh_2380614851.docx   # Báo cáo
```

## Danh sách bài

Quy ước tên: `VDn-k.java` là đề chính (code mẫu trong PDF), `VDn-k-MR.java` là phần mở rộng.

### VD1: Lớp InetAddress (`VD01.pdf`)

| File | Nội dung |
|---|---|
| `VD1-1.java` | Đề: nhập tên miền, phân giải IP và xác định lớp mạng A, B hay C |
| `VD1-1-MR.java` | Mở rộng: liệt kê tất cả IP (`getAllByName`) và xác định lớp mạng (IPv4) / IPv6. Nhấn Enter dùng mặc định `hutech.edu.vn` |
| `VD1-2.java` | Đề: lấy IP localhost, phân giải `www.hutech.edu.vn` và liệt kê tất cả IP của `www.google.com` |
| `VD1-2-MR.java` | Mở rộng: nhập tên miền cụ thể và tên miền muốn kiểm tra tất cả IP từ bàn phím |
| `VD1-3.java` | Đề: nhập 2 tên miền, kiểm tra có cùng địa chỉ IP hay không |
| `VD1-3-MR.java` | Mở rộng: hiển thị chi tiết IP từng tên miền khi khác IP, hoặc gộp chung khi cùng IP |

Ghi chú:
- **VD1-2 gốc:** giữ nguyên dòng `System.out.println("Host name: " + ip.getHostAddress());` theo đúng code mẫu trong PDF (bản MR đổi thành `IP address:` cho rõ ràng hơn).
- **VD1-1-MR:** khi tên miền trả về cả IPv6, chương trình chỉ xét lớp mạng A/B/C đối với địa chỉ IPv4 (4 byte), còn IPv6 được ghi chú là `Dia chi IPv6`.
- **Kiểm thử tên miền lỗi:** một số mạng/ISP chuyển hướng tên miền không tồn tại sang IP thông báo, nên kiểm thử dùng chuỗi có ký tự không hợp lệ (`ten mien loi!`) để kích hoạt `UnknownHostException` ổn định.

### VD2: Lớp URL (`VD02.pdf`)

| File | Nội dung |
|---|---|
| `VD2-1.java` | Đề: tách và hiển thị các thành phần của URL (`protocol`, `host`, `port`, `file`, `anchor`, `query`) |
| `VD2-1-MR.java` | Mở rộng: chạy 2 URL khác nhau với 2 port khác nhau (`80` và `8080`) |
| `VD2-2.java` | Đề: mở luồng đọc trực tiếp từ `https://dantri.vn/` bằng `openStream()` và in mã HTML |
| `VD2-2-MR.java` | Mở rộng: lưu tự động mã HTML thành file `trang_tai_ve.html` và mở chạy local bằng trình duyệt mặc định |

Ghi chú:
- **JDK 20+ deprecation:** `new URL(String)` được giữ nguyên theo code mẫu trong PDF nên `javac` có thông báo deprecation khi biên dịch, chương trình vẫn chạy bình thường.
- **VD2-2-MR:** khi chạy trong `kiem_thu.sh`, JVM chạy ở chế độ `-Djava.awt.headless=true` để không bật cửa sổ trình duyệt; khi chạy từ `menu.sh`, chương trình tự mở `trang_tai_ve.html` bằng trình duyệt mặc định.

### VD3: Lớp URLConnection & HttpURLConnection (`VD03-1.pdf` .. `VD03-5.pdf`)

| File | Nội dung |
|---|---|
| `VD3-1.java` | Đề: đọc nội dung trang `https://example.com` qua `URLConnection` (`openConnection()` + `getInputStream()`) |
| `VD3-1-MR.java` | Mở rộng: đặt `User-Agent` để tránh bị chặn và báo lỗi cụ thể thay vì chỉ in `"Error!"` |
| `VD3-2.java` | Đề: liệt kê trường header HTTP bằng `getHeaderFieldKey(i)` bắt đầu từ `i = 0` |
| `VD3-2-MR.java` | Mở rộng: khắc phục lỗi không hiển thị kết quả (`getHeaderFieldKey(0)` trả về `null` nên lặp từ `i = 1`, in riêng status ở `0`, kèm `User-Agent`) |
| `VD3-3.java` | Đề: lấy thời điểm server trả về dữ liệu (`connection.getDate()`) và hiển thị |
| `VD3-4.java` | Đề: tải toàn bộ mã nguồn HTML của `https://www.google.com` bằng `HttpURLConnection` và lưu vào `source_code.html` |
| `VD3-5.java` | Đề: kiểm tra mã trạng thái HTTP (`getResponseCode()`) khi kết nối tới `https://www.google.com` |

Ghi chú:
- **VD3-3, VD3-4, VD3-5** không có phần mở rộng trong các file PDF đề nên không tạo file `-MR`.
- **VD3-2 gốc:** code mẫu PDF lặp từ `i = 0` nên `getHeaderFieldKey(0)` trả về `null` và không in header nào; đã sửa thành in `getHeaderField(0)` và lặp từ `i = 1` theo yêu cầu để hiển thị được kết quả.
- **Menu 2 trường hợp trong `VD3`:** tất cả các bài trong `VD3/` đều có menu chọn `1` (trang chạy được, mặc định khi Enter) hoặc `2` (trang báo lỗi / không lấy được dữ liệu) để dễ kiểm thử cả hai nhánh.

## Quy ước khi thêm bài

- Khi có thêm tài liệu buổi 4 (`VD02.pdf`, `VD03.pdf`...), tạo thư mục `VD2/`, `VD3/` tương ứng và đặt tên file theo quy ước trên.
- Thêm kiểm thử tương ứng vào `kiem_thu.sh` và cập nhật bảng trong file này.
