# Đa hình và hợp đồng

[Lộ trình](../../README.md) / [Thiết kế đối tượng](../README.md) · Bài 40–47

## 40. Interface cho thanh toán

Checkout nhận hợp đồng thanh toán. Triển khai cụ thể ánh xạ kết quả của từng nhà cung cấp về kết quả thống nhất.

**Thực hành.** Thêm cổng thanh toán giả. Kiểm tra checkout không phụ thuộc tên nhà cung cấp. [Bài tham khảo 40](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/40-payment-method)

**Lời giải Java từng bước.**

1. Định nghĩa `PaymentGateway` trả trạng thái thanh toán.
2. Cho checkout chuyển số tiền qua interface.
3. Thay lần lượt cổng giả chấp nhận và cổng giả từ chối để kiểm hợp đồng.

[Mã Java](vi-du-java/Lesson040.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson040.java` từ thư mục gốc.

## 41. Strategy cho vận chuyển

Chiến lược biểu diễn thuật toán có thể thay tại lúc cấu hình hoặc chạy.

**Thực hành.** Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

**Lời giải Java từng bước.**

1. Định nghĩa hợp đồng `ShippingPolicy` theo gam.
2. Lắp chính sách thường hoặc nhanh vào `quote`.
3. Dùng cùng khối lượng và xác nhận hai kết quả đúng.

[Mã Java](vi-du-java/Lesson041.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson041.java` từ thư mục gốc.

## 42. Adapter cho xuất báo cáo

Bên gọi làm việc với một giao diện xuất. Mỗi định dạng tự chịu trách nhiệm về quy tắc escape.

**Thực hành.** Dùng dữ liệu có dấu phẩy, ngoặc kép và xuống dòng. Round-trip ít nhất một định dạng. [Bài tham khảo 42](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/42-report-exporter)

**Lời giải Java từng bước.**

1. Dùng chung `Exporter` cho các adapter xuất một ô văn bản.
2. CSV bọc ô và nhân đôi dấu ngoặc kép; định dạng Base64 chuyển từng byte UTF-8 sang ASCII.
3. Dùng dữ liệu có dấu phẩy, ngoặc kép, xuống dòng và kiểm tra giải mã một định dạng.

[Mã Java](vi-du-java/Lesson042.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson042.java` từ thư mục gốc.

## 43. Hợp đồng lỗi và dự phòng

Kết quả cần giúp caller phân biệt lỗi tạm thời với dữ liệu sai. Gửi dự phòng chỉ khi chính sách cho phép.

**Thực hành.** Mô phỏng timeout và địa chỉ không hợp lệ. Chỉ timeout kích hoạt kênh dự phòng. [Bài tham khảo 43](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/43-notification-channel)

**Lời giải Java từng bước.**

1. Biểu diễn gửi thành công, timeout và địa chỉ sai bằng enum.
2. Chỉ gọi kênh dự phòng khi kênh chính trả timeout.
3. Dùng bộ đếm để xác nhận địa chỉ sai không gọi kênh dự phòng.

[Mã Java](vi-du-java/Lesson043.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson043.java` từ thư mục gốc.

## 44. Liskov Substitution

Một subtype phải giữ cam kết hành vi của kiểu cha. Setter chiều rộng độc lập sẽ xung đột với bất biến của hình vuông.

**Thực hành.** Viết test hợp đồng đổi một cạnh. Thử cả hai hình rồi rút hợp đồng chỉ đọc ra kiểu chung. [Bài tham khảo 44](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/44-liskov-substitution)

**Lời giải Java từng bước.**

1. Viết một test hợp đồng yêu cầu đổi chiều rộng nhưng giữ chiều cao.
2. Cho hình vuông có hai cạnh đồng bộ đi qua test và quan sát vi phạm.
3. Dùng hợp đồng chỉ đọc `Shape` để chia sẻ hành vi về diện tích.

[Mã Java](vi-du-java/Lesson044.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson044.java` từ thư mục gốc.

## 45. equals và hashCode

Hai đối tượng bằng nhau phải có cùng hash code. Tập hợp băm dùng cả hai để tìm giá trị.

**Thực hành.** Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

**Lời giải Java từng bước.**

1. Chọn mã làm khóa logic cho `ProductKey`.
2. Triển khai `hashCode()` từ cùng trường mà `equals()` so sánh.
3. Ghi vào map bằng một instance và đọc bằng instance khác cùng mã.

[Mã Java](vi-du-java/Lesson045.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson045.java` từ thư mục gốc.

## 46. Comparable và Comparator

Comparable đặt thứ tự mặc định. Comparator diễn tả thứ tự theo từng màn hình hay use case.

**Thực hành.** Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

**Lời giải Java từng bước.**

1. Định nghĩa thứ tự mặc định theo mã bằng `Comparable`, dùng điểm để phân biệt hai giá trị cùng mã.
2. Tạo comparator riêng khi cần thứ tự theo điểm.
3. Dùng hai đầu mút kiểu int để xác nhận phép so sánh không dựa vào phép trừ.

[Mã Java](vi-du-java/Lesson046.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson046.java` từ thư mục gốc.

## 47. Đa hình trong kiểm tra dữ liệu

Mỗi quy tắc có thể trả lỗi có mã, rồi lớp điều phối kết hợp các kết quả theo thứ tự công bố.

**Thực hành.** Kiểm tra đơn trống và dòng hàng lỗi cùng lúc. Quy định rõ dừng ở lỗi đầu hay trả cả hai. [Bài tham khảo 47](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/47-polymorphic-validation)

**Lời giải Java từng bước.**

1. Dùng mỗi `Rule` để kiểm một điều kiện và trả mã lỗi có thể vắng mặt.
2. Kết hợp tất cả theo thứ tự đăng ký thay vì dừng ở lỗi đầu.
3. Kiểm tra một đơn trống đồng thời có dòng lỗi và một đơn hợp lệ.

[Mã Java](vi-du-java/Lesson047.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson047.java` từ thư mục gốc.
