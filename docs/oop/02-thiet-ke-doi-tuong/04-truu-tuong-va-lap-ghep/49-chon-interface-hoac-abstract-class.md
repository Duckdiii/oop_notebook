# 49. Chọn interface hoặc abstract class

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Interface diễn tả vai trò có thể xuất hiện ở nhiều phân cấp. Abstract class phù hợp với cài đặt chung đã biết.

## Mục tiêu học

Dùng interface cho vai trò xuất HTML và đặt phần bọc chung trong lớp cơ sở khi các kiểu có cài đặt phù hợp.

## Lý thuyết

Interface diễn tả một vai trò mà các đối tượng có thể thực hiện. Abstract class có thể chia sẻ constructor, trạng thái và hành vi cài sẵn. Java cho một lớp triển khai nhiều interface nhưng chỉ kế thừa trực tiếp một lớp.

`Exportable` giúp caller gọi `html()` mà không cần biết loại tài sản. `HtmlAsset` giữ khuôn bao HTML chung, còn tài liệu và ảnh cung cấp phần nội dung khác nhau. Hai cơ chế bổ sung nhau khi cả vai trò và cài đặt chung đều có nghĩa.

Việc dùng chung cài đặt có thể đặt trong một collaborator thay cho lớp cha. Cân nhắc khi nhiều đối tượng đã cần những lớp cha khác nhau hoặc khi cách xuất HTML thay đổi độc lập với kiểu tài sản.

### Cơ chế và hợp đồng

Chọn theo câu hỏi. Interface hữu ích khi caller cần một khả năng, như xuất HTML. Abstract class hữu ích khi các triển khai có phần cài đặt và bất biến dùng chung. Interface cũng có thể có default method, nhưng không giữ trạng thái instance theo cách lớp cơ sở làm được.

### Đối chiếu thiết kế

Một hình ảnh có thể vừa Exportable vừa Storable. Có thể để lớp cha làm việc riêng của tài sản, còn bộ RenderHtml được truyền như collaborator nếu phần bọc thay đổi độc lập. Kết hợp interface với abstract class chỉ khi cả vai trò và hành vi chung đều xuất hiện thật.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai lớp cùng phải xuất HTML có bắt buộc cùng kế thừa một lớp cha không?

**Đáp án.** Không. Chúng có thể cùng cài interface và dùng collaborator chung hoặc cài độc lập tùy cấu trúc.

## Tình huống thực tế

Trang quản trị hiển thị tài liệu và ảnh trong cùng khung HTML. Phần hiển thị chỉ cần khả năng xuất, còn mỗi loại xác định nội dung của mình.

## Thực hành

Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

## Lời giải Java từng bước

1. Định nghĩa vai trò `Exportable` cho tài liệu và ảnh.
2. Đặt việc bọc kết quả HTML trong lớp cơ sở có cài đặt chung.
3. Gọi qua interface và kiểm tra đúng payload của hai loại.

[Mã Java](vi-du-java/Lesson049.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson049.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn abstract class chỉ vì hai kiểu có cùng phương thức có thể kéo thêm phụ thuộc không cần thiết. Tách vai trò qua interface, rồi chia sẻ cài đặt khi thật sự giống nhau.

---

[Bài trước · 48. Lớp trừu tượng](48-lop-truu-tuong.md) · [Bài tiếp · 50. Repository interface](50-repository-interface.md)
