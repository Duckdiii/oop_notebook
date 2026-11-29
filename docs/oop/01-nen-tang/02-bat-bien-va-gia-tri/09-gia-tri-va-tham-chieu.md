# 09. Giá trị và tham chiếu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trong Java, == so tham chiếu object. equals mô tả bình đẳng theo miền và hashCode phải tương thích.

## Mục tiêu học

Dự đoán kết quả của ==, equals và HashSet với hai object cùng giá trị tiền được tạo riêng.

## Lý thuyết

Với kiểu tham chiếu, `==` hỏi hai biến có trỏ đến cùng đối tượng hay không. `equals` có thể định nghĩa bình đẳng theo nội dung. Record sinh `equals` và `hashCode` dựa trên các thành phần khai báo.

`HashSet` dùng mã băm để khoanh vùng tìm, sau đó dùng `equals` phân biệt các giá trị. Hai object bằng nhau phải có cùng hash code. Hai giá trị khác nhau vẫn có thể trùng mã băm và được phân biệt bằng `equals`.

Hai khoản 50.000 VND được tạo riêng có tham chiếu khác nhưng bằng nhau theo nội dung. Thêm cả hai vào `HashSet` cho một phần tử. Nếu đơn vị tiền khác, cùng con số vẫn biểu diễn giá trị khác.

### Cơ chế và hợp đồng

Đối với kiểu giá trị tiền, kiểm ba trường hợp: cùng số cùng đơn vị, cùng số khác đơn vị và cùng đơn vị khác số. Với record hai thành phần, `equals` và `hashCode` dùng cả hai. `Set` dựa vào bình đẳng nên chọn đúng các thành phần mang nghĩa nghiệp vụ quan trọng hơn chọn thuật toán băm.

### Đối chiếu thiết kế

Tạo hai object bằng cùng constructor thường cho hai tham chiếu khác nhau. `equals` có thể đúng dù `==` sai. Nếu số tiền dùng `BigDecimal`, `1.0` và `1.00` có cùng thứ tự số học nhưng equals phân biệt scale. Chọn cách biểu diễn hoặc chuẩn hóa phù hợp trước khi dùng nó làm khóa.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai khóa có hashCode giống nhau có thể cùng tồn tại trong HashSet không?

**Đáp án.** Có, nếu equals phân biệt chúng. Mã băm trùng chỉ làm tăng số lần cần so.

Đọc thêm. [Hợp đồng Object trong Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Object.html)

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
