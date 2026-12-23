# Bài 2: Quản lý các luồng nhập xuất (Buổi 2)

Bài làm Java cho phần **Luồng byte nhập** (BT1–BT4) và **Bài tập thực hành** (TH1–TH3).

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI_2/`).

## Cấu trúc thư mục

| File | Nội dung |
|---|---|
| `BT1.java` | Đọc file bằng `FileInputStream`, in mã byte và ký tự |
| `BT2.java` | Đọc chuỗi qua `ByteArrayInputStream`. Mở rộng: nhập chuỗi từ bàn phím |
| `BT3.java` | Đọc mảng byte viết sẵn. Mở rộng: in họ tên – MSSV |
| `BT4.java` | Đọc file theo khối bằng `read(byte[])`. Mở rộng: nhập kích thước khối |
| `TH1.java` | Nhập chuỗi, in từng byte theo định dạng `mã-----> ký tự` |
| `TH2.java` | Đếm chữ hoa, chữ thường, khoảng trắng, ký tự khác |
| `TH3.java` | Đọc chuỗi theo khối có kích thước do người dùng nhập |
| `kiem_thu.sh` | Script kiểm thử tự động cho tất cả các bài |
| `menu.sh` | Menu chọn bài để chạy (xem mục 0 bên dưới) |
| `data.txt` | File dữ liệu cho BT1 và BT4 |

## 0. Chạy bằng menu (cách nhanh nhất)

```bash
cd LT_BAI_TAP_LOP/BUOI_2 && bash menu.sh
```

Menu hiện danh sách bài. Gõ số rồi Enter để chạy bài đó, chạy xong nhấn Enter để quay lại menu. Gõ `8` để chạy kiểm thử tự động, `0` để thoát. Menu tự biên dịch khi mở, nên không cần chạy lệnh `javac` riêng.

## 1. Biên dịch

Chạy một lần để biên dịch tất cả file vào thư mục `bin/`:

```bash
javac -encoding UTF-8 -d bin *.java
```

Nếu gặp lỗi `javac: command not found`, cài JDK trước. Sau khi sửa mã nguồn, phải chạy lại lệnh này.

## 2. File dữ liệu (cho BT1 và BT4)

BT1 và BT4 đọc file `data.txt` trong thư mục này. Nếu không truyền đường dẫn, chương trình dùng mặc định:

`data.txt` (trong thư mục `BUOI_2/`)

Muốn đọc file khác, truyền đường dẫn làm tham số, ví dụ `java -cp bin BT1 duong/dan/khac.txt`.

## 3. Chạy từng bài

Chạy từ thư mục `BUOI_2/`, sau bước 1.

### BT1: đọc file bằng FileInputStream

```bash
java -cp bin BT1
```

Không cần nhập gì. In mã byte và ký tự của từng byte trong `data.txt`, ví dụ `  84 = T`, ` 104 = h`.

### BT2: đọc chuỗi bằng ByteArrayInputStream

```bash
java -cp bin BT2
```

- **Nhấn Enter** ngay để dùng chuỗi mặc định `HUTECH UNIVERSITY!` (kết quả chính của đề). Output bắt đầu bằng `  72----->H` và kết thúc bằng `  33----->!`, tổng 18 dòng.
- **Gõ chuỗi khác** rồi Enter, ví dụ `Nguyễn Ngọc Tình` (phần mở rộng). Mỗi byte UTF-8 in một dòng, chữ có dấu chiếm nhiều dòng.

### BT3: đọc mảng byte

```bash
java -cp bin BT3
```

Không cần nhập gì. Phần đầu in mảng của đề, ghép lại là `This is text.`. Sau dòng `--- Mo rong ---` là họ tên – MSSV: `Nguyen Ngoc Tinh - 2380614851`.

### BT4: đọc file theo khối

```bash
java -cp bin BT4
```

Chương trình hỏi kích thước khối:
- Nhấn **Enter** để dùng khối 5 (mặc định).
- Nhập số nguyên dương, ví dụ `3`, để đọc mỗi lần 3 byte. Nhập 0, số âm hoặc chữ sẽ được hỏi lại.

Mỗi khối in số byte đọc được, rồi từng byte kèm giá trị `& 0xFF`.

### TH1: in từng byte

```bash
java -cp bin TH1
```

Nhập chuỗi, ví dụ `Nguyễn Ngọc Tình`. Mỗi byte UTF-8 in một dòng theo dạng `  78-----> N`, ` 103-----> g`, ...

### TH2: đếm loại ký tự

```bash
java -cp bin TH2
```

Nhập `Nguyễn Ngọc Tình 123`, kết quả:

```
So chu hoa:         3
So chu thuong:      8
So khoang trang:    3
So ky tu khac:      11
```

Các chữ có dấu được đếm theo từng byte UTF-8 nên thuộc nhóm "ký tự khác".

### TH3: đọc theo khối do người dùng nhập

```bash
java -cp bin TH3
```

Nhập chuỗi, rồi nhập kích thước khối. Ví dụ `HUTECH UNIVERSITY!` với khối `3`:

```
Khoi  1 (3 byte): HUT
Khoi  2 (3 byte): ECH
...
Khoi  6 (3 byte): TY!
```

Kích thước khối phải là số nguyên dương. Nhập sai sẽ được hỏi lại.

## 4. Kiểm thử tự động

Chạy toàn bộ bộ test bằng một lệnh, từ bất kỳ thư mục nào:

```bash
cd LT_BAI_TAP_LOP/BUOI_2 && bash kiem_thu.sh
```

Script biên dịch lại vào `bin/`, chạy từng bài với đầu vào mẫu, so sánh với kết quả mong đợi và in `PASS`/`FAIL`. Dòng cuối là tổng kết, ví dụ `TONG KET: 30 pass, 0 fail`. Toàn bộ bộ test chạy trong khoảng 1–2 giây.

Chỉ xem một bài hoặc chỉ xem lỗi:

```bash
cd LT_BAI_TAP_LOP/BUOI_2 && bash kiem_thu.sh | grep BT2      # chỉ test của BT2
cd LT_BAI_TAP_LOP/BUOI_2 && bash kiem_thu.sh | grep -E 'FAIL|TONG'   # chỉ dòng lỗi và tổng kết
```

Tên test bắt đầu bằng mã bài (`BT1`, `BT2`, ..., `TH3`), nên lệnh `grep` theo mã bài là đủ. Script trả về mã thoát `0` khi mọi test pass, khác `0` khi có test fail.

## Ghi chú

- Chữ có dấu tiếng Việt được xử lý theo byte UTF-8, không theo ký tự. Vì vậy BT2, TH1, TH3 hiện chữ có dấu thành nhiều phần. Đây là hành vi mà bài luồng byte muốn minh họa.
- Phần mở rộng của BT3 viết không dấu, vì in từng byte sẽ lỗi với chữ có dấu.
- BT2, TH1, TH2, TH3 in dòng `Canh bao: ...` khi đầu vào có ký tự thay thế U+FFFD (thường do bộ gõ chèn). Chương trình vẫn chạy, nhưng nên copy/dán lại chuỗi.
- Nếu chữ có dấu hiện sai khi gõ trực tiếp trong Terminal, nguyên nhân có thể là cách Terminal hoặc bộ gõ gửi ký tự, không phải code. Xem kiểm tra trong câu trả lời trước.
- Thư mục `bin/` là kết quả biên dịch, có thể xóa và biên dịch lại bất cứ lúc nào.
