# Lỗi ở biên và refactor ứng dụng

[Lộ trình](../../README.md) / [Refactoring và mẫu thiết kế](../README.md) · Bài 76–80

## 76. Fail fast và đầu vào tương thích

Từ chối sớm khi thiếu dữ liệu bắt buộc. Với hợp đồng phiên bản có mở rộng, client có thể bỏ qua trường tùy chọn chưa biết.

**Thực hành.** Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

**Lời giải Java từng bước.**

1. Đọc đúng trường bắt buộc và kiểm cả kiểu lẫn giá trị.
2. Bỏ qua trường mới khi màn hình chưa sử dụng nó.
3. Thử DTO có trường mở rộng, thiếu ID và ID sai kiểu.

[Mã Java](vi-du-java/Lesson076.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson076.java` từ thư mục gốc.

## 77. Result và exception

Result có kiểu phù hợp với kết quả nghiệp vụ thường gặp. Exception truyền lỗi kỹ thuật bất thường tới tầng có cách phục hồi.

**Thực hành.** Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

**Lời giải Java từng bước.**

1. Diễn tả hết chỗ bằng kết quả nghiệp vụ mà người gọi có thể dự đoán.
2. Để lỗi đọc từ hạ tầng truyền tới tầng có thể khôi phục.
3. Chạy tình huống còn chỗ, hết chỗ và adapter bị lỗi.

[Mã Java](vi-du-java/Lesson077.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson077.java` từ thư mục gốc.

## 78. Ánh xạ DTO

Adapter dịch dữ liệu của đối tác sang kiểu của miền. Miền có thể dùng mã lỗi và kiểu ngày độc lập.

**Thực hành.** Ánh xạ hai phiên bản định dạng ngày. Cùng dữ liệu hợp lệ tạo cùng giá trị miền. [Bài tham khảo 78](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/78-dto-mapping)

**Lời giải Java từng bước.**

1. Đặt tên kiểu DTO theo đối tác và giữ `LocalDate` trong miền.
2. Chọn parser theo phiên bản trước khi tạo giá trị miền.
3. Dùng hai biểu diễn cho cùng ngày và thử một ngày không tồn tại.

[Mã Java](vi-du-java/Lesson078.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson078.java` từ thư mục gốc.

## 79. Tiến hóa hợp đồng

Đổi mặc định, nullability hoặc quy tắc trạng thái có thể phá client dù mã vẫn biên dịch.

**Thực hành.** Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

**Lời giải Java từng bước.**

1. Chốt fixture request cũ chứa ID và cách phản hồi cũ.
2. Đọc thêm trường tùy chọn với mặc định tương thích.
3. Kiểm tra request cũ, request mới có mặc định và request chủ động thay đổi tùy chọn.

[Mã Java](vi-du-java/Lesson079.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson079.java` từ thư mục gốc.

## 80. Refactor một lớp ôm nhiều việc

Chốt hành vi trước, tách từng nhóm công việc, rồi đo lại bằng cùng phép đo.

**Thực hành.** Dùng [dự án đặt hàng](../../05-du-an-dat-hang/README.md) để thử thêm adapter hoặc policy. Ghi trước và sau số phép gọi I/O cần cho test tính tiền. [Bài tham khảo 80](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/80-capstone-refactor)

**Lời giải Java từng bước.**

1. Ghi lại kết quả của lớp ôm tính giá, lưu đơn và thông báo.
2. Tách `price()` thành phép tính thuần rồi giữ orchestration trong dịch vụ.
3. Chạy lại checkout và dùng bộ đếm để so I/O của riêng phép tính trước và sau.

[Mã Java](vi-du-java/Lesson080.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson080.java` từ thư mục gốc.
