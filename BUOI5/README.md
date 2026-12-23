# Bài 5: Lập trình Socket TCP – Time Protocol (Buổi 5)

Bài làm Java cho tài liệu `VD01.pdf`..`VD06.pdf` (`VD05-1`..`VD05-6`): Time Protocol, Daytime Protocol, thông tin Socket, và 3 cặp Client/Server TCP tự tạo. Mỗi ví dụ có phần cơ bản (đề) và phần mở rộng (`-MR`).

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI5/`).
- Cần kết nối internet và cho phép kết nối ra cổng `37` và `13` (`time.nist.gov`) khi chạy trường hợp có mạng.

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI5 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD1`), hoặc `K` để chạy kiểm thử tự động, `0` để thoát.
2. Chọn file trong thư mục đó (`VD1-1.java` hoặc `VD1-1-MR.java`). Menu biên dịch lại vào `VD1/bin/`, chạy bài, rồi chờ Enter để quay lại.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI5 && bash kiem_thu.sh
```

Script biên dịch mọi thư mục `VD*/`, sau đó kiểm thử toàn bộ `VD1`..`VD6` (đề và mở rộng). Giữa các lần gọi `time.nist.gov` có nghỉ 7 giây để tránh bị server giới hạn tần suất. Tổng cộng có 21 kiểm thử.

## Cấu trúc thư mục

```
BUOI5/
├── README.md                          # File này
├── menu.sh, kiem_thu.sh               # Menu và kiểm thử
├── VD01.pdf ... VD06.pdf              # Đề (không sửa)
├── VD1/ ... VD6/                      # Nhóm ví dụ VD01..VD06 (VD05-1..VD05-6)
├── CHẤM BÀI BUỔI 5.docx               # Mẫu chấm
└── NguyenNgocTinh-2380614851.docx     # Báo cáo
```

## Danh sách bài

Quy ước tên: `VDn-k.java` là đề chính (code mẫu trong PDF), `VDn-k-MR.java` là phần mở rộng.

### VD1: Time Protocol Client (`VD01.pdf` – `VD05-1`)

| File | Nội dung |
|---|---|
| `VD1-1.java` | Đề: `TCPTimeClient` kết nối `time.nist.gov:37`, nhận 4 byte nhị phân (số giây kể từ 1/1/1900), chuyển sang thời gian Unix và in ra `Date` |
| `VD1-1-MR.java` | Mở rộng: giữ nguyên toàn bộ code đề, chỉ bổ sung in thêm dòng `Ket qua nhan duoc la: <secondsSince1900>` trước dòng `Giai ma ngay gio: <now>` |

Ghi chú:
- **Code mẫu (`VD1-1.java`):** giữ nguyên văn từ `TCPTimeClient.java` trong `VD01.pdf`, chỉ đổi tên class thành `VD1_1`, bỏ `public` theo quy ước đặt tên file có dấu `-`, và thêm các `import` cần thiết.
- **Phần mở rộng (`VD1-1-MR.java`):** chỉ sửa tối thiểu phần hiển thị đầu ra để khớp yêu cầu trong `VD01.pdf`.
- **Kiểm thử lỗi kết nối:** truyền tham số `args[0] = "ten mien loi!"` để kích hoạt `UnknownHostException` ổn định và kiểm tra thông báo `Unable to communicate with server.` mà không cần ngắt mạng thật.

### VD2: Daytime Protocol Client (`VD02.pdf` – `VD05-2`)

| File | Nội dung |
|---|---|
| `VD2-1.java` | Đề: `TimeClientEx1` kết nối `time.nist.gov:13`, đọc chuỗi thời gian ASCII theo giao thức Daytime Protocol và in `It is <timeString> at time.nist.gov` |
| `VD2-1-MR.java` | Mở rộng: giữ nguyên phần kết nối/đọc từ đề, in dòng `Ket qua nhan duoc la: <timeString>`, tách ngày giờ UTC (`yy-MM-dd HH:mm:ss`) và chuyển sang giờ địa phương dạng `Giai ma ngay gio: dd/MM/yyyy HH:mm:ss` |

Ghi chú:
- **Code mẫu (`VD2-1.java`):** giữ nguyên văn từ `TimeClientEx1.java` trong `VD02.pdf`, chỉ đổi tên class thành `VD2_1`, bỏ `public` theo quy ước đặt tên file có dấu `-`, và thêm các `import` cần thiết.
- **Phần mở rộng (`VD2-1-MR.java`):** có comment `// Nâng cấp:` đánh dấu đoạn thay đổi so với `VD2-1.java`.
- **Giới hạn tần suất `time.nist.gov`:** server NIST có thể từ chối hoặc trả về rỗng/timeout nếu truy vấn liên tiếp quá nhanh (< 4 giây).

