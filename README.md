# Bài tập môn Lập trình mạng máy tính

Thư mục này chứa bài tập Java của từng buổi học. Mỗi buổi nằm trong một thư mục `BUOI...` riêng, có README mô tả chi tiết bài và cách chạy.

## Các buổi

| Buổi | Thư mục | Nội dung | Trạng thái kiểm thử |
|---|---|---|---|
| 2 | `BUOI_2/` | Luồng byte nhập: BT1–BT4, thực hành TH1–TH3 | Xem `BUOI_2/README.md` |
| 2.2 | `BUOI_2.2/` | Luồng xuất, luồng ký tự, luồng lọc, luồng đệm, Scanner/PrintWriter: VD01–VD05 | Xem `BUOI_2.2/README.md` |
| 3 | `BUOI_3/` | Lập trình đa tuyến: Thread, Runnable, đồng bộ, trao đổi dữ liệu giữa các thread | 43 pass, 0 fail |
| 4 | `BUOI4/` | Quản lý địa chỉ kết nối mạng: `InetAddress` (`VD01`), `URL` (`VD02`), `URLConnection` (`VD03`) | 36 pass, 0 fail |
| 5 | `BUOI5/` | Lập trình Socket TCP: `VD01`–`VD06` (Time/Daytime Protocol, thông tin Socket, Client/Server TCP) | Xem `BUOI5/README.md` |
| 6 | `BUOI6/` | Lập trình đa tiến trình: TCP Echo Client/Server (`VD06-1`, đề cổng 2008; mở rộng cổng 100) | 18 pass, 0 fail |

Các buổi tiếp theo sẽ thêm vào cùng cấu trúc (ví dụ `BUOI7/`).

## Cách chạy chung

Mỗi buổi có hai script ở thư mục gốc của buổi. Từ thư mục gốc repo đã clone:

```bash
cd BUOI6                # ví dụ buổi 6
bash menu.sh            # Chọn bài để chạy
bash kiem_thu.sh        # Chạy kiểm thử tự động cho cả buổi
```

Nếu đang đứng sẵn trong thư mục buổi, chỉ cần chạy `bash menu.sh` hoặc `bash kiem_thu.sh`.

Yêu cầu: JDK 8 trở lên. Đã kiểm tra với `javac` 24 trên macOS.

## Cấu trúc thư mục

```
LT_BAI_TAP_LOP/
├── README.md          # File này
├── AGENTS.md          # Hướng dẫn cho agent khi làm việc trong thư mục này
├── .agents/skills/    # Skill giai-bai-tap và viet-bao-cao
├── BUOI_2/            # Mỗi buổi có README.md riêng
├── BUOI_2.2/
├── BUOI_3/
├── BUOI4/            # Quản lý địa chỉ kết nối mạng
├── BUOI5/            # Lập trình Socket TCP
└── BUOI6/            # TCP Echo Client/Server đa tiến trình
```

Mỗi buổi gồm đề (file PDF), mã nguồn Java, `menu.sh`, `kiem_thu.sh`, `README.md`, và file báo cáo `.docx` theo mẫu chấm. Riêng `BUOI6/` chưa có file PDF; đề `VD06-1` được cung cấp qua 3 ảnh và ghi chú trong `BUOI6/README.md`.

## Ghi chú

- Các file báo cáo `.docx` có ảnh kết quả do người làm bài tự chụp.
- Thư mục `bin/` là kết quả biên dịch, có thể xóa bất cứ lúc nào. Menu và kiểm thử tự tạo lại.
