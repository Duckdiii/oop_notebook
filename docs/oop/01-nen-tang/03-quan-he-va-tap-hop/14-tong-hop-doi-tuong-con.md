# 14. Tổng hợp đối tượng con

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hóa đơn tính trên dòng hàng. Kiểm tra số lượng và đơn vị tiền trước khi tổng hợp.

## Mục tiêu học

Cho từng dòng tính thành tiền rồi tổng hợp thành tổng hóa đơn, đồng thời từ chối số lượng sai.

## Tình huống thực tế

Hóa đơn bán lẻ gồm nhiều SKU với đơn giá khác nhau. Tổng in trên hóa đơn phải khớp tổng các dòng chi tiết.

## Thực hành

Tạo hai dòng có thành tiền 30 và 40. Tổng là 70. Dòng có số lượng âm bị từ chối. [Bài tham khảo 14](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/14-invoice)

## Lời giải Java từng bước

1. Tạo `Line` tự xác thực số lượng và tính thành tiền.
2. Chụp danh sách tại biên `Invoice` rồi cộng tiền từng dòng.
3. Kiểm tra tổng của hai dòng và từ chối số lượng âm.

[Mã Java](vi-du-java/Lesson014.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson014.java` từ thư mục gốc.

## Lỗi thường gặp

Cộng đơn giá thay vì nhân từng dòng với số lượng, hoặc lưu riêng tổng có thể bị lệch. Tính thành tiền trên từng dòng và cộng từ snapshot.

---

[Bài trước · 13. Static factory có tên](13-static-factory-co-ten.md) · [Bài tiếp · 15. Enum và chuyển trạng thái](15-enum-va-chuyen-trang-thai.md)
