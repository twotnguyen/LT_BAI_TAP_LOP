# Bài 6: TCP Echo Client/Server đa tiến trình (Buổi 6)

Bài làm cho đề `VD06-1` (đề do người dùng cung cấp qua 3 ảnh; thư mục chưa có file PDF). Mỗi bài gồm phần đề và phần mở rộng.

## Yêu cầu

- JDK 8 trở lên (đã kiểm tra với `javac` 24).
- Terminal đặt trong thư mục này (`BUOI6/`).
- Khi demo nhiều máy: các máy cùng mạng LAN/Wi-Fi, firewall cho phép `java` nhận kết nối.

## Chạy nhanh bằng menu

```bash
cd LT_BAI_TAP_LOP/BUOI6 && bash menu.sh
```

Menu gồm 2 bước:
1. Chọn thư mục ví dụ (`VD6`), hoặc `K` để chạy kiểm thử tự động, `0` để thoát.
2. Chọn file trong `VD6/` để biên dịch vào `VD6/bin/` và chạy.

Các file trong menu:

```text
VD6-1-Client.java
VD6-1-Client-MR.java
VD6-1-Server.java
VD6-1-Server-MR.java
```

Với bài Client/Server, cần mở 2 terminal: chạy Server trước, rồi chạy Client.

## Kiểm thử tự động

```bash
cd LT_BAI_TAP_LOP/BUOI6 && bash kiem_thu.sh
```

Kết quả hiện tại: `18 pass, 0 fail`.

Script biên dịch `VD6/`, chạy Server bản đề với 2 Client đồng thời (cổng `2008`) và chạy Server bản mở rộng với 2 Client đồng thời (cổng `100`). Trong mỗi lượt, Client 1 được giữ mở khoảng 3 giây trong lúc Client 2 chạy để kiểm tra Server thực sự xử lý đồng thời. Script cũng kiểm tra kết quả in hoa, thông tin kết nối, thông báo lỗi/tiến trình và việc thoát bằng `exit`.

## Cấu trúc thư mục

```text
BUOI6/
├── README.md
├── menu.sh, kiem_thu.sh
└── VD6/
    ├── VD6-1-Server.java
    ├── VD6-1-Client.java
    ├── VD6-1-Server-MR.java
    ├── VD6-1-Client-MR.java
    └── bin/                  # tự sinh khi biên dịch
```

Chưa có file PDF đề trong thư mục; nguồn đề là 3 ảnh người dùng gửi.

## Danh sách bài

### VD6: TCP Echo Server/Client đa tiến trình (`VD06-1`)

| File | Nội dung |
|---|---|
| `VD6-1-Server.java` | Đề: Server cổng `2008`, in thông tin máy/cổng, nhận nhiều Client; mỗi Client một thread `EchoServer` (`extends Thread`), chuyển chuỗi thành chữ in hoa và gửi trả lại |
| `VD6-1-Client.java` | Đề: Client kết nối `localhost:2008`, nhập chuỗi từ bàn phím, nhận kết quả in hoa; nhập `exit` để thoát |
| `VD6-1-Server-MR.java` | Mở rộng: Server cổng `100`, in tên máy/IP/cổng, in thông tin Client kết nối, nhận và trả kết quả cho nhiều Client |
| `VD6-1-Client-MR.java` | Mở rộng: Client nhập IP và port Server, in thông tin Client/Server, gửi chuỗi và nhận kết quả |

Ghi chú thực hiện:

- Tên file có dấu `-` nên class không khai báo `public`; class chính đặt theo quy ước `VD6_1_*`.
- Class phụ `EchoServer` được lồng dạng `static class` trong class Server.
- Bản mở rộng dùng cổng `100` theo đề. Trên máy demo hiện tại, Server bind cổng `100` thành công khi chạy bằng user thường; trên hệ điều hành yêu cầu quyền đặc biệt cho cổng `< 1024`, chạy Server bằng `sudo`.
- Client mở rộng tạo `Socket`, bind cổng tạm trước khi in `Client <...>` để có `localport` giống kết quả mẫu, sau đó mới hỏi IP/port Server và kết nối.

## Hướng dẫn demo

### 1. Biên dịch

```bash
cd LT_BAI_TAP_LOP/BUOI6/VD6
javac -encoding UTF-8 -d bin *.java
```

### 2. Bản cơ bản — cổng 2008

Terminal 1:

```bash
java -cp bin VD6_1_Server
```

Terminal 2:

```bash
java -cp bin VD6_1_Client
```

Nhập `tien trinh 1` → nhận `Received: TIEN TRINH 1`. Nhập `exit` để thoát.

Mở thêm Terminal 3, chạy:

```bash
java -cp bin VD6_1_Client
```

Nhập `tien trinh 2` → nhận `Received: TIEN TRINH 2`. Có thể giữ Client 1 đang mở khi chạy Client 2 để thấy Server phục vụ nhiều Client bằng các thread riêng.

### 3. Bản mở rộng — cổng 100

Terminal 1:

```bash
java -cp bin VD6_1_Server_MR
```

Server in ra:

```text
Server: <tên máy> / <IP>
Server đang lắng nghe tại cổng 100
```

Terminal 2:

```bash
java -cp bin VD6_1_Client_MR
```

Nhập lần lượt:

```text
Nhập IP Server: 127.0.0.1
Nhập port Server: 100
Gửi chuỗi: tien trinh 1
```

Client nhận:

```text
Nhận kết quả: TIEN TRINH 1
```

Nhập `exit` ở dòng `Gửi chuỗi:` để thoát Client. Dừng Server bằng `Ctrl+C`.

### 4. Demo nhiều máy (3 máy cùng Wi-Fi/LAN)

