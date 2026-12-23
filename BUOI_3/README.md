# Bài 3: Lập trình đa tuyến (Buổi 3)

Bài làm Java cho 4 tài liệu của buổi: `VD01.pdf` (Thread), `VD02.pdf` (Runnable), `VD03.pdf` (Đồng bộ), `VD04.pdf` (Trao đổi dữ liệu giữa các thread). Mỗi ví dụ có đề chính và phần mở rộng (MR).

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI_3/`).

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI_3 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD1`, `VD2`, `VD3`, `VD4`), hoặc `K` để chạy kiểm thử, `0` để thoát.
2. Chọn file trong thư mục đó. Menu biên dịch lại thư mục đã chọn vào `VD*/bin/`, chạy bài, rồi chờ Enter để quay lại.

Bài có nhập đầu vào (`VD1-1.2`, `VD1-1-MR.2`) sẽ hỏi số pha trước khi chạy.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI_3 && bash kiem_thu.sh
```

Script biên dịch mọi thư mục `VD*/`, rồi kiểm thử từng bài (số dòng, thứ tự, thời gian, giá trị dừng). Kết quả cuối có dạng `TONG KET: N pass, M fail`. Thời gian chạy khoảng 3 phút vì có vài bài dùng `sleep` thật theo đề (ví dụ `VD1-1.2` ~50 giây, `VD3-3-MR` ~36 giây).

Kết quả hiện tại: **43 pass, 0 fail**.

## Cấu trúc thư mục

```
BUOI_3/
├── README.md                    # File này
├── menu.sh, kiem_thu.sh         # Menu và kiểm thử
├── VD01.pdf ... VD04.pdf        # Đề (không sửa)
├── VD1/  VD2/  VD3/  VD4/       # Mỗi thư mục là một nhóm ví dụ trong PDF
├── CHẤM BÀI BUỔI 3-MAU.docx     # Mẫu chấm
└── Nguyen_Ngoc_Tinh-2380614851.docx   # Báo cáo (code và mô tả; ảnh kết quả chụp tay)
```

## Danh sách bài

Quy ước tên: `VDn-k.java` là đề chính (code mẫu trong PDF), `VDn-k-MR.java` là phần mở rộng. `.2` là biến thể cùng đề nhưng chạy theo pha.

### VD1: Thread (VD01.pdf)

| File | Nội dung |
|---|---|
| `VD1-1.java` | Đề: 2 thread kế thừa `Thread`, mỗi thread in 0..499 kèm tên. Code mẫu nguyên văn |
| `VD1-1.2.java` | Biến thể theo pha: mỗi pha mỗi thread in 1 dòng, ngủ 0.1s, rồi chờ nhau qua `CyclicBarrier`. Hỏi số pha (Enter = 500) |
| `VD1-1-MR.java` | Mở rộng: thêm thread thứ 3, bắt đầu sau 2 giây (thêm 3 dòng so với đề) |
| `VD1-1-MR.2.java` | Biến thể mở rộng theo pha: mỗi pha cách nhau 1s, thread 3 bắt đầu sau 2 pha của thread 1 và 2. Hỏi số pha (Enter = 500, chạy đủ mất khoảng 8 phút) |
| `VD1-2.java` | Đề: đồng hồ hiển thị ngày mỗi giây, tự dừng sau 10 lần |
| `VD1-2-MR.java` | Mở rộng: sau lần hiển thị thứ 5 in dòng "đang nghỉ 3s" rồi nghỉ 3 giây, sau đó đủ 10 lần hiển thị |
| `VD1-3.java` | Đề: `main` ngủ 2 giây rồi gọi `interrupt()` để dừng thread đang `sleep()` |
| `VD1-3-MR.java` | Mở rộng: `main` chờ đến khi thread đếm đủ 10 rồi mới `interrupt()` |

Ghi chú:
- **VD1-2 gốc đã chỉnh so với PDF.** PDF ghi `count++ == 10` nên thực tế in 11 lần, trong khi đề yêu cầu 10 lần. Bản hiện tại dùng `count++ == 9` để in đúng 10 lần.
- **VD1-2-MR** có `++count == 10`. Đây là cách đếm khác với bản đề, nên khi đặt cạnh nhau cần chú ý.
- **VD1-3:** số đếm lúc dừng (`dem cuoi`) phụ thuộc thời điểm, thường là 4 nhưng có thể 3 đến 5 tùy máy. PDF cũng ghi như vậy.
- **VD1-1 và VD1-1.2 in xen kẽ không cố định.** Thứ tự dòng khác nhau giữa các lần chạy, đúng như PDF mô tả. Bài kiểm thử chỉ kiểm tra số dòng và số dòng của từng thread.

### VD2: Runnable (VD02.pdf)

| File | Nội dung |
|---|---|
| `VD2-1.java` | Đề: 2 đối tượng `Runnable`, mỗi đối tượng in 0..49 kèm tên thread |
| `VD2-1-MR.java` | Mở rộng: 3 thread chạy đồng thời. Thread thứ 2 bắt đầu sau thread thứ 3 đúng 3 giây |

Ghi chú: PDF chỉ có một bài (VD02-1). Mình hiểu "thread thứ 2 chạy sau thread thứ 3 ba giây" là thread 1 và thread 3 bắt đầu trước, thread 2 bắt đầu sau 3 giây. Nếu cách hiểu khác, cần sửa `VD2-1-MR.java`.

### VD3: Đồng bộ (VD03.pdf)

| File | Nội dung |
|---|---|
| `VD3-1.java` | Đề: 3 thread trừ biến `static x` không đồng bộ, x có thể xuống âm (thấy `x = -1` trong một số lần chạy) |
| `VD3-1-MR.java` | Mở rộng: `Trans()` đặt `synchronized`, mỗi dòng in tên thread để biết x là của thread nào. Không còn số âm |
| `VD3-2.java` | Đề: 2 thread gọi `printTable()` không đồng bộ, bảng 5 và 100 in xen kẽ |
| `VD3-2-MR.java` | Mở rộng: in lần lượt bảng 5 rồi bảng 100 (`join()`), có dấu `x`, dấu `=`, số canh phải |
| `VD3-3.java` | Đề: `printTable()` có `synchronized`, mỗi thread in trọn khối 5 dòng |
| `VD3-3-MR.java` | Mở rộng: cửu chương 2 đến 10, mỗi bảng 10 dòng, in theo thứ tự (`join()` từng thread), canh lề |

Ghi chú: ở `VD3-2-MR` và `VD3-3-MR`, các thread chạy tuần tự để thứ tự bảng cố định. `synchronized` chỉ đảm bảo các khối không xen kẽ, không đảm bảo thứ tự giữa các khối.

### VD4: Trao đổi dữ liệu giữa các thread (VD04.pdf)

| File | Nội dung |
|---|---|
| `VD4-1.java` | Đề: một thread ghi các số 50..60 vào `PipedOutputStream`, thread kia đọc từ `PipedInputStream` |
| `VD4-1-MR.java` | Mở rộng: thread đọc in thêm "(chan)" hoặc "(le)" cho từng số |
| `VD4-2.java` | Đề: Producer-Consumer dùng `wait()`/`notify()`. Mỗi giá trị produce được consume ngay sau đó |

Ghi chú: PDF không có phần mở rộng cho VD04-2 nên không có file MR. Thứ tự đọc/ghi của `VD4-1` có thể khác nhau giữa các lần chạy, như PDF ghi chú.

## Quy ước khi thêm bài

- Thêm bài mới vào thư mục `VDn/` đúng nhóm trong PDF, đặt tên theo quy ước ở trên.
- Thêm kiểm thử tương ứng vào `kiem_thu.sh`. Menu tự phát hiện thư mục và file mới.
- Cập nhật mục này khi thêm, sửa hoặc xóa bài.
