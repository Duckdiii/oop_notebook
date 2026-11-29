# 27. Value object và kiểm tra đầu vào

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một kiểu riêng gom chính sách kiểm tra và so sánh. Biểu diễn tương đương phải thống nhất với quy tắc nghiệp vụ.

## Mục tiêu học

Tạo EmailAddress có quy tắc kiểm tra xác định và xác nhận hai giá trị cùng nội dung bằng nhau.

## Tình huống thực tế

Ứng dụng tuyển sinh nhận email từ biểu mẫu và tệp CSV. Cả hai lối nhập dùng chung một quy tắc trước khi lưu hồ sơ.

## Thực hành

Viết EmailAddress với quy tắc đơn giản và công bố giới hạn. Từ chối thiếu phần trước hoặc sau @. [Bài tham khảo 27](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/27-email-address)

## Lời giải Java từng bước

1. Đưa việc kiểm tra vào constructor của `EmailAddress`.
2. Ví dụ chỉ nhận chuỗi có đúng một dấu `@`, hai phần không rỗng và không có khoảng trắng.
3. So hai giá trị cùng nội dung rồi thử thiếu mỗi phần.

[Mã Java](vi-du-java/Lesson027.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson027.java` từ thư mục gốc.

## Lỗi thường gặp

Chép regex ở nhiều nơi hoặc xem kiểm tra cú pháp là xác minh hộp thư. Gom quy tắc đã chọn trong value object và dùng bước xác minh riêng khi cần.

---

[Bài trước · 26. Hành động nghiệp vụ thay setter](26-hanh-dong-nghiep-vu-thay-setter.md) · [Bài tiếp · 28. Defensive copy](28-defensive-copy.md)
