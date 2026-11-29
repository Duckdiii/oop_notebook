# 54. Lỗi miền mang ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mã lỗi và dữ liệu có cấu trúc giúp tầng ngoài dịch thông báo ổn định.

## Mục tiêu học

Trả lỗi có mã ổn định và mã đơn kèm theo, rồi kiểm tra lệnh lỗi không làm thay đổi số dòng.

## Tình huống thực tế

Ứng dụng quản trị cần chuyển lỗi đơn đã xác nhận thành thông báo đúng ngôn ngữ, đồng thời ghi mã đơn cho nhóm hỗ trợ.

## Thực hành

Trả mã ORDER_NOT_EDITABLE khi thêm dòng sau xác nhận. Kiểm tra mã lỗi và trạng thái cũ. [Bài tham khảo 54](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/54-domain-exception)

## Lời giải Java từng bước

1. Tạo lỗi miền mang mã ổn định và mã đơn.
2. Trước khi thêm dòng, kiểm tra đơn đã xác nhận chưa.
3. Bắt lỗi để kiểm mã và xác nhận số dòng cũ được giữ.

[Mã Java](vi-du-java/Lesson054.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson054.java` từ thư mục gốc.

## Lỗi thường gặp

Cho bên gọi dựa vào nguyên văn thông báo để quyết định hành vi khiến đổi câu chữ dễ làm gãy tích hợp. Công bố mã lỗi và dữ liệu có cấu trúc.

---

[Bài trước · 53. Entity và value object](53-entity-va-value-object.md) · [Bài tiếp · 55. Thực hành tổng hợp hệ đặt hàng](55-thuc-hanh-tong-hop-he-dat-hang.md)
