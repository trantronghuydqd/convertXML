# Hướng Dẫn Build và Đẩy Images Lên Docker Hub (Cho Developer)

## Bước 1: Tạo Tài Khoản Docker Hub

1. Truy cập https://hub.docker.com/
2. Đăng ký tài khoản miễn phí
3. Ghi nhớ username của bạn

## Bước 2: Login Docker Hub

```bash
docker login
```

Nhập username và password của Docker Hub.

## Bước 3: Cập Nhật File docker-compose.prod.yml

Sửa `your-dockerhub-username` thành username thực của bạn trong file:

-   `docker-compose.prod.yml`

## Bước 4: Build Images

### Build Backend

```bash
docker build -t your-dockerhub-username/xml-converter-backend:latest .
```

### Build Frontend

```bash
cd frontend
docker build -t your-dockerhub-username/xml-converter-frontend:latest .
cd ..
```

## Bước 5: Đẩy Images Lên Docker Hub

### Push Backend

```bash
docker push your-dockerhub-username/xml-converter-backend:latest
```

### Push Frontend

```bash
docker push your-dockerhub-username/xml-converter-frontend:latest
```

## Bước 6: Chia Sẻ Với Người Dùng

Gửi cho người dùng:

1. File `docker-compose.prod.yml`
2. File `DEPLOYMENT.md` (hướng dẫn cài đặt)

## Cập Nhật Version Mới

### Tag với version cụ thể

```bash
# Backend
docker build -t your-dockerhub-username/xml-converter-backend:v1.0.0 .
docker push your-dockerhub-username/xml-converter-backend:v1.0.0

# Frontend
cd frontend
docker build -t your-dockerhub-username/xml-converter-frontend:v1.0.0 .
docker push your-dockerhub-username/xml-converter-frontend:v1.0.0
cd ..
```

### Cập nhật tag latest

```bash
# Backend
docker tag your-dockerhub-username/xml-converter-backend:v1.0.0 your-dockerhub-username/xml-converter-backend:latest
docker push your-dockerhub-username/xml-converter-backend:latest

# Frontend
docker tag your-dockerhub-username/xml-converter-frontend:v1.0.0 your-dockerhub-username/xml-converter-frontend:latest
docker push your-dockerhub-username/xml-converter-frontend:latest
```

## Script Tự Động (Tùy chọn)

Tạo file `build-and-push.sh` (Linux/Mac) hoặc `build-and-push.bat` (Windows)
