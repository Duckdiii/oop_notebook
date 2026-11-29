# Vòng đời và ranh giới

[Lộ trình](../../README.md) / [Refactoring và mẫu thiết kế](../README.md) · Bài 71–75

## 71. Aggregate Root

Root quản lý thay đổi các đối tượng con và giữ bất biến của cả cụm. Snapshot giúp bên ngoài đọc mà vẫn giữ quyền kiểm soát tại root.

**Thực hành.** Thử thêm dòng vượt hạn mức. Danh sách và tổng tiền phải giữ nguyên. [Bài tham khảo 71](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/71-aggregate-root)

**Lời giải Java từng bước.**

1. Cho root quản lý danh sách dòng và tổng.
2. Tính tổng dự kiến và kiểm hạn mức trước khi sửa.
3. Thử thêm dòng vượt hạn mức rồi kiểm tra cả danh sách và tổng cũ.

[Mã Java](vi-du-java/Lesson071.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson071.java` từ thư mục gốc.

## 72. Builder cho cấu hình phức tạp

Builder phù hợp khi nhiều tùy chọn làm lời gọi constructor khó đọc. Phải kiểm tra các tổ hợp ở điểm tạo cuối.

**Thực hành.** Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

**Lời giải Java từng bước.**

1. Để builder giữ ngày kết thúc và lịch nhắc tùy chọn.
2. Buộc xác thực tổ hợp ngày ở constructor của giá trị cuối.
3. Tạo gói hợp lệ và thử lịch nhắc sau ngày kết thúc.

[Mã Java](vi-du-java/Lesson072.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson072.java` từ thư mục gốc.

## 73. Bất biến và with-method

final cố định tham chiếu. Giá trị thực sự bất biến còn cần dữ liệu con bất biến hoặc sao chép khi đi qua biên.

**Thực hành.** Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

**Lời giải Java từng bước.**

1. Sao chép danh sách con tại constructor để giữ bất biến.
2. Tạo phiên bản mới qua `withAddress` và giữ các giá trị còn lại.
3. Thay danh sách gốc và kiểm bản cũ, bản mới cùng giữ snapshot.

[Mã Java](vi-du-java/Lesson073.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson073.java` từ thư mục gốc.

## 74. Vòng đời tài nguyên

Đóng tài nguyên cả khi thao tác chính ném lỗi. try-with-resources gắn trách nhiệm đóng với phạm vi sử dụng.

**Thực hành.** Dùng AutoCloseable giả ném lỗi trong quá trình xử lý. Kiểm tra close được gọi đúng một lần. [Bài tham khảo 74](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/74-resource-lifecycle)

**Lời giải Java từng bước.**

1. Dùng `AutoCloseable` cho tài nguyên và `try`-with-resources trong thao tác.
2. Cho thao tác ném lỗi sau khi mở tài nguyên.
3. Kiểm tra lỗi vẫn được báo và `close()` được gọi đúng một lần.

[Mã Java](vi-du-java/Lesson074.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson074.java` từ thư mục gốc.

## 75. Khóa băm và giá trị thay đổi

Thay đổi trường dùng cho hashCode khi object đã ở trong HashMap có thể làm lookup thất bại.

**Thực hành.** Tái hiện với khóa mutable rồi chuyển sang khóa bất biến. Kiểm tra lookup và remove hoạt động. [Bài tham khảo 75](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/75-hash-key-mutation)

**Lời giải Java từng bước.**

1. Tạo khóa mutable có hash thay đổi và dùng nó trong `HashMap`.
2. Sửa khóa sau khi chèn để quan sát việc tìm kiếm thất bại.
3. Thay bằng `record` bất biến và kiểm tra đọc, xóa bằng khóa tương đương.

[Mã Java](vi-du-java/Lesson075.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson075.java` từ thư mục gốc.
