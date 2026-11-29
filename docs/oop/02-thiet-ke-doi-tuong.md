# Thiết kế đối tượng

Học cách bảo vệ bất biến, chọn composition hoặc kế thừa, dùng đa hình và đặt hợp đồng cho người gọi. Một lớp có lớp con vẫn cần xác định hành vi nào được cam kết. Đọc [Abstract Data Types của MIT](../materials/02-mit-abstract-data-types.pdf) và [bài báo về behavioral subtyping](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html).

Ví dụ, với `interface ShippingPolicy { long fee(long weightGrams); }`, caller chỉ cần biết đơn vị, giới hạn đầu vào và cách xử lý lỗi. Hai chính sách có thể tính bằng công thức khác nhau nhưng vẫn phải giữ những cam kết đó.

## Đóng gói

### 26. Hành động nghiệp vụ thay setter

Kho bảo vệ số lượng qua các hành động nhập và xuất. Một setter số lượng bỏ qua lý do nghiệp vụ của thay đổi.

**Thực hành.** Nhập 8, xuất 3 rồi yêu cầu xuất 6. Kiểm tra còn 5 và ghi rõ lỗi. [Bài tham khảo 26](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/26-inventory-item)

### 27. Value object và kiểm tra đầu vào

Một kiểu riêng gom chính sách kiểm tra và so sánh. Biểu diễn tương đương phải thống nhất với quy tắc nghiệp vụ.

**Thực hành.** Viết EmailAddress với quy tắc đơn giản và công bố giới hạn. Từ chối thiếu phần trước hoặc sau @. [Bài tham khảo 27](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/27-email-address)

### 28. Defensive copy

List.copyOf tạo snapshot cấu trúc. Phần tử mutable vẫn có thể phải sao chép riêng.

**Thực hành.** Đưa danh sách đầu vào vào roster, sửa danh sách gốc và đối chiếu snapshot trước đó. [Bài tham khảo 28](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/28-defensive-copy)

### 29. Thuộc tính tính toán

Giá trị tính được từ bản ghi nguồn có thể tính khi đọc để tránh đồng bộ hai bộ dữ liệu.

**Thực hành.** Lưu số phút từng ca. Sửa một ca và kiểm tra tổng được tính lại đúng. [Bài tham khảo 29](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/29-computed-property)

### 30. Bảo vệ dữ liệu nhạy cảm

Đóng gói cả cách hiển thị. toString và DTO phục vụ log cần chủ động bỏ giá trị nhạy cảm.

**Thực hành.** Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

### 31. Bất biến nhiều trường

Khoảng thời gian yêu cầu start nhỏ hơn end. Kiểm tra cả cặp trong một thao tác.

**Thực hành.** Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

### 32. Máy trạng thái của đơn

Liệt kê các lệnh hợp lệ theo trạng thái. Báo lỗi trước khi sửa bất kỳ dữ liệu nào.

**Thực hành.** Kiểm tra xác nhận rồi giao, giao từ nháp, và xác nhận lại sau khi hủy. [Bài tham khảo 32](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/32-order-state-machine)

## Kế thừa và composition

### 33. Phân cấp kiểu

Lớp trừu tượng có thể định nghĩa hợp đồng diện tích. Phần gọi duyệt một danh sách hình mà không đọc kiểu cụ thể.

**Thực hành.** Viết hình tròn và chữ nhật. Tính tổng diện tích qua List<Shape>. [Bài tham khảo 33](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/33-shape-hierarchy)

### 34. Constructor lớp cha

super truyền dữ liệu chung cho nơi sở hữu bất biến. Tránh gọi hook có thể override trong constructor.

**Thực hành.** Tạo hai loại nhân viên. Cả hai đều từ chối cùng một mã rỗng. [Bài tham khảo 34](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/34-super-constructor)

### 35. Override và overload

Override thay triển khai của cùng chữ ký. Overload thêm chữ ký và Java chọn theo kiểu tĩnh của đối số.

**Thực hành.** Thử annotation @Override trên phương thức sai chữ ký, sửa lại và kiểm tra lời gọi qua kiểu cha. [Bài tham khảo 35](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/35-override-vs-overload)

### 36. Template Method

Lớp cha giữ thứ tự các bước cố định. Lớp con cung cấp phần phụ thuộc định dạng.

**Thực hành.** Viết quy trình đọc, kiểm tra, nhập với hai nguồn. Đầu vào lỗi phải dừng trước bước lưu. [Bài tham khảo 36](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/36-template-method)

### 37. Hành vi chung của tài khoản

Một thao tác chung có thể gọi chính sách phí. Hạn mức phải xét cả số rút và phí.

**Thực hành.** Số dư 100, phí 5, thử rút 98 rồi 95. Lần đầu bị từ chối, lần hai còn 0. [Bài tham khảo 37](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/37-account-types)

### 38. Phạm vi truy cập

public dành cho hợp đồng công khai. protected tạo điểm phụ thuộc cho lớp con. private giữ phần cài đặt có thể đổi.

**Thực hành.** Giữ số dư private, cung cấp phương thức kiểm tra hạn mức cho lớp con và giữ phép cập nhật bên trong lớp sở hữu. [Bài tham khảo 38](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/38-access-levels)

### 39. Ưu tiên composition khi chỉ tái sử dụng

