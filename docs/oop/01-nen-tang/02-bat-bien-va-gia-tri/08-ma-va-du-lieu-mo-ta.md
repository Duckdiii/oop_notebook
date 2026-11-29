# 08. Mã và dữ liệu mô tả

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Các bản sao của cùng một đầu sách có thể cùng nhan đề nhưng có mã bản sao khác nhau.

## Mục tiêu học

Phân biệt mã đầu sách, mã bản sao và trạng thái mượn của từng bản vật lý.

## Tình huống thực tế

Thư viện có ba bản của một nhan đề. Khi quét mã vạch một bản, hai bản kia vẫn xuất hiện ở danh sách sẵn sàng.

## Thực hành

Mượn một trong hai bản cùng đầu sách. Bản kia vẫn còn. [Bài tham khảo 08](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/08-book)

## Lời giải Java từng bước

1. Tách mã đầu sách và mã từng bản vật lý.
2. Lưu tình trạng mượn trên từng bản sách.
3. Mượn bản thứ nhất rồi kiểm tra bản thứ hai vẫn có thể mượn.

[Mã Java](vi-du-java/Lesson008.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson008.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng nhan đề hoặc ISBN làm khóa cho từng lượt mượn làm gộp nhiều bản. Gắn mã riêng cho bản sao, giữ ISBN ở thông tin đầu sách.

---

[Bài trước · 07. Đối tượng bất biến](07-doi-tuong-bat-bien.md) · [Bài tiếp · 09. Giá trị và tham chiếu](09-gia-tri-va-tham-chieu.md)
