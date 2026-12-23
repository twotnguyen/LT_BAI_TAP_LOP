# Bài 6: Kỹ thuật đa tiến trình và tuần tự hóa đối tượng (Buổi 6)

Bài làm Java cho 2 tài liệu `VD01.pdf` (`VD06-1`: TCP Echo Client/Server đa tiến trình) và `VD02.pdf` (`VD06-2`: truyền đối tượng `ArrayObject` qua Socket). Mỗi ví dụ có phần cơ bản (đề) và phần mở rộng (`-MR`).

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI6/`).
- Khi demo nhiều máy: các máy cùng mạng LAN/Wi-Fi, firewall cho phép `java` nhận kết nối.

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI6 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD1` hoặc `VD2`), hoặc `K` để chạy kiểm thử tự động, `0` để thoát.
2. Chọn file trong thư mục đó để biên dịch vào `VD*/bin/` và chạy.

Với bài Client/Server, cần mở 2 terminal: chạy file `*-Server*.java` trước, rồi chạy file `*-Client*.java`.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI6 && bash kiem_thu.sh
```

Script biên dịch mọi thư mục `VD*/`, sau đó kiểm thử:
- `VD1` (`VD06-1`): bản đề (cổng `2008`, 2 Client đồng thời) và bản mở rộng (cổng `100`, 2 Client đồng thời).
- `VD2` (`VD06-2`): bản đề (mảng 7 phần tử cố định, cổng `1234`) và bản mở rộng (nhập `n`, sinh 2 mảng ngẫu nhiên, kiểm tra tích từng phần tử khớp nhau giữa Client và Server).

Kết quả hiện tại: **13 pass, 0 fail**.

## Cấu trúc thư mục

```text
BUOI6/
├── README.md                          # File này
├── menu.sh, kiem_thu.sh               # Menu và kiểm thử
├── VD01.pdf, VD02.pdf                 # Đề (không sửa)
├── VD1/                               # Nhóm ví dụ VD01 (VD06-1: TCP Echo đa tiến trình)
│   ├── VD1-1-Server.java
│   ├── VD1-1-Client.java
│   ├── VD1-1-Server-MR.java
│   └── VD1-1-Client-MR.java
├── VD2/                               # Nhóm ví dụ VD02 (VD06-2: Tuần tự hóa đối tượng)
│   ├── ArrayObject.java               # Lớp Serializable dùng chung cho Server/Client
│   ├── VD2-1-Server.java
│   ├── VD2-1-Client.java
│   ├── VD2-1-Server-MR.java
│   └── VD2-1-Client-MR.java
├── CHẤM BÀI BUỔI 6.docx               # Mẫu chấm
└── NguyenNgocTinh-2380614851.docx     # Báo cáo
```

## Danh sách bài

### VD1: TCP Echo Client/Server đa tiến trình (`VD01.pdf` – `VD06-1`)

| File | Nội dung |
|---|---|
| `VD1-1-Server.java` | Đề: Server cổng `2008`, mỗi Client một thread `EchoServe` (`extends Thread`), chuyển chuỗi thành chữ in hoa và gửi trả lại |
| `VD1-1-Client.java` | Đề: Client kết nối `localhost:2008`, nhập chuỗi từ bàn phím, nhận kết quả in hoa; nhập `exit` để thoát |
| `VD1-1-Server-MR.java` | Mở rộng: Server cổng `100`, in tên máy/IP/cổng, in thông tin Client kết nối, nhận và trả kết quả cho nhiều Client |
| `VD1-1-Client-MR.java` | Mở rộng: Client nhập IP và port Server, in thông tin Client/Server, gửi chuỗi và nhận kết quả |

### VD2: Tuần tự hóa đối tượng `ArrayObject` (`VD02.pdf` – `VD06-2`, cổng `1234`)

| File | Nội dung |
|---|---|
| `ArrayObject.java` | Lớp `Serializable` (`serialVersionUID = 1L`) đóng gói mảng `int[]`, dùng chung cho cả Server và Client |
| `VD2-1-Server.java` | Đề: Server đa tiến trình (`Connect extends Thread`) cổng `1234`, nhận 2 `ArrayObject`, nhân từng phần tử và gửi trả |
| `VD2-1-Client.java` | Đề: Client gửi 2 mảng `{3,3,3,3,3,3,3}` và `{5,5,5,5,5,5,5}`, in mảng kết quả `15 15 15 15 15 15 15` |
| `VD2-1-Server-MR.java` | Mở rộng: hỗ trợ mảng kích thước bất kỳ, in `Nhận mảng 1:`, `Nhận mảng 2:`, `Kết quả tính toán:` và `Đã gửi cho Client` |
| `VD2-1-Client-MR.java` | Mở rộng: nhập số lượng phần tử `n`, sinh 2 mảng ngẫu nhiên (`1..100`), gửi lên Server và in `Kết quả nhận được:` |

Ghi chú:
- Đã đổi tên thư mục cũ `VD6/` → `VD1/` và các file `VD6-1-*.java` → `VD1-1-*.java` cho khớp với quy ước đặt tên theo PDF của `BUOI_3`, `BUOI4`, `BUOI5`.
- `VD1-1-Server.java`, `VD1-1-Client.java`, `ArrayObject.java`, `VD2-1-Server.java`, `VD2-1-Client.java` giữ nguyên văn code mẫu từ PDF (chỉ đổi tên class, bỏ `public` khi tên file có dấu `-`, thêm `import`, và lồng class phụ `EchoServe`/`Connect` dạng `static class`).
- Ở `VD1-1-Server-MR.java`, cổng mặc định là `100` theo đề; nếu hệ điều hành chặn cổng `< 1024`, chạy Server bằng `sudo` hoặc truyền cổng khác qua `args[0]`.
- Ở `VD2/`, `ArrayObject.java` tách thành file dùng chung để `ObjectInputStream`/`ObjectOutputStream` serialize/deserialize đúng cùng một class giữa Server và Client.
