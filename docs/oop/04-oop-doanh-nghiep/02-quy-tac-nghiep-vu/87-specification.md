# 87. Specification

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dùng điều kiện có tên để kết hợp và giải thích kết quả. Nếu có phiên bản truy vấn, cần kiểm tra nhất quán với quy tắc miền.

## Mục tiêu học

Đặt tên từng điều kiện đủ ưu đãi, trả được lý do trượt và kiểm hai cách lọc cho cùng nhóm khách hợp lệ.

## Tình huống thực tế

Nhóm bán hàng lọc đơn đủ ưu đãi theo mức tiền và vùng giao. Tổng đài cũng cần biết điều kiện nào khiến một đơn bị loại.

## Thực hành

Xây điều kiện đủ mức và đúng vùng. Trả danh sách điều kiện trượt rồi so với bộ lọc dữ liệu. [Bài tham khảo 87](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/87-specification)

## Lời giải Java từng bước

1. Biểu diễn mỗi điều kiện bằng predicate có mã.
2. Dùng `violations()` để giải thích và dựng predicate tổng hợp cho bộ lọc.
3. So kết quả lọc với kết quả kiểm từng đối tượng.

[Mã Java](vi-du-java/Lesson087.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson087.java` từ thư mục gốc.

## Lỗi thường gặp

Viết riêng predicate, danh sách lý do và điều kiện truy vấn dễ làm chúng lệch nhau. Dùng chung quy tắc trong Java và thêm test đối chiếu nếu chuyển một phần sang SQL.

---

[Bài trước · 86. Domain service](86-domain-service.md) · [Bài tiếp · 88. Policy object](88-policy-object.md)
