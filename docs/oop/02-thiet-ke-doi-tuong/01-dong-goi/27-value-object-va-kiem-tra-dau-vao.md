# 27. Value object và kiểm tra đầu vào

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một kiểu riêng gom chính sách kiểm tra và so sánh. Biểu diễn tương đương phải thống nhất với quy tắc nghiệp vụ.

## Mục tiêu học

Tạo EmailAddress có quy tắc kiểm tra xác định và xác nhận hai giá trị cùng nội dung bằng nhau.

## Lý thuyết

Value object gói một ý nghĩa của miền vào kiểu riêng, thay vì để mọi hàm tự hiểu một `String`. `EmailAddress` chọn tập chuỗi chấp nhận được và record dùng nội dung để so bằng nhau. Constructor thiết lập điều kiện cho mọi instance.

Ví dụ chỉ kiểm cấu trúc tối thiểu như vị trí và số lượng dấu @ cùng khoảng trắng. Đây là chính sách đầu vào của bài. Xác minh hộp thư có thật hoặc thuộc về người dùng cần một quy trình bên ngoài kiểu giá trị.

Chuẩn hóa và bình đẳng phải phù hợp nhau. Nếu miền chọn chuẩn hóa phần tên miền, áp dụng trước khi tạo và kiểm nhất quán. Tránh chuyển toàn bộ địa chỉ sang chữ thường một cách mặc định nếu yêu cầu giữ nghĩa của phần trước @.

### Cơ chế và hợp đồng

Dùng kiểu riêng giải quyết primitive obsession khi hai tham số `String` có ý nghĩa khác nhau như mã người dùng và email. Constructor hoặc factory là nơi thống nhất điều kiện nhận. Một phương thức nhận `EmailAddress` có thể trông đợi quy tắc cấu trúc đã được kiểm ở biên.

### Đối chiếu thiết kế

Tách ba quyết định: chuỗi đúng cú pháp mà ứng dụng chấp nhận, chuẩn hóa dùng để so, và xác minh hộp thư. Kiểm tối thiểu trong notebook cho ví dụ dễ đọc và không phải bộ kiểm đầy đủ. Phạm vi chấp nhận thực tế nên khớp với hệ thống gửi và quy trình xác minh.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu có hai form nhập email, nên chép regex vào cả hai và bỏ validate ở value object không?

**Đáp án.** Không. Form có thể báo lỗi sớm cho UX, nhưng biên dựng value object cần một quy tắc chung cho mọi đường nhập.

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
