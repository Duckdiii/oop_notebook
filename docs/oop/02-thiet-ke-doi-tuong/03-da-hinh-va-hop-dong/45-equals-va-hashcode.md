# 45. equals và hashCode

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai đối tượng bằng nhau phải có cùng hash code. Tập hợp băm dùng cả hai để tìm giá trị.

## Mục tiêu học

Cài equals và hashCode từ cùng mã sản phẩm, rồi tra map bằng một instance tương đương.

## Lý thuyết

`equals` và `hashCode` cùng xác định cách đối tượng hoạt động trong tập hợp băm. `equals` cần phản xạ, đối xứng, bắc cầu và nhất quán khi dữ liệu dùng để so không đổi. Hai object bằng nhau phải có cùng hash code.

Map dùng hash để tìm vùng chứa khóa rồi so `equals` với các ứng viên. Vì bản ghi tồn kho tra theo SKU, cả hai hàm của `ProductKey` cùng đọc SKU. Mã băm trùng của hai SKU khác nhau được giải quyết bằng phép so bằng nhau.

Để trường tham gia hai hàm bất biến khi dùng làm khóa. Thử ghi bằng một instance và đọc bằng instance khác cùng SKU sẽ bắt lỗi mà test chỉ dùng lại đúng tham chiếu có thể bỏ sót.

### Cơ chế và hợp đồng

Một triển khai equals cần phản xạ, đối xứng, bắc cầu, nhất quán theo dữ liệu ổn định và bằng false với null. Khi mã SKU là định danh cho khóa, dùng đúng một bộ thành phần trong cả equals và hashCode. Đối tượng bằng nhau luôn phải băm giống nhau.

### Đối chiếu thiết kế

Bộ kiểm nên tạo nhiều instance: cùng mã, khác mã, null và kiểu khác. Thử lưu trong HashMap rồi tìm bằng một instance mới cùng mã. Tránh logic equals giữa cha và con khiến một phía thấy bằng còn phía kia từ chối. Kiểu khóa final giúp giới hạn dạng mở rộng cần xét.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu hai object bằng nhau nhưng hashCode khác, HashMap có bắt buộc tìm được không?

**Đáp án.** Không. Cài đặt đã vi phạm hợp đồng và có thể tra vào vùng khác trước khi gọi equals.

Đọc thêm. [Hợp đồng Object trong Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Object.html)

## Tình huống thực tế

Dữ liệu tồn kho ghép SKU từ hai lô nhập riêng nhưng vẫn cần truy cập một bản ghi tồn kho duy nhất cho mỗi mã.

## Thực hành

Chèn một giá trị vào HashMap và lấy ra bằng một instance tương đương. [Bài tham khảo 45](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/45-equals-hashcode)

## Lời giải Java từng bước

1. Chọn mã làm khóa logic cho `ProductKey`.
2. Triển khai `hashCode()` từ cùng trường mà `equals()` so sánh.
3. Ghi vào map bằng một instance và đọc bằng instance khác cùng mã.

[Mã Java](vi-du-java/Lesson045.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson045.java` từ thư mục gốc.

## Lỗi thường gặp

Override equals và để hashCode mặc định có thể khiến lookup sai dù hai khóa bằng nhau. Dùng cùng trường bất biến cho cả hai phép.

---

[Bài trước · 44. Liskov Substitution](44-liskov-substitution.md) · [Bài tiếp · 46. Comparable và Comparator](46-comparable-va-comparator.md)
