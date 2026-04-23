# Bài tập 1 - Phần 1: Phân tích HibernateConfig

## 1) Vì sao thiếu `hibernate.dialect` có thể làm Hibernate không khởi động?

`hibernate.dialect` cho Hibernate biết "ngôn ngữ SQL" cần sinh ra cho hệ quản trị CSDL cụ thể (MySQL, PostgreSQL, ...).

Khi không có dialect:
- Hibernate thử tự suy luận dialect từ metadata của JDBC connection.
- Nếu kết nối DB lỗi (sai username/password, DB chưa chạy, URL sai, mạng lỗi), Hibernate không đọc được metadata.
- Lúc đó Hibernate không xác định được dialect để build `SessionFactory` và context có thể fail startup.

Trong log bạn gửi, lỗi gốc hiện tại là:
- `Access denied for user 'root'@'localhost'`

Nghĩa là kết nối MySQL đang sai thông tin đăng nhập. Đây là lý do trực tiếp làm app fail.

## 2) Thuộc tính nào giúp tự động tạo bảng từ Java class?

Thuộc tính quyết định việc tạo/cập nhật schema là:
- `hibernate.hbm2ddl.auto`

Giá trị thường dùng:
- `none`: không làm gì với schema
- `validate`: chỉ kiểm tra schema có đúng với entity
- `update`: cập nhật schema theo entity (không đảm bảo an toàn tuyệt đối cho mọi thay đổi)
- `create`: tạo mới schema mỗi lần start (xóa dữ liệu cũ)
- `create-drop`: tạo lúc start, xóa lúc stop

Với bài tập này, để tự động sinh bảng `medicines`, `prescriptions` từ entity, có thể dùng `update` (học tập) hoặc dùng migration tool cho dự án thật.

## 3) Kết luận nhanh

- Cấu hình `hibernate.hbm2ddl.auto=update` là đúng cho mục tiêu tự tạo bảng.
- Nếu app vẫn không tạo bảng, thường do app chưa kết nối được DB (như lỗi `Access denied`) nên Hibernate chưa kịp chạy schema update.
- Sau khi sửa đúng tài khoản/mật khẩu MySQL, schema sẽ được tạo/cập nhật theo entity.
