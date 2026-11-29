# Lớp, đối tượng và phương thức

[Lộ trình](../../README.md) / [Nền tảng OOP](../README.md) · Bài 01–05

## 01. Lớp và đối tượng

Lớp định nghĩa dữ liệu và hành vi. Hai đối tượng hình chữ nhật giữ kích thước riêng và dùng chung cách tính diện tích.

**Thực hành.** Tạo hình 2 × 3 và 3 × 4. Kiểm tra diện tích 6 và 12. Thử tạo một hình có cạnh bằng 0. [Bài tham khảo 01](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/01-rectangle)

**Lời giải Java từng bước.**

1. Đặt hai cạnh trong mỗi `Rectangle` và kiểm tra chúng ngay khi tạo.
2. Tính diện tích bằng tích hai cạnh trong `area()`.
3. Tạo hai hình riêng và thử cạnh 0 để kiểm tra bất biến.

[Mã Java](vi-du-java/Lesson001.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson001.java` từ thư mục gốc.

## 02. Constructor và bất biến

Constructor thiết lập bất biến, tức điều kiện mỗi đối tượng hợp lệ luôn thỏa.

**Thực hành.** Viết hồ sơ có mã và điểm trong khoảng 0–10. Chấp nhận hai đầu mút, từ chối điểm ngoài khoảng và mã rỗng. [Bài tham khảo 02](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/02-student-record)

**Lời giải Java từng bước.**

1. Gom mã và điểm vào `Student`.
2. Từ chối mã trống và điểm ngoài đoạn đóng 0–10 trong constructor.
3. Kiểm tra hai đầu mút, điểm vượt giới hạn và mã trắng.

[Mã Java](vi-du-java/Lesson002.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson002.java` từ thư mục gốc.

## 03. Giá trị tính từ dữ liệu gốc

Tính diện tích theo bán kính giúp tránh lưu một trường có thể lệch khi bán kính thay đổi.

**Thực hành.** Dùng Math.PI để tính diện tích. So với kết quả chuẩn bằng sai số và từ chối bán kính vô hạn hoặc không dương. [Bài tham khảo 03](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/03-circle)

**Lời giải Java từng bước.**

1. Lưu bán kính hữu hạn và dương trong `Circle`.
2. Tính diện tích trực tiếp từ bán kính bằng `Math.PI`.
3. Dùng sai số khi so kết quả và thử giá trị không hợp lệ.

[Mã Java](vi-du-java/Lesson003.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson003.java` từ thư mục gốc.

## 04. Đóng gói trạng thái

Trường private giới hạn việc sửa trạng thái vào các hành động đã công bố.

**Thực hành.** Viết bộ đếm có tăng và reset. Hai bộ đếm hoạt động độc lập và reset đưa số đếm về 0. [Bài tham khảo 04](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/04-counter)

**Lời giải Java từng bước.**

1. Giữ `value` riêng tư và công bố `increment`, `reset`, `value`.
2. Tạo hai instance để kiểm tra trạng thái riêng của mỗi bộ đếm.
3. Đặt lại bộ đếm đã tăng và kiểm tra về 0.

[Mã Java](vi-du-java/Lesson004.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson004.java` từ thư mục gốc.

## 05. Phương thức và dữ liệu của instance

Một phương thức có thể trả về lời chào cấu thành từ tên. Phần gọi quyết định hiển thị ở đâu.

**Thực hành.** Tạo hai người và kiểm tra hai lời chào mà không cần đọc console. [Bài tham khảo 05](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/05-person-greeting)

**Lời giải Java từng bước.**

1. Lưu tên trên từng instance `Person`.
2. Trả lời chào dưới dạng chuỗi để người gọi tùy chọn cách hiển thị.
3. So hai chuỗi trả về từ hai instance.

[Mã Java](vi-du-java/Lesson005.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson005.java` từ thư mục gốc.
