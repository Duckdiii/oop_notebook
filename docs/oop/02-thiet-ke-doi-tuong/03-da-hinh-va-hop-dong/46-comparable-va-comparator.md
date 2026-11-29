# 46. Comparable và Comparator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Comparable đặt thứ tự mặc định. Comparator diễn tả thứ tự theo từng màn hình hay use case.

## Mục tiêu học

Phân biệt sắp xếp mặc định với sắp xếp theo điểm và kiểm hai đầu mút của kiểu int.

## Lý thuyết

`Comparable` công bố thứ tự tự nhiên của kiểu. `Comparator` công bố một thứ tự dùng cho use case cụ thể. Bài so mặc định theo mã rồi điểm, còn bảng điểm dùng điểm trước rồi mã làm tiêu chí phụ.

Các phương thức so trả dấu âm, 0 hoặc dấu dương. Dùng `Integer.compare` hoặc `comparingInt` tránh tràn số khi so hai biên cực trị. Phép so nên bắc cầu, và tiêu chí phụ giúp kết quả ổn định khi hòa.

Khi dùng `TreeSet` hay `TreeMap`, kết quả so 0 có thể khiến hai giá trị được xem là cùng khóa dù `equals` khác nhau. Công bố quan hệ giữa thứ tự tự nhiên và equals, đặc biệt khi kiểu dùng trong tập sắp xếp.

### Cơ chế và hợp đồng

Định nghĩa tự nhiên và theo từng ngữ cảnh riêng. Kiểu Entry có thể sắp tự nhiên theo mã rồi điểm. Bảng điểm lại chọn điểm trước rồi mã khi hòa. Sắp xếp có thể khác nhau mà dữ liệu đầu vào và phép equals vẫn giữ nguyên.

### Đối chiếu thiết kế

Hàm so nên đưa thứ tự bắc cầu. `a - b` có thể tràn ở hai đầu của int. `Comparator.comparingInt` bảo toàn dấu kết quả. Khi dùng collection sắp xếp, compare trả 0 thường được xem là cùng khóa, nên cần tiêu chí phụ nếu hai bản ghi không được gộp.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu comparator của TreeSet chỉ so điểm, hai học viên cùng điểm có thể xảy ra gì?

**Đáp án.** Tập xem chúng là tương đương về thứ tự, nên lần thêm thứ hai có thể không tạo phần tử mới.

## Tình huống thực tế

Danh bạ hiển thị mặc định theo mã, còn bảng điểm sắp theo kết quả rồi theo mã khi hòa.

## Thực hành

Dùng Integer.compare hoặc comparingInt. Kiểm tra hai đầu mút kiểu int và trường hợp hòa. [Bài tham khảo 46](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/46-comparable-sorting)

## Lời giải Java từng bước

1. Định nghĩa thứ tự mặc định theo mã bằng `Comparable`, dùng điểm để phân biệt hai giá trị cùng mã.
2. Tạo comparator riêng khi cần thứ tự theo điểm.
3. Dùng hai đầu mút kiểu int để xác nhận phép so sánh không dựa vào phép trừ.

[Mã Java](vi-du-java/Lesson046.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson046.java` từ thư mục gốc.

## Lỗi thường gặp

Trả a − b từ comparator có thể tràn số. Dùng Integer.compare hoặc comparingInt và chọn tiêu chí phụ rõ ràng.

---

[Bài trước · 45. equals và hashCode](45-equals-va-hashcode.md) · [Bài tiếp · 47. Đa hình trong kiểm tra dữ liệu](47-da-hinh-trong-kiem-tra-du-lieu.md)
