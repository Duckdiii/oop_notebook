# 07. Đối tượng bất biến

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Phép dịch chuyển có thể trả về điểm mới. Các nơi đang giữ điểm cũ vẫn thấy cùng tọa độ.

**Thực hành.** Dịch (2, 3) thêm (−1, 4). Điểm gốc giữ nguyên, điểm mới là (1, 7). [Bài tham khảo 07](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/07-point)

**Lời giải Java từng bước.**

1. Giữ tọa độ trong một `record` bất biến.
2. Tạo điểm mới từ tọa độ cũ và độ dịch.
3. Kiểm tra đồng thời điểm gốc và điểm mới.

[Mã Java](vi-du-java/Lesson007.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson007.java` từ thư mục gốc.

[Bài trước · 06. Hành động bảo vệ số dư](06-hanh-dong-bao-ve-so-du.md) · [Bài tiếp · 08. Mã và dữ liệu mô tả](08-ma-va-du-lieu-mo-ta.md)
