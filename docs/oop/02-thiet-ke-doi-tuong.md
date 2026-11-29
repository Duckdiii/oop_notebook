# Thiết kế đối tượng

Học cách bảo vệ bất biến, chọn composition hoặc kế thừa, dùng đa hình và đặt hợp đồng cho người gọi. Một lớp có lớp con vẫn cần xác định hành vi nào được cam kết. Đọc [Abstract Data Types của MIT](../materials/02-mit-abstract-data-types.pdf) và [bài báo về behavioral subtyping](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html).

Ví dụ, với `interface ShippingPolicy { long fee(long weightGrams); }`, caller chỉ cần biết đơn vị, giới hạn đầu vào và cách xử lý lỗi. Hai chính sách có thể tính bằng công thức khác nhau nhưng vẫn phải giữ những cam kết đó.

## Đóng gói

### 26. Hành động nghiệp vụ thay setter

Kho bảo vệ số lượng qua các hành động nhập và xuất. Một setter số lượng bỏ qua lý do nghiệp vụ của thay đổi.

**Thực hành.** Nhập 8, xuất 3 rồi yêu cầu xuất 6. Kiểm tra còn 5 và ghi rõ lỗi. [Bài tham khảo 26](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/26-inventory-item)

**Lời giải Java từng bước.**

1. Giữ tồn kho trong một trường riêng.
2. Chỉ cập nhật qua `receive` và `dispatch`, kiểm tra thiếu hàng trước khi trừ.
3. Sau nhập 8, xuất 3 và thử xuất 6, tồn kho vẫn là 5.

