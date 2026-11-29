# 16. Biểu diễn chuẩn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Rút gọn phân số và chuẩn hóa dấu khi tạo giúp phép so sánh theo giá trị đơn giản.

## Mục tiêu học

Chuẩn hóa phân số về dạng rút gọn với mẫu dương và kiểm tra hai biểu diễn tương đương bằng nhau.

## Lý thuyết

Biểu diễn chuẩn là một dạng duy nhất được chọn cho mỗi giá trị. Phân số được rút gọn bằng ước chung lớn nhất và chuyển dấu về tử để mẫu luôn dương. Mẫu 0 bị loại trước khi chia.

Nhờ chuẩn hóa tại constructor, bình đẳng theo cả tử và mẫu của record cũng là bình đẳng theo giá trị phân số trong ví dụ. Dùng `BigInteger` tránh các giới hạn khi lấy trị tuyệt đối hoặc chia trên biên của kiểu nguyên nhỏ.

2/4 trở thành 1/2, 2/−4 trở thành −1/2 và 0/5 thành 0/1. Chuẩn hóa đầu vào một lần giúp phép so và làm khóa nhất quán, đổi lại mỗi lần tạo có chi phí tính ước chung.

### Cơ chế và hợp đồng

Phép cộng hai phân số có thể viết theo công thức `a/b + c/d = (a*d + c*b)/(b*d)`. Constructor của kết quả rút gọn và chuẩn dấu, nên phép cộng không cần sao chép xử lý đó. Các phân số đầu vào giữ nguyên.

### Đối chiếu thiết kế

Với mẫu dương, 0 chuẩn hóa về 0/1. Nếu muốn giảm kích thước trung gian khi cộng các số lớn, có thể dùng bội chung nhỏ nhất hoặc giảm qua ước chung trước phép nhân. `BigInteger` tránh tràn kiểu nguyên cố định nhưng vẫn có chi phí theo độ dài số.

### Tự kiểm lý thuyết

**Câu hỏi.** 1/6 cộng 1/3 cho phân số chuẩn nào và operand nào thay đổi?

**Đáp án.** Kết quả 1/2. Hai phân số đầu vào không đổi nếu mô hình bất biến.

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
