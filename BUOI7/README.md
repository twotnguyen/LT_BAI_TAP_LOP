# Bài 7: Lập trình Socket cho giao thức UDP (Buổi 7)

Bài làm Java cho 2 tài liệu `VD07-1+2.pdf` và `VD07-3-6.pdf` (`VD07-1`..`VD07-6`): `DatagramPacket`, `DatagramSocket`, chat 2 chiều UDP (console & Swing), quét cổng UDP, UDP Server đa tuyến và mô phỏng FTP qua UDP.

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI7/`).
- Cần kết nối mạng khi phân giải tên miền thật ở `VD1` (`www.hutech.edu.vn`, `vnexpress.net`).
- `VD3-1-Server-MR.java` và `VD3-1-Client-MR.java` dùng giao diện Swing nên cần chạy trên máy có màn hình desktop.

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI7 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD1`–`VD6`), hoặc `K` để chạy kiểm thử tự động, `0` để thoát.
2. Chọn file trong thư mục đó để biên dịch vào `VD*/bin/` và chạy.

Với bài Client/Server (`VD2`, `VD3`, `VD5`, `VD6`), mở 2 terminal: chạy file `*-Server*.java` trước, rồi chạy file `*-Client*.java`.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI7 && bash kiem_thu.sh
```

Kết quả hiện tại: **17 pass, 0 fail**.

*(Lưu ý: `VD3-1-Server-MR.java` và `VD3-1-Client-MR.java` là giao diện Swing nên `kiem_thu.sh` chỉ kiểm tra biên dịch; `VD4-1.java` quét toàn bộ 65536 cổng nên chỉ kiểm tra biên dịch và chạy tự động bản `VD4-1-MR.java` trên khoảng cổng ngắn.)*

## Cấu trúc thư mục

```text
BUOI7/
├── README.md                          # File này
├── menu.sh, kiem_thu.sh               # Menu và kiểm thử
├── VD07-1+2.pdf, VD07-3-6.pdf         # Đề (không sửa)
├── VD1/                               # VD07-1: DatagramPacket
├── VD2/                               # VD07-2: UDP Client/Server chữ in hoa
├── VD3/                               # VD07-3: Chat 2 chiều UDP (console & Swing)
├── VD4/                               # VD07-4: Quét cổng UDP cục bộ
├── VD5/                               # VD07-5: UDP Server đa tuyến
└── VD6/                               # VD07-6: Mô phỏng FTP qua UDP
```

## Danh sách bài

### VD1: Cấu trúc gói tin `DatagramPacket` (`VD07-1`)

| File | Nội dung |
|---|---|
| `VD1-1.java` | Đề: tạo `DatagramPacket` gửi `"Hello Hutech"` tới `www.hutech.edu.vn:7` và đọc lại thông tin |
| `VD1-1-MR.java` | Mở rộng: nhập URL và cổng UDP đích, hiển thị `Address`, `Web Port`, `UDP Port`, `Length`, `Data` (họ tên sinh viên) |

### VD2: UDP Client/Server chuyển chữ in hoa (`VD07-2`)

| File | Nội dung |
|---|---|
| `VD2-1-Server.java` | Đề: Server UDP cổng `9876`, nhận chuỗi, chuyển in hoa và gửi trả |
| `VD2-1-Client.java` | Đề: Client UDP gửi chuỗi tới `localhost:9876` và in `FROM SERVER:` |
| `VD2-1-Server-MR.java` | Mở rộng: đổi sang cổng `8000`, in `-Đang lắng nghe từ cổng 8000`, `-Client đã kết nối`, `-Đã nhận được chuỗi:`, `-Kết quả xử lý:` |
| `VD2-1-Client-MR.java` | Mở rộng: đổi sang cổng `8000`, in `-Đã kết nối server!`, `-Nhập chuỗi ký tự:`, `-Kết quả nhận được:` |

Ghi chú: `VD2-1-Server.java` và `VD2-1-Client.java` giữ nguyên văn code mẫu PDF (dùng `new String(receivePacket.getData())` không truyền offset/length nên còn ký tự NUL ở cuối bộ đệm 1024 byte). Bản `-MR` đã truyền `(getData(), getOffset(), getLength())` để chuỗi sạch.

### VD3: Chat 2 chiều qua UDP (`VD07-3`, cổng `8888`)

| File | Nội dung |
|---|---|
| `VD3-1-Server.java` | Đề: Server chat 2 chiều trên console cổng `8888`, gõ `bye` để kết thúc |
| `VD3-1-Client.java` | Đề: Client chat 2 chiều trên console tới `localhost:8888`, gõ `bye` để kết thúc |
| `VD3-1-Server-MR.java` | Mở rộng: giao diện form Swing cho Server chat 2 chiều cổng `8888` |
| `VD3-1-Client-MR.java` | Mở rộng: giao diện form Swing cho Client chat 2 chiều tới `localhost:8888` |

### VD4: Quét cổng UDP cục bộ (`VD07-4`)

| File | Nội dung |
|---|---|
| `VD4-1.java` | Đề: quét toàn bộ cổng UDP `0..65535`, báo cổng đang được sử dụng |
| `VD4-1-MR.java` | Mở rộng: nhập cổng bắt đầu và cổng kết thúc, in cổng không bind được và thống kê `Tong cong khong bind duoc:` |

### VD5: UDP Server/Client đa tuyến (`VD07-5`, cổng `9877`)

| File | Nội dung |
|---|---|
| `VD5-1-Server.java` | Đề: Server UDP đa tuyến (`XuLyGoiTin extends Thread`) cổng `9877`, chuyển chữ in hoa |
| `VD5-1-Client.java` | Đề: Client UDP gửi chuỗi tới `localhost:9877`, gõ `exit` để thoát |
| `VD5-1-Server-MR.java` | Mở rộng: in IP LAN của Server (và hỗ trợ truyền cổng qua `args[0]`) để demo trên 3 máy cùng mạng LAN |
| `VD5-1-Client-MR.java` | Mở rộng: nhập IP và port Server (Enter mặc định `localhost:9877`) để demo trên 3 máy cùng mạng LAN |

### VD6: Mô phỏng FTP qua UDP (`VD07-6`, cổng `9878`)

| File | Nội dung |
|---|---|
| `mau_ftp.txt` | Tập tin văn bản mẫu (< 64KB) để demo/kiểm thử |
| `VD6-1-Server.java` | Đề: Server UDP cổng `9878`, nhận tên file, gửi nội dung kèm tiền tố `OK:` (hoặc `LOI:`) |
| `VD6-1-Client.java` | Đề: Client gửi tên file xin từ Server và lưu thành `nhan_<tenTapTin>` |
| `VD6-1-Server-MR.java` | Mở rộng (upload): nhận file từ Client gửi lên (`tenFile\n<noiDungByte>`) và lưu vào thư mục `nhan_upload/` (tương đương `C:\LTM` trên Windows) |
| `VD6-1-Client-MR.java` | Mở rộng (upload): nhập đường dẫn file (Enter mặc định `VD6/mau_ftp.txt`) và gửi lên Server cổng `9878` |

Ghi chú: `VD6-1-Client.java` giữ nguyên văn code mẫu PDF (`"nhan_" + tenTapTin`), nên khi chạy tay hãy đứng trong `BUOI7/VD6/` và nhập `mau_ftp.txt`.
