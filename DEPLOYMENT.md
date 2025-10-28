# Hướng Dẫn Cài Đặt Cho Người Dùng

## Yêu Cầu Hệ Thống

-   **Docker Desktop** đã được cài đặt
    -   Windows: [Tải Docker Desktop for Windows](https://www.docker.com/products/docker-desktop)
    -   Mac: [Tải Docker Desktop for Mac](https://www.docker.com/products/docker-desktop)
    -   Linux: [Tải Docker Desktop for Linux](https://docs.docker.com/desktop/install/linux-install/)

## Cách 1: Sử Dụng Docker Images Từ Docker Hub (Khuyên Dùng)

### Bước 1: Cài Đặt Docker Desktop

1. Tải và cài đặt Docker Desktop theo link ở trên
2. Khởi động Docker Desktop
3. Đợi cho đến khi Docker Desktop sẵn sàng (biểu tượng Docker không còn nhấp nháy)

### Bước 2: Tải File Cấu Hình

1. Tải file `docker-compose.prod.yml` về máy
2. Lưu vào một thư mục bất kỳ (ví dụ: `C:\xml-converter\`)

### Bước 3: Chạy Ứng Dụng

1. Mở **Command Prompt** hoặc **PowerShell**
2. Di chuyển đến thư mục chứa file `docker-compose.prod.yml`:

    ```bash
    cd C:\xml-converter\
    ```

3. Chạy lệnh:

    ```bash
    docker-compose -f docker-compose.prod.yml up -d
    ```

4. Đợi Docker tải images và khởi động containers (lần đầu có thể mất vài phút)

### Bước 4: Truy Cập Ứng Dụng

Mở trình duyệt và truy cập:

-   **Frontend**: http://localhost:3000
-   **Backend API**: http://localhost:8080

### Dừng Ứng Dụng

```bash
docker-compose -f docker-compose.prod.yml down
```

### Cập Nhật Ứng Dụng

```bash
docker-compose -f docker-compose.prod.yml pull
docker-compose -f docker-compose.prod.yml up -d
```

## Cách 2: Build Từ Source Code

### Bước 1: Tải Source Code

1. Tải toàn bộ project về máy
2. Giải nén vào thư mục (ví dụ: `C:\xml-converter\`)

### Bước 2: Build và Chạy

1. Mở **Command Prompt** hoặc **PowerShell**
2. Di chuyển đến thư mục project:

    ```bash
    cd C:\xml-converter\
    ```

3. Chạy lệnh:

    ```bash
    docker-compose up --build -d
    ```

4. Đợi quá trình build và khởi động hoàn tất

### Bước 3: Truy Cập Ứng Dụng

Mở trình duyệt và truy cập: http://localhost:3000

## Khắc Phục Sự Cố

### Lỗi: Port đã được sử dụng

Nếu gặp lỗi port 3000 hoặc 8080 đã được sử dụng:

1. Dừng ứng dụng đang chạy trên port đó
2. Hoặc sửa port trong file `docker-compose.prod.yml`:
    ```yaml
    ports:
        - "3001:80" # Thay 3000 thành 3001
    ```

### Lỗi: Docker không chạy

1. Đảm bảo Docker Desktop đang chạy
2. Kiểm tra biểu tượng Docker trong system tray
3. Khởi động lại Docker Desktop nếu cần

### Xem Logs Để Debug

```bash
docker-compose -f docker-compose.prod.yml logs -f
```

## Gỡ Cài Đặt

```bash
# Dừng và xóa containers
docker-compose -f docker-compose.prod.yml down

# Xóa images (tùy chọn)
docker rmi your-dockerhub-username/xml-converter-backend:latest
docker rmi your-dockerhub-username/xml-converter-frontend:latest
```

## Hỗ Trợ

Nếu gặp vấn đề, vui lòng liên hệ team phát triển.