[Mã Java](examples/solutions/Lesson026.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson026.java` từ thư mục gốc.

### 27. Value object và kiểm tra đầu vào

Một kiểu riêng gom chính sách kiểm tra và so sánh. Biểu diễn tương đương phải thống nhất với quy tắc nghiệp vụ.

**Thực hành.** Viết EmailAddress với quy tắc đơn giản và công bố giới hạn. Từ chối thiếu phần trước hoặc sau @. [Bài tham khảo 27](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/27-email-address)

**Lời giải Java từng bước.**

1. Đưa việc kiểm tra vào constructor của `EmailAddress`.
2. Ví dụ chỉ nhận chuỗi có đúng một dấu `@`, hai phần không rỗng và không có khoảng trắng.
3. So hai giá trị cùng nội dung rồi thử thiếu mỗi phần.

[Mã Java](examples/solutions/Lesson027.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson027.java` từ thư mục gốc.

### 28. Defensive copy

List.copyOf tạo snapshot cấu trúc. Phần tử mutable vẫn có thể phải sao chép riêng.

**Thực hành.** Đưa danh sách đầu vào vào roster, sửa danh sách gốc và đối chiếu snapshot trước đó. [Bài tham khảo 28](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/28-defensive-copy)

**Lời giải Java từng bước.**

1. Sao chép cấu trúc danh sách tại biên.
2. Dùng `Member` bất biến để snapshot không chia sẻ phần tử mutable.
3. Sửa thành viên trong danh sách nguồn và thử ghi vào bản đã sao.

[Mã Java](examples/solutions/Lesson028.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson028.java` từ thư mục gốc.

### 29. Thuộc tính tính toán

Giá trị tính được từ bản ghi nguồn có thể tính khi đọc để tránh đồng bộ hai bộ dữ liệu.

**Thực hành.** Lưu số phút từng ca. Sửa một ca và kiểm tra tổng được tính lại đúng. [Bài tham khảo 29](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/29-computed-property)

**Lời giải Java từng bước.**

1. Lưu thời lượng mỗi ca theo mã ca.
2. Tính tổng từ các giá trị hiện có khi đọc.
3. Sửa một ca và kiểm tra tổng phản ánh thay đổi.

[Mã Java](examples/solutions/Lesson029.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson029.java` từ thư mục gốc.

### 30. Bảo vệ dữ liệu nhạy cảm

Đóng gói cả cách hiển thị. toString và DTO phục vụ log cần chủ động bỏ giá trị nhạy cảm.

**Thực hành.** Tạo credential có dữ liệu giả và kiểm tra chuỗi debug chỉ chứa mã định danh. [Bài tham khảo 30](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/30-secret-field)

**Lời giải Java từng bước.**

1. Giữ giá trị nhạy cảm trong trường riêng của `Credential`.
2. Tự viết `toString()` chỉ nêu mã và tạo đối tượng log chỉ mang mã.
3. Dùng dữ liệu giả rồi kiểm tra cả hai chuỗi đều bỏ giá trị nhạy cảm.

[Mã Java](examples/solutions/Lesson030.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson030.java` từ thư mục gốc.

### 31. Bất biến nhiều trường

Khoảng thời gian yêu cầu start nhỏ hơn end. Kiểm tra cả cặp trong một thao tác.

**Thực hành.** Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

**Lời giải Java từng bước.**

1. Kiểm tra `start < end` cùng lúc khi tạo khoảng.
2. Quy ước đầu phải mở và so start của mỗi khoảng với end của khoảng kia.
3. Kiểm tra chạm biên, chồng lấn và khoảng rỗng.

[Mã Java](examples/solutions/Lesson031.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson031.java` từ thư mục gốc.

### 32. Máy trạng thái của đơn

Liệt kê các lệnh hợp lệ theo trạng thái. Báo lỗi trước khi sửa bất kỳ dữ liệu nào.

**Thực hành.** Kiểm tra xác nhận rồi giao, giao từ nháp, và xác nhận lại sau khi hủy. [Bài tham khảo 32](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/32-order-state-machine)

**Lời giải Java từng bước.**

1. Định nghĩa trạng thái bằng enum và hành động bằng phương thức riêng.
2. Mỗi hành động kiểm tra trạng thái nguồn trước khi ghi trạng thái đích.
3. Thử giao từ nháp, giao sau xác nhận và xác nhận sau hủy.

[Mã Java](examples/solutions/Lesson032.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson032.java` từ thư mục gốc.

## Kế thừa và composition

### 33. Phân cấp kiểu

Lớp trừu tượng có thể định nghĩa hợp đồng diện tích. Phần gọi duyệt một danh sách hình mà không đọc kiểu cụ thể.

**Thực hành.** Viết hình tròn và chữ nhật. Tính tổng diện tích qua List<Shape>. [Bài tham khảo 33](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/33-shape-hierarchy)

**Lời giải Java từng bước.**

1. Khai báo `Shape.area()` làm hợp đồng chung.
2. Cho `Circle` và `Rectangle` triển khai công thức riêng.
3. Duyệt `List<Shape>` và so tổng với giá trị tính tay.

[Mã Java](examples/solutions/Lesson033.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson033.java` từ thư mục gốc.

### 34. Constructor lớp cha

super truyền dữ liệu chung cho nơi sở hữu bất biến. Tránh gọi hook có thể override trong constructor.

**Thực hành.** Tạo hai loại nhân viên. Cả hai đều từ chối cùng một mã rỗng. [Bài tham khảo 34](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/34-super-constructor)

**Lời giải Java từng bước.**

1. Đặt kiểm tra mã chung trong constructor lớp cha.
2. Hai constructor lớp con chuyển mã vào `super`.
3. Dựng hai loại hợp lệ rồi thử mã trống trên cả hai.

[Mã Java](examples/solutions/Lesson034.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson034.java` từ thư mục gốc.

### 35. Override và overload

Override thay triển khai của cùng chữ ký. Overload thêm chữ ký và Java chọn theo kiểu tĩnh của đối số.

**Thực hành.** Thử annotation @Override trên phương thức sai chữ ký, sửa lại và kiểm tra lời gọi qua kiểu cha. [Bài tham khảo 35](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/35-override-vs-overload)

**Lời giải Java từng bước.**

1. Override `describe(Object)` với đúng chữ ký và annotation `@Override`.
2. Thêm overload `describe(String)` trên lớp con.
3. Dùng biến kiểu cha và kiểu con để phân biệt lựa chọn chữ ký với dispatch lúc chạy.

[Mã Java](examples/solutions/Lesson035.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson035.java` từ thư mục gốc.

### 36. Template Method

Lớp cha giữ thứ tự các bước cố định. Lớp con cung cấp phần phụ thuộc định dạng.

**Thực hành.** Viết quy trình đọc, kiểm tra, nhập với hai nguồn. Đầu vào lỗi phải dừng trước bước lưu. [Bài tham khảo 36](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/36-template-method)

**Lời giải Java từng bước.**

1. Đặt thứ tự đọc, xác thực, lưu trong `importRow()` cuối cùng.
2. Mỗi adapter con cung cấp bước đọc theo định dạng.
3. Cho hai dòng hợp lệ đi qua và kiểm tra dòng lỗi không được lưu.

[Mã Java](examples/solutions/Lesson036.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson036.java` từ thư mục gốc.

### 37. Hành vi chung của tài khoản

Một thao tác chung có thể gọi chính sách phí. Hạn mức phải xét cả số rút và phí.

**Thực hành.** Số dư 100, phí 5, thử rút 98 rồi 95. Lần đầu bị từ chối, lần hai còn 0. [Bài tham khảo 37](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/37-account-types)

**Lời giải Java từng bước.**

1. Tiêm công thức phí vào tài khoản qua constructor.
2. Tính tổng cần trừ gồm số rút và phí trước khi so số dư.
3. Thử rút 98 rồi 95 từ số dư 100 với phí 5.

[Mã Java](examples/solutions/Lesson037.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson037.java` từ thư mục gốc.

### 38. Phạm vi truy cập

public dành cho hợp đồng công khai. protected tạo điểm phụ thuộc cho lớp con. private giữ phần cài đặt có thể đổi.

**Thực hành.** Giữ số dư private, cung cấp phương thức kiểm tra hạn mức cho lớp con và giữ phép cập nhật bên trong lớp sở hữu. [Bài tham khảo 38](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/38-access-levels)

**Lời giải Java từng bước.**

1. Giữ `balance` private trong lớp cha.
2. Cung cấp `canCover()` protected và giữ thay đổi tiền trong `withdraw()`.
3. Lớp con kiểm tra khoảng dự phòng qua API có sẵn.

[Mã Java](examples/solutions/Lesson038.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson038.java` từ thư mục gốc.

### 39. Ưu tiên composition khi chỉ tái sử dụng

Stack bọc một Deque để công bố push/pop mà không lộ thao tác chèn tùy ý.

**Thực hành.** Viết API stack nhỏ, kiểm tra LIFO và quy tắc pop khi rỗng. [Bài tham khảo 39](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/39-composition-over-inheritance)

**Lời giải Java từng bước.**

1. Giữ `Deque` bên trong `Stack`.
2. Chỉ cho gọi `push` và `pop` để bảo vệ thứ tự LIFO.
3. Lấy hai phần tử theo thứ tự ngược và thử lấy từ stack rỗng.

[Mã Java](examples/solutions/Lesson039.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson039.java` từ thư mục gốc.

## Đa hình và hợp đồng

### 40. Interface cho thanh toán

Checkout nhận hợp đồng thanh toán. Triển khai cụ thể ánh xạ kết quả của từng nhà cung cấp về kết quả thống nhất.

**Thực hành.** Thêm cổng thanh toán giả. Kiểm tra checkout không phụ thuộc tên nhà cung cấp. [Bài tham khảo 40](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/40-payment-method)

**Lời giải Java từng bước.**

1. Định nghĩa `PaymentGateway` trả trạng thái thanh toán.
2. Cho checkout chuyển số tiền qua interface.
3. Thay lần lượt cổng giả chấp nhận và cổng giả từ chối để kiểm hợp đồng.

[Mã Java](examples/solutions/Lesson040.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson040.java` từ thư mục gốc.

### 41. Strategy cho vận chuyển

Chiến lược biểu diễn thuật toán có thể thay tại lúc cấu hình hoặc chạy.

**Thực hành.** Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

**Lời giải Java từng bước.**

1. Định nghĩa hợp đồng `ShippingPolicy` theo gam.
2. Lắp chính sách thường hoặc nhanh vào `quote`.
3. Dùng cùng khối lượng và xác nhận hai kết quả đúng.

[Mã Java](examples/solutions/Lesson041.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson041.java` từ thư mục gốc.

### 42. Adapter cho xuất báo cáo

Bên gọi làm việc với một giao diện xuất. Mỗi định dạng tự chịu trách nhiệm về quy tắc escape.

**Thực hành.** Dùng dữ liệu có dấu phẩy, ngoặc kép và xuống dòng. Round-trip ít nhất một định dạng. [Bài tham khảo 42](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/42-report-exporter)

**Lời giải Java từng bước.**

1. Dùng chung `Exporter` cho các adapter xuất một ô văn bản.
2. CSV bọc ô và nhân đôi dấu ngoặc kép; định dạng Base64 chuyển từng byte UTF-8 sang ASCII.
3. Dùng dữ liệu có dấu phẩy, ngoặc kép, xuống dòng và kiểm tra giải mã một định dạng.

[Mã Java](examples/solutions/Lesson042.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson042.java` từ thư mục gốc.

### 43. Hợp đồng lỗi và dự phòng

Kết quả cần giúp caller phân biệt lỗi tạm thời với dữ liệu sai. Gửi dự phòng chỉ khi chính sách cho phép.

**Thực hành.** Mô phỏng timeout và địa chỉ không hợp lệ. Chỉ timeout kích hoạt kênh dự phòng. [Bài tham khảo 43](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/43-notification-channel)

**Lời giải Java từng bước.**

1. Biểu diễn gửi thành công, timeout và địa chỉ sai bằng enum.
2. Chỉ gọi kênh dự phòng khi kênh chính trả timeout.
3. Dùng bộ đếm để xác nhận địa chỉ sai không gọi kênh dự phòng.

[Mã Java](examples/solutions/Lesson043.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson043.java` từ thư mục gốc.

### 44. Liskov Substitution

Một subtype phải giữ cam kết hành vi của kiểu cha. Setter chiều rộng độc lập sẽ xung đột với bất biến của hình vuông.

**Thực hành.** Viết test hợp đồng đổi một cạnh. Thử cả hai hình rồi rút hợp đồng chỉ đọc ra kiểu chung. [Bài tham khảo 44](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/44-liskov-substitution)

**Lời giải Java từng bước.**

1. Viết một test hợp đồng yêu cầu đổi chiều rộng nhưng giữ chiều cao.
2. Cho hình vuông có hai cạnh đồng bộ đi qua test và quan sát vi phạm.
3. Dùng hợp đồng chỉ đọc `Shape` để chia sẻ hành vi về diện tích.

[Mã Java](examples/solutions/Lesson044.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson044.java` từ thư mục gốc.

### 45. equals và hashCode

Hai đối tượng bằng nhau phải có cùng hash code. Tập hợp băm dùng cả hai để tìm giá trị.

**Thực hành.** Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

**Lời giải Java từng bước.**

1. Chọn mã làm khóa logic cho `ProductKey`.
2. Triển khai `hashCode()` từ cùng trường mà `equals()` so sánh.
3. Ghi vào map bằng một instance và đọc bằng instance khác cùng mã.

[Mã Java](examples/solutions/Lesson045.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson045.java` từ thư mục gốc.

### 46. Comparable và Comparator

Comparable đặt thứ tự mặc định. Comparator diễn tả thứ tự theo từng màn hình hay use case.

**Thực hành.** Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

**Lời giải Java từng bước.**

1. Định nghĩa thứ tự mặc định theo mã bằng `Comparable`, dùng điểm để phân biệt hai giá trị cùng mã.
2. Tạo comparator riêng khi cần thứ tự theo điểm.
3. Dùng hai đầu mút kiểu int để xác nhận phép so sánh không dựa vào phép trừ.

[Mã Java](examples/solutions/Lesson046.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson046.java` từ thư mục gốc.

### 47. Đa hình trong kiểm tra dữ liệu

Mỗi quy tắc có thể trả lỗi có mã, rồi lớp điều phối kết hợp các kết quả theo thứ tự công bố.

**Thực hành.** Kiểm tra đơn trống và dòng hàng lỗi cùng lúc. Quy định rõ dừng ở lỗi đầu hay trả cả hai. [Bài tham khảo 47](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/47-polymorphic-validation)

**Lời giải Java từng bước.**

1. Dùng mỗi `Rule` để kiểm một điều kiện và trả mã lỗi có thể vắng mặt.
2. Kết hợp tất cả theo thứ tự đăng ký thay vì dừng ở lỗi đầu.
3. Kiểm tra một đơn trống đồng thời có dòng lỗi và một đơn hợp lệ.

[Mã Java](examples/solutions/Lesson047.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson047.java` từ thư mục gốc.

## Trừu tượng và lắp ghép

### 48. Lớp trừu tượng

Dùng lớp trừu tượng khi các subtype cùng chia sẻ trạng thái, bất biến hoặc quy trình ổn định.

**Thực hành.** Viết hai gói dịch vụ cùng kiểm tra thời hạn, nhưng tính giá khác nhau. [Bài tham khảo 48](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/48-abstract-class)

**Lời giải Java từng bước.**

1. Đưa kiểm tra hạn gói vào lớp trừu tượng `Plan`.
2. Mỗi lớp con cài đặt `monthlyPrice()` theo mức giá của mình.
3. Cùng một ngày hết hạn được đánh giá giống nhau ở cả hai gói.

[Mã Java](examples/solutions/Lesson048.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson048.java` từ thư mục gốc.

### 49. Chọn interface hoặc abstract class

Interface diễn tả vai trò có thể xuất hiện ở nhiều phân cấp. Abstract class phù hợp với cài đặt chung đã biết.

**Thực hành.** Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

**Lời giải Java từng bước.**

1. Định nghĩa vai trò `Exportable` cho tài liệu và ảnh.
2. Đặt việc bọc kết quả HTML trong lớp cơ sở có cài đặt chung.
3. Gọi qua interface và kiểm tra đúng payload của hai loại.

[Mã Java](examples/solutions/Lesson049.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson049.java` từ thư mục gốc.

### 50. Repository interface

Ứng dụng định nghĩa thao tác lưu và tìm theo nhu cầu. Adapter chọn bộ nhớ, file hoặc database.

**Thực hành.** Dùng một contract test cho fake. Kiểm tra tìm theo mã thiếu và lưu một đơn rồi đọc lại. [Bài tham khảo 50](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/50-repository-interface)

**Lời giải Java từng bước.**

1. Định nghĩa hợp đồng tìm và lưu theo nhu cầu ứng dụng.
2. Viết `MemoryRepository` bằng map và trả `Optional` cho trường hợp thiếu.
3. Chạy cùng hàm kiểm hợp đồng với adapter bộ nhớ.

[Mã Java](examples/solutions/Lesson050.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson050.java` từ thư mục gốc.

### 51. Dependency injection

Constructor nhận Clock, repository hoặc bộ sinh mã. Composition root kết nối phiên bản thật.

**Thực hành.** Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

**Lời giải Java từng bước.**

1. Nhận `Clock` và bộ sinh mã qua constructor.
2. Dùng timezone từ `Clock` khi xác định ngày đặt.
3. Tiêm hai clock cùng instant nhưng khác múi giờ để kiểm tra ngày khác.

[Mã Java](examples/solutions/Lesson051.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson051.java` từ thư mục gốc.

### 52. Interface Segregation

Chia giao diện theo nhu cầu của người gọi. Màn hình chỉ đọc có thể phụ thuộc vào thao tác tìm.

**Thực hành.** Tạo màn hình chỉ nhận OrderReader. Kiểm tra nó có thể dùng một adapter không có khả năng ghi. [Bài tham khảo 52](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/52-interface-segregation)

**Lời giải Java từng bước.**

1. Tách `OrderReader` và `OrderWriter` theo nhu cầu của caller.
2. Cho màn hình nhận `OrderReader` và định nghĩa cách hiển thị khi thiếu.
3. Lắp lambda chỉ đọc và chạy hai trường hợp tìm thấy và không thấy.

[Mã Java](examples/solutions/Lesson052.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson052.java` từ thư mục gốc.

### 53. Entity và value object

Đơn giữ định danh qua nhiều lần cập nhật. Dòng hàng hoặc địa chỉ gắn với đơn có thể được mô hình hóa theo giá trị.

**Thực hành.** Tạo hai snapshot cùng mã đơn khác trạng thái và hai giá trị giống nội dung. Giải thích phép so sánh đã chọn. [Bài tham khảo 53](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/53-value-object-vs-entity)

**Lời giải Java từng bước.**

1. Cho snapshot đơn giữ mã và trạng thái, với phép so định danh riêng.
2. Dùng `record` cho địa chỉ để so theo thành phần.
3. So hai snapshot khác trạng thái của cùng đơn và hai bản địa chỉ độc lập.

[Mã Java](examples/solutions/Lesson053.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson053.java` từ thư mục gốc.

### 54. Lỗi miền mang ngữ cảnh

Mã lỗi và dữ liệu có cấu trúc giúp tầng ngoài dịch thông báo ổn định.

**Thực hành.** Trả mã ORDER_NOT_EDITABLE khi thêm dòng sau xác nhận. Kiểm tra mã lỗi và trạng thái cũ. [Bài tham khảo 54](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/54-domain-exception)

**Lời giải Java từng bước.**

1. Tạo lỗi miền mang mã ổn định và mã đơn.
2. Trước khi thêm dòng, kiểm tra đơn đã xác nhận chưa.
3. Bắt lỗi để kiểm mã và xác nhận số dòng cũ được giữ.

[Mã Java](examples/solutions/Lesson054.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson054.java` từ thư mục gốc.

### 55. Thực hành tổng hợp hệ đặt hàng

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

**Thực hành.** Chạy rồi mở rộng [dự án Java](05-du-an-dat-hang.md). Thêm một chính sách giảm giá và kiểm tra cả đơn rỗng lẫn thao tác sau xác nhận. [Bài tham khảo 55](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system)

**Lời giải Java từng bước.**

1. Tạo đơn nháp và thêm từng dòng qua hành động có kiểm tra số tiền.
2. Tiêm policy tính giá, repository và đồng hồ vào dịch vụ, rồi xác nhận và lưu snapshot.
3. Kiểm tra giảm giá, ngày đặt, đơn rỗng và việc khóa chỉnh sửa sau xác nhận.

[Mã Java](examples/solutions/Lesson055.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson055.java` từ thư mục gốc.
