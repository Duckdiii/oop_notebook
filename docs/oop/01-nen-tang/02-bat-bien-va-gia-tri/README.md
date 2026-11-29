# Bất biến và mô hình giá trị

[Lộ trình](../../README.md) / [Nền tảng OOP](../README.md) · Bài 06–10

## 06. Hành động bảo vệ số dư

Kiểm tra số tiền và hạn mức trước khi cập nhật đảm bảo lần rút bị từ chối giữ nguyên số dư.

**Thực hành.** Nạp 100, rút 40, thử rút tiếp 70 và thử nạp 0. Số dư cuối là 60. [Bài tham khảo 06](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/06-bank-account)

**Lời giải Java từng bước.**

1. Chỉ cho phép đổi số dư qua `deposit` và `withdraw`.
2. Kiểm tra số tiền và hạn mức trước khi trừ.
3. Kiểm tra hai lệnh lỗi giữ số dư ở 60.

[Mã Java](vi-du-java/Lesson006.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson006.java` từ thư mục gốc.

## 07. Đối tượng bất biến

Phép dịch chuyển có thể trả về điểm mới. Các nơi đang giữ điểm cũ vẫn thấy cùng tọa độ.

**Thực hành.** Dịch (2, 3) thêm (−1, 4). Điểm gốc giữ nguyên, điểm mới là (1, 7). [Bài tham khảo 07](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/07-point)

**Lời giải Java từng bước.**

1. Giữ tọa độ trong một `record` bất biến.
2. Tạo điểm mới từ tọa độ cũ và độ dịch.
3. Kiểm tra đồng thời điểm gốc và điểm mới.

[Mã Java](vi-du-java/Lesson007.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson007.java` từ thư mục gốc.

## 08. Mã và dữ liệu mô tả

Các bản sao của cùng một đầu sách có thể cùng nhan đề nhưng có mã bản sao khác nhau.

**Thực hành.** Mượn một trong hai bản cùng đầu sách. Bản kia vẫn còn. [Bài tham khảo 08](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/08-book)

**Lời giải Java từng bước.**

1. Tách mã đầu sách và mã từng bản vật lý.
2. Lưu tình trạng mượn trên từng bản sách.
3. Mượn bản thứ nhất rồi kiểm tra bản thứ hai vẫn có thể mượn.

[Mã Java](vi-du-java/Lesson008.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson008.java` từ thư mục gốc.

## 09. Giá trị và tham chiếu

Trong Java, == so tham chiếu object. equals mô tả bình đẳng theo miền và hashCode phải tương thích.

**Thực hành.** Tạo hai khoản VND bằng nhau từ hai lần tạo riêng. Hai tham chiếu khác nhau và HashSet chỉ giữ một giá trị. [Bài tham khảo 09](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/09-money)

**Lời giải Java từng bước.**

1. Biểu diễn tiền bằng `record Money` chứa số tiền và đơn vị.
2. Dùng `==` để so tham chiếu và `equals` để so các thành phần.
3. Dùng `HashSet` để xác nhận hai giá trị bằng nhau chỉ xuất hiện một lần.

[Mã Java](vi-du-java/Lesson009.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson009.java` từ thư mục gốc.

## 10. Trạng thái và thời điểm

Truyền thời điểm vào thao tác giúp kiểm tra quy tắc hết hạn ngay tại ranh giới.

**Thực hành.** Chọn quy tắc hết hạn tại đúng mốc. Kiểm tra ngay trước, ngay tại và ngay sau mốc. [Bài tham khảo 10](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/10-ticket)

**Lời giải Java từng bước.**

1. Giữ thời điểm hết hạn bằng `Instant`.
2. Dùng `now.isBefore(expiresAt)` làm điều kiện còn hiệu lực.
3. Kiểm tra ngay trước, đúng mốc và ngay sau mốc.

[Mã Java](vi-du-java/Lesson010.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson010.java` từ thư mục gốc.
