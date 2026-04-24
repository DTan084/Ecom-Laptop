# 🛒 Laptopshop - Website Thương Mại Điện Tử

Ứng dụng bán laptop với đầy đủ tính năng giỏ hàng, thanh toán và quản trị. Xây dựng theo kiến trúc Enterprise MVC chuẩn.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)

## 📋 Mục Lục

- [Tính Năng](#-tính-năng)
- [Công Nghệ](#-công-nghệ)
- [Cài Đặt](#-cài-đặt)
- [Tài Khoản Mặc Định](#-tài-khoản-mặc-định)
- [Kiến Trúc](#-kiến-trúc)

## ✨ Tính Năng

### Khách Hàng
- 🏠 Xem danh sách sản phẩm với phân trang, lọc và sắp xếp
- 🔍 Tìm kiếm theo hãng, giá, mục đích sử dụng
- 🛒 Giỏ hàng: thêm/xóa/cập nhật số lượng
- 💳 Đặt hàng với thông tin giao hàng
- 📜 Xem lịch sử đơn hàng
- 👤 Đăng ký tài khoản

### Quản Trị Viên
- 📊 Dashboard tổng quan
- 👥 Quản lý người dùng (CRUD)
- 📦 Quản lý sản phẩm (CRUD + upload ảnh)
- 📋 Quản lý đơn hàng và cập nhật trạng thái
- 🔒 Phân quyền Admin/User

### Kỹ Thuật
- ✅ Validation đầu vào với Bean Validation
- 🔐 Xác thực tập trung với Spring Security
- 📄 Phân trang nhất quán
- 💾 Transaction management đầy đủ
- 🎯 Xử lý lỗi tập trung
- 🏗️ Kiến trúc MVC + REST API hybrid

## 🛠️ Công Nghệ

**Backend:**
- Java 17
- Spring Boot 3.2.x
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL 8.0

**Frontend:**
- JSP + JSTL
- Bootstrap 5
- jQuery + AJAX

**DevOps:**
- Docker & Docker Compose
- Maven

## 🚀 Cài Đặt

### Yêu Cầu
- Java 17+
- Docker Desktop (khuyến nghị) hoặc MySQL 8.0
- Maven 3.6+ (có sẵn wrapper)

### Cách 1: Chạy với Docker (Khuyến Nghị)

```bash
# Clone repository
git clone https://github.com/yourusername/laptopshop.git
cd laptopshop

# Chạy ứng dụng
docker compose up --build
```

**Truy cập:**
- Ứng dụng: http://localhost:8080/
- Trang Admin: http://localhost:8080/admin
- MySQL: localhost:3306 (root/password)

### Cách 2: Chạy Local

1. **Tạo database MySQL:**
```sql
CREATE DATABASE laptopshop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. **Cấu hình kết nối** trong `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/laptopshop
spring.datasource.username=root
spring.datasource.password=yourpassword
```

3. **Chạy ứng dụng:**
```bash
./mvnw spring-boot:run
```

## 🔑 Tài Khoản Mặc Định

Ứng dụng tự động tạo tài khoản khi chạy lần đầu:

| Vai Trò | Email | Mật Khẩu |
|---------|-------|----------|
| Admin | admin@laptopshop.vn | 123456 |
| User | user@laptopshop.vn | 123456 |

⚠️ **Lưu ý:** Đổi mật khẩu khi deploy production!

## 🏗️ Kiến Trúc

### Mô Hình Layered MVC

```
┌─────────────────────────────────┐
│   Presentation Layer            │
│   (Controllers, DTOs, Views)    │
├─────────────────────────────────┤
│   Business Layer                │
│   (Services, Business Logic)    │
├─────────────────────────────────┤
│   Persistence Layer             │
│   (Repositories, Entities)      │
├─────────────────────────────────┤
│   Database (MySQL)              │
└─────────────────────────────────┘
```

### Hybrid MVC + REST API

Dự án sử dụng kiến trúc hybrid:
- **MVC Controllers** (`@Controller`) - Render trang JSP
- **REST Controllers** (`@RestController`) - Xử lý AJAX (JSON)
- **Shared Services** - Logic nghiệp vụ dùng chung

**Lợi ích:**
- ✅ SEO tốt (server-side rendering)
- ✅ UX mượt mà (AJAX không reload trang)
- ✅ Tốc độ tải trang nhanh

### Cấu Trúc Thư Mục

```
src/main/java/vn/ecommerce/laptopshop/
├── config/              # Cấu hình (Security, MVC, Exception)
├── controller/          
│   ├── admin/          # Controllers quản trị
│   └── client/         # Controllers khách hàng
├── domain/             
│   ├── constant/       # Constants
│   └── dto/           # Data Transfer Objects
├── exception/          # Custom exceptions
├── mapper/            # Entity ↔ DTO mappers
├── repository/        # Data access layer
├── service/           # Business logic
└── util/              # Utilities
```

## 📚 API Documentation

### REST API Endpoint

**Thêm sản phẩm vào giỏ hàng** (AJAX)
```http
POST /api/add-product-to-cart
Content-Type: application/json

Request:
{
  "productId": 1,
  "quantity": 2
}

Response:
{
  "cartSum": 5,
  "message": "Đã thêm sản phẩm vào giỏ hàng"
}
```

### MVC Routes

**Admin** (yêu cầu `ROLE_ADMIN`):
- `GET /admin` - Dashboard
- `GET /admin/user` - Quản lý user
- `GET /admin/product` - Quản lý sản phẩm
- `GET /admin/order` - Quản lý đơn hàng

**Client:**
- `GET /` - Trang chủ
- `GET /products` - Danh sách sản phẩm
- `GET /product/{id}` - Chi tiết sản phẩm
- `GET /cart` - Giỏ hàng (cần đăng nhập)
- `POST /place-order` - Đặt hàng (cần đăng nhập)
- `GET /order-history` - Lịch sử đơn hàng (cần đăng nhập)

## 🧪 Build & Test

```bash
# Compile
./mvnw clean compile

# Chạy tests
./mvnw test

# Build WAR file
./mvnw clean package

# Chạy với profile production
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

## 🔧 Cấu Hình

File `application.properties`:

```properties
# Server
server.port=8080

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/laptopshop
spring.datasource.username=root
spring.datasource.password=password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

# Upload
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# Data Init
app.data.init.enabled=true
app.data.init.admin.email=admin@laptopshop.vn
app.data.init.admin.password=123456
```