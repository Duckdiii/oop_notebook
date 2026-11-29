# 77. Result và exception

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Result có kiểu phù hợp với kết quả nghiệp vụ thường gặp. Exception truyền lỗi kỹ thuật bất thường tới tầng có cách phục hồi.

**Thực hành.** Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

**Lời giải Java từng bước.**

1. Diễn tả hết chỗ bằng kết quả nghiệp vụ mà người gọi có thể dự đoán.
2. Để lỗi đọc từ hạ tầng truyền tới tầng có thể khôi phục.
3. Chạy tình huống còn chỗ, hết chỗ và adapter bị lỗi.

[Mã Java](vi-du-java/Lesson077.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson077.java` từ thư mục gốc.

[Bài trước · 76. Fail fast và đầu vào tương thích](76-fail-fast-va-dau-vao-tuong-thich.md) · [Bài tiếp · 78. Ánh xạ DTO](78-anh-xa-dto.md)
