# 22. Comparator và tiêu chí hòa

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Thứ tự phụ giúp xếp hạng tất định khi điểm bằng nhau.

## Mục tiêu học

Viết Comparator theo điểm giảm dần và mã tăng dần khi hòa, rồi kiểm tra với hai thứ tự đầu vào.

## Lý thuyết

Comparator xác định thứ tự cho một tập dữ liệu. Khi so theo nhiều tiêu chí, chỉ dùng tiêu chí thứ hai nếu tiêu chí đầu cho kết quả bằng nhau. `thenComparing` mô tả cách ghép này một cách rõ ràng.

Trong bài, `comparingInt(...).reversed()` đổi chiều của tiêu chí điểm trước khi nối mã. Đặt `reversed()` sau khi ghép có thể đảo cả mã. So sánh bằng API tránh phép trừ gây tràn ở biên kiểu int.

Với A và B cùng 10 điểm, A đứng trước B theo mã. C có 9 điểm nên đứng sau cả hai. Tiêu chí phụ cố định giúp cùng tập dữ liệu cho cùng thứ tự dù thứ tự đầu vào thay đổi.

### Cơ chế và hợp đồng

Thứ tự tự nhiên nằm trên kiểu qua `Comparable`. Một bảng xếp hạng cụ thể có thể dùng `Comparator` riêng để hướng điểm và tiêu chí hòa khác với nơi khác. Chọn nơi đặt thứ tự dựa vào việc nó là thuộc tính ổn định của kiểu hay chính sách của màn hình.

### Đối chiếu thiết kế

Điểm giảm dần nhưng mã tăng dần cần đảo riêng bộ so điểm trước khi nối mã. Sắp n phần tử thường cần O(n log n) phép so. Nếu chỉ cần vài người đứng đầu trong dữ liệu rất lớn, có thể chọn cấu trúc top-k hoặc dùng truy vấn có tiêu chí cùng nghĩa.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu đảo comparator sau khi đã nối mã, tiêu chí nào bị đảo?

**Đáp án.** Cả điểm lẫn mã. Muốn mã tăng thì đảo bộ so điểm trước khi thenComparing theo mã.

## Tình huống thực tế

Bảng xếp hạng trường học cần thứ tự nhất quán ở điểm hòa dù dữ liệu từ nhiều lớp được gửi theo thứ tự khác nhau.

## Thực hành

Sắp điểm giảm dần rồi mã tăng dần. Đảo input và kiểm tra thứ tự không đổi. [Bài tham khảo 22](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/22-leaderboard)

## Lời giải Java từng bước

1. Tạo comparator xếp theo điểm giảm dần.
2. Nối quy tắc phụ theo mã tăng dần bằng `thenComparing`.
3. Chạy với cùng học viên theo hai thứ tự đầu vào.

[Mã Java](vi-du-java/Lesson022.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson022.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ so điểm làm thứ hạng bằng điểm phụ thuộc thứ tự đọc, còn trừ hai điểm có thể tràn số. Dùng comparingInt và thenComparing.

---

[Bài trước · 21. Địa chỉ như một giá trị](21-dia-chi-nhu-mot-gia-tri.md) · [Bài tiếp · 23. Hàm static](23-ham-static.md)
