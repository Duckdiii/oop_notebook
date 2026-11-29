# Trừu tượng và lắp ghép

[Lộ trình](../../README.md) / [Thiết kế đối tượng](../README.md) · Bài 48–55

## 48. Lớp trừu tượng

Dùng lớp trừu tượng khi các subtype cùng chia sẻ trạng thái, bất biến hoặc quy trình ổn định.

**Thực hành.** Viết hai gói dịch vụ cùng kiểm tra thời hạn, nhưng tính giá khác nhau. [Bài tham khảo 48](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/48-abstract-class)

**Lời giải Java từng bước.**

1. Đưa kiểm tra hạn gói vào lớp trừu tượng `Plan`.
2. Mỗi lớp con cài đặt `monthlyPrice()` theo mức giá của mình.
3. Cùng một ngày hết hạn được đánh giá giống nhau ở cả hai gói.

[Mã Java](vi-du-java/Lesson048.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson048.java` từ thư mục gốc.

## 49. Chọn interface hoặc abstract class

Interface diễn tả vai trò có thể xuất hiện ở nhiều phân cấp. Abstract class phù hợp với cài đặt chung đã biết.

**Thực hành.** Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

**Lời giải Java từng bước.**

1. Định nghĩa vai trò `Exportable` cho tài liệu và ảnh.
2. Đặt việc bọc kết quả HTML trong lớp cơ sở có cài đặt chung.
3. Gọi qua interface và kiểm tra đúng payload của hai loại.

[Mã Java](vi-du-java/Lesson049.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson049.java` từ thư mục gốc.

## 50. Repository interface

Ứng dụng định nghĩa thao tác lưu và tìm theo nhu cầu. Adapter chọn bộ nhớ, file hoặc database.

**Thực hành.** Dùng một contract test cho fake. Kiểm tra tìm theo mã thiếu và lưu một đơn rồi đọc lại. [Bài tham khảo 50](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/50-repository-interface)

**Lời giải Java từng bước.**

1. Định nghĩa hợp đồng tìm và lưu theo nhu cầu ứng dụng.
2. Viết `MemoryRepository` bằng map và trả `Optional` cho trường hợp thiếu.
3. Chạy cùng hàm kiểm hợp đồng với adapter bộ nhớ.

[Mã Java](vi-du-java/Lesson050.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson050.java` từ thư mục gốc.

## 51. Dependency injection

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

**Thực hành.** Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

**Lời giải Java từng bước.**

1. Nhận `Clock` và bộ sinh mã qua constructor.
2. Dùng timezone từ `Clock` khi xác định ngày đặt.
3. Tiêm hai clock cùng instant nhưng khác múi giờ để kiểm tra ngày khác.

[Mã Java](vi-du-java/Lesson051.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson051.java` từ thư mục gốc.

## 52. Interface Segregation

Chia giao diện theo nhu cầu của người gọi. Màn hình chỉ đọc có thể phụ thuộc vào thao tác tìm.

**Thực hành.** Tạo màn hình chỉ nhận OrderReader. Kiểm tra nó có thể dùng một adapter không có khả năng ghi. [Bài tham khảo 52](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/52-interface-segregation)

**Lời giải Java từng bước.**

1. Tách `OrderReader` và `OrderWriter` theo nhu cầu của caller.
2. Cho màn hình nhận `OrderReader` và định nghĩa cách hiển thị khi thiếu.
3. Lắp lambda chỉ đọc và chạy hai trường hợp tìm thấy và không thấy.

[Mã Java](vi-du-java/Lesson052.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson052.java` từ thư mục gốc.

## 53. Entity và value object

Đơn giữ định danh qua nhiều lần cập nhật. Dòng hàng hoặc địa chỉ gắn với đơn có thể được mô hình hóa theo giá trị.

**Thực hành.** Tạo hai snapshot cùng mã đơn khác trạng thái và hai giá trị giống nội dung. Giải thích phép so sánh đã chọn. [Bài tham khảo 53](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/53-value-object-vs-entity)

**Lời giải Java từng bước.**

1. Cho snapshot đơn giữ mã và trạng thái, với phép so định danh riêng.
2. Dùng `record` cho địa chỉ để so theo thành phần.
3. So hai snapshot khác trạng thái của cùng đơn và hai bản địa chỉ độc lập.

[Mã Java](vi-du-java/Lesson053.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson053.java` từ thư mục gốc.

## 54. Lỗi miền mang ngữ cảnh

Mã lỗi và dữ liệu có cấu trúc giúp tầng ngoài dịch thông báo ổn định.

**Thực hành.** Trả mã ORDER_NOT_EDITABLE khi thêm dòng sau xác nhận. Kiểm tra mã lỗi và trạng thái cũ. [Bài tham khảo 54](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/54-domain-exception)

**Lời giải Java từng bước.**

1. Tạo lỗi miền mang mã ổn định và mã đơn.
2. Trước khi thêm dòng, kiểm tra đơn đã xác nhận chưa.
3. Bắt lỗi để kiểm mã và xác nhận số dòng cũ được giữ.

[Mã Java](vi-du-java/Lesson054.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson054.java` từ thư mục gốc.

## 55. Thực hành tổng hợp hệ đặt hàng

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

**Thực hành.** Chạy rồi mở rộng [dự án Java](../../05-du-an-dat-hang/README.md). Thêm một chính sách giảm giá và kiểm tra cả đơn rỗng lẫn thao tác sau xác nhận. [Bài tham khảo 55](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system)

**Lời giải Java từng bước.**

1. Tạo đơn nháp và thêm từng dòng qua hành động có kiểm tra số tiền.
2. Tiêm policy tính giá, repository và đồng hồ vào dịch vụ, rồi xác nhận và lưu snapshot.
3. Kiểm tra giảm giá, ngày đặt, đơn rỗng và việc khóa chỉnh sửa sau xác nhận.

[Mã Java](vi-du-java/Lesson055.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson055.java` từ thư mục gốc.
