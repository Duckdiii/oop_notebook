# 02. Constructor và bất biến

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Constructor thiết lập bất biến, tức điều kiện mỗi đối tượng hợp lệ luôn thỏa.

## Mục tiêu học

Viết constructor chỉ tạo hồ sơ có mã hợp lệ và điểm từ 0 đến 10, kể cả hai đầu mút.

## Lý thuyết

Bất biến của lớp là điều kiện mọi đối tượng hợp lệ phải giữ sau khi tạo và sau mỗi thao tác công khai. Với hồ sơ điểm, mã cần có nội dung và miền giá trị điểm là đoạn đóng từ 0 đến 10.

Constructor là điểm thiết lập trạng thái đầu tiên. Compact constructor của record kiểm tra các tham số trước khi Java gán chúng cho các thành phần. Nếu ném ngoại lệ, lời gọi tạo đối tượng không trả về một hồ sơ để caller sử dụng.

Với điều kiện `score < 0 || score > 10`, hai đầu mút 0 và 10 đều hợp lệ. `isBlank()` loại cả chuỗi chỉ có khoảng trắng. Nếu kiểu về sau cho sửa điểm, thao tác sửa cũng phải giữ miền giá trị đã chọn.

### Cơ chế và hợp đồng

Bất biến trả lời cái gì luôn đúng trên một hồ sơ. `0 <= score && score <= 10` là bất biến. `score >= passingScore` là câu hỏi nghiệp vụ và điểm rớt vẫn có thể hợp lệ. Một phương thức `summary()` có thể gọi `isPassed()` trên cùng instance thay vì nhúng lại ngưỡng, giúp đổi ngưỡng ở một nơi.

### Đối chiếu thiết kế

Constructor nên kiểm trạng thái cần tồn tại suốt vòng đời. Quy tắc phụ thuộc lớp học hoặc một ngày cụ thể có thể thuộc policy bên ngoài. Với số nguyên, cận dưới và cận trên cần test riêng. Nếu thêm điểm lẻ bằng double, NaN sẽ cần kiểm tường minh vì hai phép so thứ tự đơn giản không bắt được nó.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên chặn tạo hồ sơ điểm 4 nếu ngưỡng đạt là 5?

**Đáp án.** Không. Điểm 4 nằm trong miền hợp lệ. Quy tắc đạt hay không được quyết định riêng bằng hành vi hoặc policy.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Ứng dụng nhập điểm từ bảng tính cần chặn dòng sai ngay trước khi tạo hồ sơ và lưu vào sổ điểm.

## Thực hành

Viết hồ sơ có mã và điểm trong khoảng 0–10. Chấp nhận hai đầu mút, từ chối điểm ngoài khoảng và mã rỗng. [Bài tham khảo 02](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/02-student-record)

## Lời giải Java từng bước

1. Gom mã và điểm vào `Student`.
2. Từ chối mã trống và điểm ngoài đoạn đóng 0–10 trong constructor.
3. Kiểm tra hai đầu mút, điểm vượt giới hạn và mã trắng.

[Mã Java](vi-du-java/Lesson002.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson002.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ kiểm tra khi hiển thị, hoặc dùng > 0 và < 10 làm mất hai điểm hợp lệ. Kiểm tra trong constructor và thử đủ 0, 10, −1, 11.

---

[Bài trước · 01. Lớp và đối tượng](01-lop-va-doi-tuong.md) · [Bài tiếp · 03. Giá trị tính từ dữ liệu gốc](03-gia-tri-tinh-tu-du-lieu-goc.md)
