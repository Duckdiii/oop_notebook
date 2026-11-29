# 05. Phương thức và dữ liệu của instance

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một phương thức có thể trả về lời chào cấu thành từ tên. Phần gọi quyết định hiển thị ở đâu.

## Mục tiêu học

Viết phương thức tạo chuỗi từ tên của instance và kiểm tra kết quả qua giá trị trả về.

## Lý thuyết

Phương thức instance đọc dữ liệu của đối tượng nhận lời gọi, biểu diễn bằng `this`. `a.greeting()` và `b.greeting()` chạy cùng đoạn mã nhưng dùng thành phần `name` của từng đối tượng.

Trả về chuỗi giữ việc tạo nội dung tách khỏi I/O. Caller có thể hiển thị, ghép vào email hoặc kiểm tra chuỗi ngay. Đưa `System.out.println` vào phương thức sẽ buộc mọi caller chịu hiệu ứng ghi console.

Với cùng tên và cùng mẫu, phương thức trong bài cho cùng kết quả và không sửa trạng thái. Nếu lời chào cần nhiều ngôn ngữ, mẫu hoặc locale có thể thành đầu vào rõ ràng để kết quả có thể kiểm thử theo từng trường hợp.

### Cơ chế và hợp đồng

Đối tượng có thể cùng tham gia một lời gọi theo hai vai trò. Khi gọi `alice.greetingFor(bob)`, `this` là Alice, còn tham số là Bob. Một phiên bản tương tác có thể đọc `other.name()` để tạo lời chào người nhận và dùng `this.name()` để biết ai gửi.

### Đối chiếu thiết kế

Bản Java hiện tại luyện lời chào từ trạng thái của một instance. Bài nguồn mở rộng bằng đối tượng làm đối số. Nếu cần tiếp nhận nhiều định dạng lời chào, truyền formatter có thể hữu ích. Nếu câu chào chỉ dùng tên người nhận, chấp nhận tên như giá trị có thể đủ và giảm phụ thuộc kiểu.

### Tự kiểm lý thuyết

**Câu hỏi.** Trong `alice.greetingFor(bob)`, đảo thành `bob.greetingFor(alice)` có đổi vai trò không?

**Đáp án.** Có. Receiver trở thành Bob, tham số trở thành Alice. Truyền tham chiếu không chuyển quyền sở hữu đối tượng.

## Tình huống thực tế

Trang web và email đều cần lời chào cho cùng khách hàng, nhưng một bên hiển thị HTML và bên kia tạo nội dung thư.

## Thực hành

Tạo hai người và kiểm tra hai lời chào mà không cần đọc console. [Bài tham khảo 05](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/05-person-greeting)

## Lời giải Java từng bước

1. Lưu tên trên từng instance `Person`.
2. Trả lời chào dưới dạng chuỗi để người gọi tùy chọn cách hiển thị.
3. So hai chuỗi trả về từ hai instance.

[Mã Java](vi-du-java/Lesson005.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson005.java` từ thư mục gốc.

## Lỗi thường gặp

In thẳng trong greeting() buộc người gọi phụ thuộc console. Trả chuỗi để gọi từ giao diện, email hoặc test.

---

[Bài trước · 04. Đóng gói trạng thái](04-dong-goi-trang-thai.md) · [Bài tiếp · 06. Hành động bảo vệ số dư](../02-bat-bien-va-gia-tri/06-hanh-dong-bao-ve-so-du.md)
