# Các điểm mở rộng có kiểm soát

[Lộ trình](../../README.md) / [Refactoring và mẫu thiết kế](../README.md) · Bài 61–65

## 61. Open–Closed Principle

Tách điểm biến thiên lặp lại thành một hợp đồng. Nếu thay đổi chạm chính sách chung, chính hợp đồng vẫn có thể cần đổi.

**Thực hành.** Thêm loại phí thứ ba và đếm tệp cần sửa. Kiểm tra hai loại cũ giữ kết quả. [Bài tham khảo 61](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/61-open-closed)

**Lời giải Java từng bước.**

1. Đặt công thức phí sau `FeePolicy`.
2. Để `quote` kiểm tra đầu vào và chuyển việc tính sang policy.
3. Thêm loại miễn phí chỉ bằng policy mới và thử lại hai loại cũ.

[Mã Java](vi-du-java/Lesson061.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson061.java` từ thư mục gốc.

## 62. Handler registry

Map khóa tới handler giúp nơi chọn hành vi không biết toàn bộ cài đặt. Lúc lắp ghép cần phát hiện khóa trùng và thiếu.

**Thực hành.** Đăng ký một loại báo cáo mới. Thử mã lạ và hai handler trùng mã. [Bài tham khảo 62](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/62-handler-registry)

**Lời giải Java từng bước.**

1. Dựng registry từ khóa handler và phát hiện trùng khi đăng ký.
2. Tra theo khóa khi xử lý và báo lỗi rõ nếu khóa lạ.
3. Đăng ký hai loại báo cáo rồi thử lỗi trùng và lỗi thiếu.

[Mã Java](vi-du-java/Lesson062.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson062.java` từ thư mục gốc.

## 63. Decorator

Decorator chuyển tiếp hợp đồng rồi bổ sung hành vi. Thứ tự ghép có thể đổi kết quả vì hai lớp thực hiện việc khác nhau.

**Thực hành.** Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

**Lời giải Java từng bước.**

1. Cài hai decorator tuân cùng hợp đồng: cache và đo số lượt gọi.
2. Lắp bộ đo ngoài cache rồi đảo thứ tự lắp.
3. Gọi cùng khóa hai lần và kiểm tra bộ đo lần lượt thấy hai lượt và một lượt.

[Mã Java](vi-du-java/Lesson063.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson063.java` từ thư mục gốc.

## 64. Null Object

Một triển khai trung tính hữu ích khi hành vi trống là hợp lệ. Dữ liệu bắt buộc bị thiếu cần được báo rõ.

**Thực hành.** Dùng logger trống trong test. Vẫn báo lỗi nếu thiếu phương thức giao hàng bắt buộc. [Bài tham khảo 64](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/64-null-object)

**Lời giải Java từng bước.**

1. Cho logger có triển khai trung tính để caller vẫn gọi được một cách thống nhất.
2. Giữ phương thức giao hàng là dữ liệu bắt buộc trong constructor.
3. Thử logger trống và kiểm tra constructor vẫn báo khi thiếu phương thức giao.

[Mã Java](vi-du-java/Lesson064.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson064.java` từ thư mục gốc.

## 65. Factory Method

Trong mẫu GoF, lớp cha giao việc chọn kiểu sản phẩm cho hook mà subtype có thể cài đặt. Static factory có tên là một kỹ thuật khởi tạo riêng.

**Thực hành.** Viết một quy trình dùng cùng hợp đồng Document. Lớp con chọn trình đọc JSON hoặc CSV. [Bài tham khảo 65](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/65-factory-method)

**Lời giải Java từng bước.**

1. Để `Importer` giữ luồng gọi `createReader()` rồi đọc dữ liệu.
2. Mỗi subclass override factory method để chọn loại reader.
3. Chạy cùng thao tác import trên dạng CSV đơn giản và dòng văn bản.

[Mã Java](vi-du-java/Lesson065.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson065.java` từ thư mục gốc.
