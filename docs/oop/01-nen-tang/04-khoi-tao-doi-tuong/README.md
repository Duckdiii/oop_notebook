# Mô hình và cách khởi tạo

[Lộ trình](../../README.md) / [Nền tảng OOP](../README.md) · Bài 21–25

## 21. Địa chỉ như một giá trị

Địa chỉ giao của đơn thường là snapshot. Khi hồ sơ thay đổi, đơn cũ cần giữ dữ liệu tại lúc đặt.

**Thực hành.** Đặt đơn, đổi địa chỉ hồ sơ và kiểm tra đơn vẫn giữ địa chỉ trước đó. [Bài tham khảo 21](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/21-customer-address)

**Lời giải Java từng bước.**

1. Biểu diễn địa chỉ bằng một giá trị bất biến.
2. Khi tạo đơn, lưu địa chỉ hiện tại của hồ sơ.
3. Đổi địa chỉ trên hồ sơ và kiểm tra địa chỉ trên đơn cũ.

[Mã Java](vi-du-java/Lesson021.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson021.java` từ thư mục gốc.

## 22. Comparator và tiêu chí hòa

Thứ tự phụ giúp xếp hạng tất định khi điểm bằng nhau.

**Thực hành.** Sắp điểm giảm dần rồi mã tăng dần. Đảo input và kiểm tra thứ tự không đổi. [Bài tham khảo 22](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/22-leaderboard)

**Lời giải Java từng bước.**

1. Tạo comparator xếp theo điểm giảm dần.
2. Nối quy tắc phụ theo mã tăng dần bằng `thenComparing`.
3. Chạy với cùng học viên theo hai thứ tự đầu vào.

[Mã Java](vi-du-java/Lesson022.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson022.java` từ thư mục gốc.

## 23. Hàm static

Biến đổi thuần có thể là phương thức static. Đối tượng có ích nếu các lời gọi cần cấu hình dùng chung.

**Thực hành.** Chuẩn hóa khoảng trắng. Kiểm tra chuỗi rỗng và việc áp dụng hai lần. [Bài tham khảo 23](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/23-text-utils)

**Lời giải Java từng bước.**

1. Định nghĩa thao tác thuần chuẩn hóa khoảng trắng bằng hàm `static`.
2. Thay mỗi dãy khoảng trắng thành một dấu cách rồi bỏ khoảng trắng hai đầu.
3. Kiểm tra chuỗi rỗng và tính ổn định khi chạy hai lần.

[Mã Java](vi-du-java/Lesson023.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson023.java` từ thư mục gốc.

## 24. Builder

Builder làm rõ các tùy chọn khi gọi. Bản kết quả chỉ được tạo sau khi đủ đầu vào bắt buộc.

**Thực hành.** Xây cấu hình có CPU và RAM bắt buộc. Thiếu CPU bị từ chối, sửa builder sau đó không đổi cấu hình đã tạo. [Bài tham khảo 24](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/24-computer-builder)

**Lời giải Java từng bước.**

1. Đưa các tùy chọn vào `Builder` qua phương thức có tên rõ nghĩa.
2. Dồn kiểm tra CPU và RAM vào constructor của `Computer` và gọi khi `build()`.
3. Đổi builder sau khi build và kiểm tra cấu hình cũ giữ nguyên.

[Mã Java](vi-du-java/Lesson024.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson024.java` từ thư mục gốc.

## 25. Registry

Một registry dùng chung các giá trị bất biến theo mã. Với tập mã đóng, dùng map cố định hoặc enum.

**Thực hành.** Tra VND hai lần, thử mã lạ và kiểm tra quy tắc chuẩn hóa mã. [Bài tham khảo 25](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/25-currency-registry)

**Lời giải Java từng bước.**

1. Dùng enum để cố định tập giá trị tiền tệ dùng chung.
2. Chuẩn hóa mã với `Locale.ROOT` trước khi tra.
3. Kiểm tra cùng mã trả cùng instance và mã ngoài danh sách bị từ chối.

[Mã Java](vi-du-java/Lesson025.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson025.java` từ thư mục gốc.
