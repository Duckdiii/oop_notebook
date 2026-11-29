# 73. Bất biến và with-method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

final cố định tham chiếu. Giá trị thực sự bất biến còn cần dữ liệu con bất biến hoặc sao chép khi đi qua biên.

## Mục tiêu học

Dùng withAddress tạo bản mới, giữ các trường còn lại và kiểm hai snapshot không bị thay đổi từ bên ngoài.

## Tình huống thực tế

Kho tạo phương án giao sang địa chỉ khác để báo phí, trong khi vẫn cần xem cấu hình giao hiện tại.

## Thực hành

Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

## Lời giải Java từng bước

1. Sao chép danh sách con tại constructor để giữ bất biến.
2. Tạo phiên bản mới qua `withAddress` và giữ các giá trị còn lại.
3. Thay danh sách gốc và kiểm bản cũ, bản mới cùng giữ snapshot.

[Mã Java](vi-du-java/Lesson073.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson073.java` từ thư mục gốc.

## Lỗi thường gặp

Tưởng final làm bất biến cả danh sách bên trong sẽ để người giữ danh sách gốc sửa hai phiên bản. Sao chép cấu trúc và chỉ chia sẻ phần tử bất biến.

---

[Bài trước · 72. Builder cho cấu hình phức tạp](72-builder-cho-cau-hinh-phuc-tap.md) · [Bài tiếp · 74. Vòng đời tài nguyên](74-vong-doi-tai-nguyen.md)
