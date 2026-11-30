# 22. Comparator và tiêu chí hòa

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai học viên cùng điểm. Bảng xếp hạng cần một cách xử lý điểm hòa rõ ràng.

## Ví dụ từng bước

1. **Bắt đầu.** Nhận ba học viên C, B và A theo thứ tự bất kỳ.
2. **Xử lý.** So điểm từ cao xuống. Nếu hai điểm bằng nhau, so mã từ A đến Z.
3. **Kết quả.** Bảng trả A, B, C theo bộ dữ liệu trong bài, kể cả khi đảo thứ tự đầu vào.

**Hiểu theo cách này.** Comparator là quy tắc để quyết định phần tử nào đứng trước khi sắp xếp.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Đầu vào C, B, A"] --> B["So điểm rồi so mã"]
    B --> C["Kết quả A, B, C"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Viết Comparator theo điểm giảm dần và mã tăng dần khi hòa, rồi kiểm tra với hai thứ tự đầu vào.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Ba học viên cần xếp hạng, và A với B có cùng điểm. **Comparator** là bộ quy tắc để trả lời ai đứng trước. Bài dùng quy tắc chính là điểm giảm dần, sau đó dùng mã tăng dần khi hòa.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ nhận dữ liệu theo C, B, A rồi so điểm trước và so mã sau. Sau khi xếp, kết quả là A, B, C. Đảo dữ liệu đầu vào không thay thứ tự vì tiêu chí phụ đã quyết định điểm hòa.

### Khi áp dụng

Đảo chiều phần điểm trước khi gọi `thenComparing` cho mã. Nếu đảo cả bộ so sau khi nối mã, mã cũng bị đảo. Dùng `comparingInt` hoặc `Integer.compare` thay phép trừ để tránh số tràn khi giá trị ở hai đầu kiểu int.

Nếu kiểu luôn có một thứ tự mặc định, có thể khai báo bằng `Comparable`. Một bảng xếp hạng có thể cần một Comparator riêng để dùng đúng tiêu chí màn hình. Với tập rất lớn, chỉ lấy top-k có thể phù hợp hơn xếp cả tập.

### Tự kiểm lý thuyết

**Câu hỏi.** Điểm giảm dần, mã tăng dần. Đảo cả comparator ở cuối thì điều gì sai?

**Đáp án.** Mã cũng thành giảm dần. Phải đảo phần so điểm trước rồi mới nối phần so mã.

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
