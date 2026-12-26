# Bài tập môn Lập trình mạng máy tính

Thư mục này chứa bài tập Java của từng buổi học. Mỗi buổi nằm trong một thư mục `BUOI...` riêng, có README mô tả chi tiết bài và cách chạy.

## Các buổi

| Buổi | Thư mục | Nội dung | Trạng thái kiểm thử |
|---|---|---|---|
| 2 | `BUOI_2/` | Luồng byte nhập: BT1–BT4, thực hành TH1–TH3 | 30 pass, 0 fail |
| 2.2 | `BUOI_2.2/` | Luồng xuất, luồng ký tự, luồng lọc, luồng đệm, Scanner/PrintWriter: VD01–VD05 | 22 pass, 0 fail |
| 3 | `BUOI_3/` | Lập trình đa tuyến: Thread, Runnable, đồng bộ, trao đổi dữ liệu giữa các thread | 43 pass, 0 fail |
| 4 | `BUOI4/` | Quản lý địa chỉ kết nối mạng: `InetAddress` (`VD01`), `URL` (`VD02`), `URLConnection` (`VD03`) | 36 pass, 0 fail |
| 5 | `BUOI5/` | Lập trình Socket TCP: `VD01`–`VD06` (Time/Daytime Protocol, thông tin Socket, Client/Server TCP) | 21 pass, 0 fail |
| 6 | `BUOI6/` | Đa tiến trình (`VD01`), tuần tự hóa `ArrayObject` (`VD02`), file `SinhVien` (`VD03`), FTP `GoiTinFile` (`VD04`) | 20 pass, 0 fail |
| 7 | `BUOI7/` | Lập trình Socket UDP: `VD07-1`..`VD07-6` (DatagramPacket, chat, port scanner, multithread, FTP UDP) | 17 pass, 0 fail |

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
├── BUOI6/            # Đa tiến trình và tuần tự hóa đối tượng
└── BUOI7/            # Lập trình Socket cho giao thức UDP
```

Mỗi buổi gồm đề (file PDF), mã nguồn Java, `menu.sh`, `kiem_thu.sh`, `README.md`, và file báo cáo `.docx` theo mẫu chấm.

## Ghi chú

- Các file báo cáo `.docx` có ảnh kết quả do người làm bài tự chụp.
- Thư mục `bin/` là kết quả biên dịch, có thể xóa bất cứ lúc nào. Menu và kiểm thử tự tạo lại.