### VD3: Thông tin Socket (`VD03.pdf` – `VD05-3`)

| File | Nội dung |
|---|---|
| `VD3-1.java` | Đề: `BaiTapTH_ThongTinSocket` kết nối tên miền nhập từ bàn phím trên cổng `80`, in địa chỉ/cổng cục bộ và địa chỉ/cổng máy đích |
| `VD3-1-MR.java` | Mở rộng: giữ nguyên phần đề, bổ sung `layIpWan()` (qua `https://api.ipify.org`) để in thêm dòng `Dia chi IP WAN:` trong mục thông tin cục bộ |

Ghi chú:
- **Code mẫu (`VD3-1.java`):** giữ nguyên văn từ `BaiTapTH_ThongTinSocket.java` trong `VD03.pdf`, chỉ đổi tên class thành `VD3_1`, bỏ `public` và thêm các `import` cần thiết.
- **Phần mở rộng (`VD3-1-MR.java`):** có comment `// Nâng cấp:` đánh dấu hàm `layIpWan()` và dòng in `Dia chi IP WAN:`. Nếu không lấy được IP WAN, trả về `Khong lay duoc` để không ảnh hưởng phần hiển thị Socket.

### VD4: TCP Client/Server chuyển chữ in hoa (`VD04.pdf` – `VD05-4`, cổng `2007`)

| File | Nội dung |
|---|---|
| `VD4-1-Server.java` | Đề: `TCPServerEx1` lắng nghe cổng `2007`, nhận chuỗi từ Client, chuyển in hoa và gửi trả lại; gõ `"exit"` để thoát |
| `VD4-1-Client.java` | Đề: `TCPClientEx1` kết nối `127.0.0.1:2007`, nhập chuỗi gửi lên Server và in phản hồi |
| `VD4-1-Server-MR.java` | Mở rộng: in `Server listening...`, chuỗi nhận được (`Da nhan chuoi:`) và kết quả xử lý (`Da xu ly, KQ là:`) |
| `VD4-1-Client-MR.java` | Mở rộng: thêm lời nhắc `Nhap chuoi ky tu gui den server:` và nhãn `Nhan phan hoi tu server:` |

### VD5: TCP Client/Server tính toán (`VD05.pdf` – `VD05-5`, cổng `1234`)

| File | Nội dung |
|---|---|
| `VD5-1-Server.java` | Đề: `TCPServerEx2` lắng nghe cổng `1234`, nhận chuỗi `so1@pheptoan@so2` và trả về kết quả (`+`, `-`, `*`, `/`) |
| `VD5-1-Client.java` | Đề: `TCPClientEx2` nhập 2 số nguyên và phép toán gửi lên Server, in `Ket qua:` |
| `VD5-1-Server-MR.java` | Mở rộng: in chi tiết số 1, số 2, phép toán, `Ket qua tinh toan:`; kiểm soát lỗi định dạng số, phép toán không hợp lệ và chia cho 0 |
| `VD5-1-Client-MR.java` | Mở rộng: kiểm soát lỗi nhập sai số nguyên, sai phép toán (`+-*/`), chia cho 0; in `Server connected !` và `Nhan ket qua:` |

### VD6: TCP Time Server/Client nội bộ (`VD06.pdf` – `VD05-6`, cổng `2021`)

| File | Nội dung |
|---|---|
| `VD6-1-Server.java` | Đề: `TimeServerEx2` lắng nghe cổng `2021`, gửi `new Date().toString()` ngay khi Client kết nối |
| `VD6-1-Client.java` | Đề: `TimeClientEx2` kết nối `127.0.0.1:2021` và in ngày giờ nhận được |
| `VD6-1-Server-MR.java` | Mở rộng: in thêm `Hien tai la: <Date>` ngay khi Server bắt đầu lắng nghe |
| `VD6-1-Client-MR.java` | Mở rộng: in thêm nhãn `Du lieu nhan duoc:` trước chuỗi thời gian nhận từ Server |

Ghi chú chạy `VD4`..`VD6` bằng tay: mở 2 terminal, chạy file `*-Server*.java` trước rồi chạy `*-Client*.java`.
