# 54. Lỗi miền mang ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Mã lỗi và dữ liệu có cấu trúc giúp tầng ngoài dịch thông báo ổn định.

## Mục tiêu học

Trả lỗi có mã ổn định và mã đơn kèm theo, rồi kiểm tra lệnh lỗi không làm thay đổi số dòng.

## Lý thuyết

Lỗi miền diễn tả quy tắc nghiệp vụ bị vi phạm. Một mã ổn định cùng dữ liệu như mã đơn giúp các tầng ngoài chuyển lỗi sang HTTP, thông báo hoặc log phù hợp mà vẫn nhận diện được cùng nguyên nhân.

Ở ví dụ, thêm dòng sau xác nhận ném `OrderError` trước khi tăng số dòng. Caller có thể kiểm `code` và `orderId`. Kết quả và trạng thái cũ đều là phần của hợp đồng lỗi cần được kiểm.

Tách lỗi miền dự kiến với ngoại lệ kỹ thuật như kho tạm mất kết nối. Khi thiết kế lỗi, chỉ mang dữ liệu cần xử lý và xác định nơi quyết định thông báo. Không dùng nguyên văn message như một khóa giao thức.

### Cơ chế và hợp đồng

Lỗi hữu ích cho caller khi chứa định danh lỗi ổn định, phạm vi tài nguyên và dữ liệu để phản hồi. Đơn bị khóa chỉnh sửa có thể trả code ORDER_NOT_EDITABLE cùng mã đơn, còn câu thông báo theo ngôn ngữ nằm ở biên. Giữ mã và hợp đồng lỗi có phiên bản như dữ liệu trả về.

### Đối chiếu thiết kế

Phân biệt lỗi nghiệp vụ thao tác bị từ chối với lỗi backend chưa xử lý xong. HTTP có thể ánh xạ trạng thái theo hợp đồng của endpoint. Không đưa thông tin nhạy cảm hoặc stack trace vào thông báo. Có thể dùng Result nếu lỗi dự kiến cần được xử lý ngay sau lời gọi.

### Tự kiểm lý thuyết

**Câu hỏi.** Đổi câu thông báo từ tiếng Anh sang tiếng Việt có cần đổi mã lỗi không?

**Đáp án.** Không. Mã nhận diện nguyên nhân vẫn giữ nguyên. Bên gọi xử lý theo mã, giao diện chọn thông báo.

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
