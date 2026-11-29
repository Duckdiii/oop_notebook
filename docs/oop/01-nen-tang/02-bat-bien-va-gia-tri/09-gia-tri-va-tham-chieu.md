# 09. Giá trị và tham chiếu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trong Java, == so tham chiếu object. equals mô tả bình đẳng theo miền và hashCode phải tương thích.

## Mục tiêu học

Dự đoán kết quả của ==, equals và HashSet với hai object cùng giá trị tiền được tạo riêng.

## Tình huống thực tế

Ứng dụng tổng hợp giá khuyến mãi từ hai tệp cần lọc trùng theo cả số tiền lẫn loại tiền.

## Thực hành

Tạo hai khoản VND bằng nhau từ hai lần tạo riêng. Hai tham chiếu khác nhau và HashSet chỉ giữ một giá trị. [Bài tham khảo 09](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/09-money)

## Lời giải Java từng bước

1. Biểu diễn tiền bằng `record Money` chứa số tiền và đơn vị.
2. Dùng `==` để so tham chiếu và `equals` để so các thành phần.
3. Dùng `HashSet` để xác nhận hai giá trị bằng nhau chỉ xuất hiện một lần.

[Mã Java](vi-du-java/Lesson009.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson009.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng == để so object sẽ bỏ qua các bản tạo riêng. Định nghĩa equals theo nội dung và giữ hashCode dùng cùng các thành phần.

---

[Bài trước · 08. Mã và dữ liệu mô tả](08-ma-va-du-lieu-mo-ta.md) · [Bài tiếp · 10. Trạng thái và thời điểm](10-trang-thai-va-thoi-diem.md)
