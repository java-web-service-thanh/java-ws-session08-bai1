# [Bài tập tổng hợp 1] - Quản lý tồn kho (Inventory Management System)

## Mục tiêu
- Bóc tách các khía cạnh cắt ngang (Security, Logging, Performance) ra khỏi tầng Service bằng **Spring AOP**.
- Tầng Service chỉ còn đúng nghiệp vụ tồn kho.

## Thực thể dữ liệu
- `Product`: `id`, `sku` (unique), `name`, `quantity`, `price`
- `InventoryLog`: `id`, `timestamp`, `username`, `action`, `detail`

## REST API
### 1) Nhập kho
`POST /api/products/stock-in`
- Headers: `X-User`, `X-Role`
- Body:
```json
{ "sku": "IPHONE15", "quantity": 50 }
```

### 2) Xuất kho
`POST /api/products/stock-out`
- Headers: `X-User`, `X-Role`
- Body:
```json
{ "sku": "IPHONE15", "quantity": 10 }
```

### 3) Kiểm kê kho
`GET /api/products/inspect`
- Headers: `X-User`, `X-Role`

### 4) Xóa sản phẩm (chỉ ADMIN)
`DELETE /api/products/{id}`
- Headers: `X-User`, `X-Role`

## Ràng buộc kỹ thuật
- Validation tại DTO: `sku` không được trống, `quantity` phải > 0.
- JPQL Update trực tiếp DB (không load entity lên Java) cho stock-in/stock-out.
- AOP dùng `args(...)` để lấy `sku`, `quantity`, `username`, `role`.

## Chạy dự án
1) Tạo database MySQL (hoặc để auto-create) và cấu hình biến môi trường (tùy chọn):
- `DB_URL` (mặc định: `jdbc:mysql://localhost:3306/btth1_inventory?...`)
- `DB_USER` (mặc định: `root`)
- `DB_PASS` (mặc định rỗng)

2) Run:
`mvn spring-boot:run`

