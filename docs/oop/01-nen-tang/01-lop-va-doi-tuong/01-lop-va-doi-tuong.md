# 01. Lớp và đối tượng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp định nghĩa dữ liệu và hành vi. Hai đối tượng hình chữ nhật giữ kích thước riêng và dùng chung cách tính diện tích.

## Mục tiêu học

Tạo hai instance từ cùng một lớp, gọi area() và giải thích vì sao mỗi instance cho kết quả riêng.

## Lý thuyết

Lớp là khai báo một kiểu. Nó mô tả thành phần dữ liệu (field) và các thao tác (method) có thể gọi trên đối tượng của kiểu đó. Mỗi đối tượng có trạng thái riêng, trong khi các instance dùng chung phần định nghĩa method.

Biến kiểu tham chiếu giữ một tham chiếu đến đối tượng. Gán `Rectangle b = a` cho hai biến trỏ cùng một đối tượng, còn hai biểu thức `new Rectangle(...)` tạo hai đối tượng độc lập. Field đánh dấu `static` thuộc về lớp nên dùng chung giữa các instance.

Khi gọi `a.area()`, phép tính lấy hai cạnh từ đối tượng `a`. Trong bài này `Rectangle` là record, một dạng lớp phù hợp để biểu diễn hai kích thước cố định. Giá trị như kích thước nên được lưu trên instance. Một hằng số dùng chung mới phù hợp với `static`.

### Cơ chế và hợp đồng

Trong Java, trường của instance được truy cập qua đối tượng nhận lời gọi. Nếu triển khai `Rectangle` bằng class thường, constructor có thể gán hai trường `private final` và `area()` đọc chúng. Record trong ví dụ công bố thêm accessor theo tên thành phần và tự sinh phép so giá trị. Hai cách đều giữ chung công thức mà mỗi hình vẫn có dữ liệu riêng. Với kiểu `int`, `Math.multiplyExact` còn định nghĩa rõ cách xử lý diện tích vượt miền biểu diễn.

### Đối chiếu thiết kế

Phân biệt `a = b` với tạo một hình mới có chiều rộng và cao bằng b. Phép gán không sao chép đối tượng. Một kiểu bất biến cho hai biến chia sẻ an toàn. Nếu chiều rộng thay đổi được thì chọn trách nhiệm sửa qua API và kiểm alias. Trong công cụ đo, cũng cần thống nhất đơn vị vì `2 × 3` có thể là 6 m² hoặc 6 cm².

### Tự kiểm lý thuyết

**Câu hỏi.** Với `a = new Rectangle(2, 3), b = a, c = new Rectangle(2, 3)`, những cặp nào cùng tham chiếu và cùng giá trị?

**Đáp án.** a và b cùng tham chiếu. a và c là hai đối tượng khác nhau nhưng equals của record trả true.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Công cụ báo giá cắt kính tạo một hình chữ nhật cho từng tấm để tính diện tích theo số đo của tấm đó.

## Thực hành

Tạo hình 2 × 3 và 3 × 4. Kiểm tra diện tích 6 và 12. Thử tạo một hình có cạnh bằng 0. [Bài tham khảo 01](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/01-rectangle)

## Lời giải Java từng bước

1. Đặt hai cạnh trong mỗi `Rectangle` và kiểm tra chúng ngay khi tạo.
2. Tính diện tích bằng tích hai cạnh trong `area()`.
3. Tạo hai hình riêng và thử cạnh 0 để kiểm tra bất biến.

[Mã Java](vi-du-java/Lesson001.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson001.java` từ thư mục gốc.

## Lỗi thường gặp

Khai báo chiều rộng là static khiến các tấm dùng chung số đo. Đặt kích thước trong từng instance và kiểm tra hai tấm có cạnh khác nhau.

---

[Bài tiếp · 02. Constructor và bất biến](02-constructor-va-bat-bien.md)
