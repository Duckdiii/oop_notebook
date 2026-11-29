# 30. Bảo vệ dữ liệu nhạy cảm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đóng gói cả cách hiển thị. toString và DTO phục vụ log cần chủ động bỏ giá trị nhạy cảm.

## Mục tiêu học

Thiết kế toString và dữ liệu ghi log chỉ chứa mã định danh, rồi kiểm tra bằng giá trị nhạy cảm giả.

## Lý thuyết

Đóng gói dữ liệu nhạy cảm vừa liên quan tới quyền đọc, vừa liên quan tới dữ liệu được công bố ra ngoài. Trường private có thể vẫn lộ nếu `toString`, serialization hoặc cấu hình logger đọc nó rồi đưa ra bản ghi.

Ví dụ định nghĩa `CredentialSummary` chỉ chứa mã và `toString` xây chuỗi từ trường được phép hiển thị. Chọn danh sách trường được phép giúp một trường nhạy cảm mới không tự động xuất hiện trong biểu diễn log.

Dùng giá trị giả để kiểm chuỗi log và DTO. Việc bỏ bí mật khỏi hai biểu diễn ở ví dụ chỉ bảo vệ hai đường đó. Khi áp dụng thực tế, kiểm thêm log có cấu trúc, thông báo lỗi và cơ chế serialization tại biên.

## Tình huống thực tế

Dịch vụ tích hợp lưu thông tin định danh của khóa API để hỗ trợ gỡ lỗi. Log vận hành chỉ cần mã khóa để tra cứu sự cố.

## Thực hành

Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

## Lời giải Java từng bước

1. Giữ giá trị nhạy cảm trong trường riêng của `Credential`.
2. Tự viết `toString()` chỉ nêu mã và tạo đối tượng log chỉ mang mã.
3. Dùng dữ liệu giả rồi kiểm tra cả hai chuỗi đều bỏ giá trị nhạy cảm.

[Mã Java](vi-du-java/Lesson030.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson030.java` từ thư mục gốc.

## Lỗi thường gặp

In cả object hay DTO gốc có thể ghi cả bí mật, kể cả khi trường private. Chọn rõ trường được ghi và kiểm tra chuỗi log với giá trị giả.

---

[Bài trước · 29. Thuộc tính tính toán](29-thuoc-tinh-tinh-toan.md) · [Bài tiếp · 31. Bất biến nhiều trường](31-bat-bien-nhieu-truong.md)
