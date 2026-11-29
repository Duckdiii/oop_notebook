# 16. Biểu diễn chuẩn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Rút gọn phân số và chuẩn hóa dấu khi tạo giúp phép so sánh theo giá trị đơn giản.

## Mục tiêu học

Chuẩn hóa phân số về dạng rút gọn với mẫu dương và kiểm tra hai biểu diễn tương đương bằng nhau.

## Tình huống thực tế

Công cụ lập công thức lưu 1/2 khẩu phần và 2/4 khẩu phần dưới cùng một giá trị để so công thức.

## Thực hành

Kiểm tra 2/4 bằng 1/2, mẫu âm dồn dấu về tử và mẫu bằng 0 bị từ chối. [Bài tham khảo 16](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/16-fraction)

## Lời giải Java từng bước

1. Từ chối mẫu 0 tại constructor.
2. Dùng ước chung lớn nhất của tử và mẫu rồi chuyển dấu xuống quy tắc mẫu dương.
3. So `2/4`, `1/2` và `-2/-4`, sau đó thử mẫu 0.

[Mã Java](vi-du-java/Lesson016.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson016.java` từ thư mục gốc.

## Lỗi thường gặp

Rút gọn mà quên chuẩn hóa dấu sẽ khiến −2/−4 khác 1/2. Kiểm tra mẫu khác 0 và chọn dấu của ước chung để mẫu luôn dương.

---

[Bài trước · 15. Enum và chuyển trạng thái](15-enum-va-chuyen-trang-thai.md) · [Bài tiếp · 17. Snapshot danh sách](17-snapshot-danh-sach.md)