Stack bọc một Deque để công bố push/pop mà không lộ thao tác chèn tùy ý.

**Thực hành.** Viết API stack nhỏ, kiểm tra LIFO và quy tắc pop khi rỗng. [Bài tham khảo 39](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/39-composition-over-inheritance)

## Đa hình và hợp đồng

### 40. Interface cho thanh toán

Checkout nhận hợp đồng thanh toán. Triển khai cụ thể ánh xạ kết quả của từng nhà cung cấp về kết quả thống nhất.

**Thực hành.** Thêm cổng thanh toán giả. Kiểm tra checkout không phụ thuộc tên nhà cung cấp. [Bài tham khảo 40](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/40-payment-method)

### 41. Strategy cho vận chuyển

Chiến lược biểu diễn thuật toán có thể thay tại lúc cấu hình hoặc chạy.

**Thực hành.** Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

### 42. Adapter cho xuất báo cáo

Bên gọi làm việc với một giao diện xuất. Mỗi định dạng tự chịu trách nhiệm về quy tắc escape.

**Thực hành.** Dùng dữ liệu có dấu phẩy, ngoặc kép và xuống dòng. Round-trip ít nhất một định dạng. [Bài tham khảo 42](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/42-report-exporter)

### 43. Hợp đồng lỗi và dự phòng

Kết quả cần giúp caller phân biệt lỗi tạm thời với dữ liệu sai. Gửi dự phòng chỉ khi chính sách cho phép.

**Thực hành.** Mô phỏng timeout và địa chỉ không hợp lệ. Chỉ timeout kích hoạt kênh dự phòng. [Bài tham khảo 43](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/43-notification-channel)

### 44. Liskov Substitution

Một subtype phải giữ cam kết hành vi của kiểu cha. Setter chiều rộng độc lập sẽ xung đột với bất biến của hình vuông.

**Thực hành.** Viết test hợp đồng đổi một cạnh. Thử cả hai hình rồi rút hợp đồng chỉ đọc ra kiểu chung. [Bài tham khảo 44](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/44-liskov-substitution)

### 45. equals và hashCode

Hai đối tượng bằng nhau phải có cùng hash code. Tập hợp băm dùng cả hai để tìm giá trị.

**Thực hành.** Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

### 46. Comparable và Comparator

Comparable đặt thứ tự mặc định. Comparator diễn tả thứ tự theo từng màn hình hay use case.

**Thực hành.** Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

### 47. Đa hình trong kiểm tra dữ liệu

Mỗi quy tắc có thể trả lỗi có mã, rồi lớp điều phối kết hợp các kết quả theo thứ tự công bố.

**Thực hành.** Kiểm tra đơn trống và dòng hàng lỗi cùng lúc. Quy định rõ dừng ở lỗi đầu hay trả cả hai. [Bài tham khảo 47](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/47-polymorphic-validation)

## Trừu tượng và lắp ghép

### 48. Lớp trừu tượng

Dùng lớp trừu tượng khi các subtype cùng chia sẻ trạng thái, bất biến hoặc quy trình ổn định.

**Thực hành.** Viết hai gói dịch vụ cùng kiểm tra thời hạn, nhưng tính giá khác nhau. [Bài tham khảo 48](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/48-abstract-class)

### 49. Chọn interface hoặc abstract class

Interface diễn tả vai trò có thể xuất hiện ở nhiều phân cấp. Abstract class phù hợp với cài đặt chung đã biết.

**Thực hành.** Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

### 50. Repository interface

Ứng dụng định nghĩa thao tác lưu và tìm theo nhu cầu. Adapter chọn bộ nhớ, file hoặc database.

**Thực hành.** Dùng một contract test cho fake. Kiểm tra tìm theo mã thiếu và lưu một đơn rồi đọc lại. [Bài tham khảo 50](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/50-repository-interface)

### 51. Dependency injection

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

**Thực hành.** Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

### 52. Interface Segregation

Chia giao diện theo nhu cầu của người gọi. Màn hình chỉ đọc có thể phụ thuộc vào thao tác tìm.

**Thực hành.** Tạo màn hình chỉ nhận OrderReader. Kiểm tra nó có thể dùng một adapter không có khả năng ghi. [Bài tham khảo 52](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/52-interface-segregation)

### 53. Entity và value object

Đơn giữ định danh qua nhiều lần cập nhật. Dòng hàng hoặc địa chỉ gắn với đơn có thể được mô hình hóa theo giá trị.

**Thực hành.** Tạo hai snapshot cùng mã đơn khác trạng thái và hai giá trị giống nội dung. Giải thích phép so sánh đã chọn. [Bài tham khảo 53](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/53-value-object-vs-entity)

### 54. Lỗi miền mang ngữ cảnh

Mã lỗi và dữ liệu có cấu trúc giúp tầng ngoài dịch thông báo ổn định.

**Thực hành.** Trả mã ORDER_NOT_EDITABLE khi thêm dòng sau xác nhận. Kiểm tra mã lỗi và trạng thái cũ. [Bài tham khảo 54](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/54-domain-exception)

### 55. Thực hành tổng hợp hệ đặt hàng

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

**Thực hành.** Chạy rồi mở rộng [dự án Java](05-du-an-dat-hang.md). Thêm một chính sách giảm giá và kiểm tra cả đơn rỗng lẫn thao tác sau xác nhận. [Bài tham khảo 55](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system)