Mô hình: máy A chạy Server, máy B và C chạy Client, cả 3 máy cùng một mạng Wi-Fi hoặc hotspot điện thoại.

Yêu cầu:

- Cả 3 máy có JDK 8 trở lên.
- Máy B và C chỉ cần file `VD6-1-Client-MR.java`; không cần chép mã Server.
- Máy A và các máy Client phải cùng một mạng, firewall máy A cho phép `java`.

#### Bước 1 — Máy A: biên dịch và chạy Server

```bash
cd ~/Documents/CODE/LTM/LT_BAI_TAP_LOP/BUOI6/VD6
mkdir -p bin
javac -encoding UTF-8 -d bin *.java
java -cp bin VD6_1_Server_MR
```

Ghi lại dòng Server in ra:

```text
Server: <tên máy> / <IP>
Server đang lắng nghe tại cổng 100
```

Kiểm tra lại IP Wi-Fi thật của máy A:

- macOS:

  ```bash
  ipconfig getifaddr en0
  # Nếu trống, thử en1; hoặc xem System Settings → Wi-Fi → Details
  ```

- Windows:

  ```powershell
  ipconfig
  ```

Dùng IPv4 của card Wi-Fi. `InetAddress.getLocalHost()` có thể trả về IP card ảo/VPN/Tailscale; khi đó vẫn dùng IP Wi-Fi thật ở bước trên vì `ServerSocket(100)` lắng nghe trên mọi card mạng.

Nếu bind cổng `100` bị từ chối trên hệ điều hành yêu cầu root cho cổng `< 1024`, chạy Server bằng `sudo`:

```bash
sudo java -cp bin VD6_1_Server_MR
```

#### Bước 2 — Máy B và C: tạo thư mục và chép file Client

Trên mỗi máy B, C tạo thư mục làm việc:

- macOS/Linux:

  ```bash
  mkdir -p ~/VD6
  ```

- Windows cmd:

  ```bat
  cd %USERPROFILE%
  mkdir VD6
  ```

Chép **chỉ file** `BUOI6/VD6/VD6-1-Client-MR.java` từ máy A sang thư mục `VD6` trên B và C bằng USB, AirDrop, Zalo hoặc `scp`. Ví dụ từ máy A dùng `scp`:

```bash
# Chạy trên máy A; <user> và <ip-may-B> là tài khoản/IP của máy B
scp BUOI6/VD6/VD6-1-Client-MR.java <user>@<ip-may-B>:VD6/
```

Làm tương tự cho máy C.

#### Bước 3 — Máy B và C: biên dịch và chạy Client

macOS/Linux:

```bash
cd ~/VD6
mkdir -p bin
javac -encoding UTF-8 -d bin VD6-1-Client-MR.java
java -cp bin VD6_1_Client_MR
```

Windows cmd:

```bat
cd /d %USERPROFILE%\VD6
if not exist bin mkdir bin
javac -encoding UTF-8 -d bin VD6-1-Client-MR.java
chcp 65001
java -cp bin VD6_1_Client_MR
```

Lưu ý: phải tạo thư mục `bin` trước khi `javac -d bin` (đặc biệt với JDK 8). Trên JDK 8–18 dùng `java -Dfile.encoding=UTF-8 -cp bin VD6_1_Client_MR`; trên JDK 19 trở lên có thể dùng `java -Dstdout.encoding=UTF-8 -cp bin VD6_1_Client_MR`.

#### Bước 4 — Máy B và C: kết nối và gửi chuỗi

Trên cả hai máy B, C nhập:

```text
Nhập IP Server: <IP-Wi-Fi-của-máy-A>
Nhập port Server: 100
Gửi chuỗi: tien trinh B
```

Máy B nhận:

```text
Nhận kết quả: TIEN TRINH B
```

Giữ Client trên máy B đang mở, chạy Client trên máy C và nhập `tien trinh C`. Lúc này Server in hai dòng `Nhận yêu cầu từ: client (...)` với hai port khác nhau, chứng minh Server phục vụ nhiều Client đồng thời. Nhập `exit` ở từng Client để thoát; dừng Server bằng `Ctrl+C`.

#### Bước 5 — Kiểm tra kết nối trước khi chạy Java

Từ máy B hoặc C, kiểm tra cổng `100` của máy A:

- macOS/Linux:

  ```bash
  nc -vz <IP-máy-A> 100
  ```

- Windows PowerShell:

  ```powershell
  Test-NetConnection <IP-máy-A> -Port 100
  ```

Nếu báo `Connection refused`: Server chưa chạy hoặc chưa bind được cổng `100`. Nếu timeout: kiểm tra firewall hoặc Wi-Fi đang bật AP/client isolation.

#### Xử lý sự cố khi demo nhiều máy

- **Firewall máy A:** cho phép `java` nhận kết nối. macOS bấm Allow khi có hộp thoại firewall; Windows chọn Allow trên mạng **Private**.
- **Wi-Fi trường/công cộng:** thường bật AP/client isolation, các máy không nói chuyện được với nhau. Chuyển sang hotspot điện thoại.
- **Cổng 100 bị từ chối:** trên một số hệ điều hành, cổng dưới `1024` cần quyền root; chạy Server bằng `sudo java -cp bin VD6_1_Server_MR`. Trên macOS đã chạy thử thành công bằng user thường.
- **Windows bị lỗi dấu tiếng Việt:** chạy `chcp 65001` trước khi chạy Client. Với JDK 8–18 dùng:

  ```powershell
  java -Dfile.encoding=UTF-8 -cp bin VD6_1_Client_MR
  ```

  Với JDK 19 trở lên dùng:

  ```powershell
  java -Dstdout.encoding=UTF-8 -cp bin VD6_1_Client_MR
  ```
