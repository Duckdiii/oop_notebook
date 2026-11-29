# 79. Tiến hóa hợp đồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đổi mặc định, nullability hoặc quy tắc trạng thái có thể phá client dù mã vẫn biên dịch.

**Thực hành.** Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

**Lời giải Java từng bước.**

1. Chốt fixture request cũ chứa ID và cách phản hồi cũ.
2. Đọc thêm trường tùy chọn với mặc định tương thích.
3. Kiểm tra request cũ, request mới có mặc định và request chủ động thay đổi tùy chọn.

[Mã Java](vi-du-java/Lesson079.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson079.java` từ thư mục gốc.

[Bài trước · 78. Ánh xạ DTO](78-anh-xa-dto.md) · [Bài tiếp · 80. Refactor một lớp ôm nhiều việc](80-refactor-mot-lop-om-nhieu-viec.md)
