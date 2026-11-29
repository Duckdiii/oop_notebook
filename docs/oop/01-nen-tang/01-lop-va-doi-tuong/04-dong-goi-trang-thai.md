# 04. Đóng gói trạng thái

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trường private giới hạn việc sửa trạng thái vào các hành động đã công bố.

## Mục tiêu học

Thay đổi giá trị bộ đếm qua phương thức công khai và chứng minh reset một bộ đếm không ảnh hưởng bộ đếm khác.

## Lý thuyết

Đóng gói gồm giấu biểu diễn bên trong và công bố hành vi có chủ đích. Khi `value` là private, caller chỉ đọc qua `value()` và thay đổi qua `increment()` hoặc `reset()`. Lớp có một nơi để giữ quy tắc tăng.

Mỗi instance khởi tạo trường `int` về 0 và giữ biến đếm riêng. `Math.incrementExact` báo ngoại lệ nếu phép tăng tràn kiểu int. Vì biểu thức bên phải được tính trước phép gán, bộ đếm giữ giá trị cũ khi thao tác thất bại.

API này giúp đổi biểu diễn hoặc cách xử lý tràn mà caller vẫn gọi cùng phương thức. Nếu nhiều luồng chia sẻ một bộ đếm, `private` chỉ giới hạn quyền truy cập. Tính nhất quán khi tăng cần cơ chế đồng bộ thích hợp.

### Cơ chế và hợp đồng

Một counter có thể được mô tả qua chuỗi trạng thái `0 → 1 → 2 → 0`. `increment` thay đổi đúng một instance. `value` đọc và `reset` đưa nó về trạng thái ban đầu. Có thể test sau từng lệnh để xác định chuyển đổi nào sai, thay vì chỉ đo kết quả cuối của cả chuỗi.

### Đối chiếu thiết kế

So hai tình huống: `b = a` tạo tên thứ hai cho cùng counter nên hai biến thấy cùng số. Hai lần `new` tạo hai bộ đếm độc lập. Nếu nhiều luồng cùng tăng, phép đọc–tăng–ghi không tự nguyên tử. `AtomicInteger` có thể xử lý một biến đơn lẻ khi hợp đồng cũng giải quyết reset và tràn số theo ý nghiệp vụ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu a và b cùng tham chiếu, sau `a.increment()` thì `b.value()` là bao nhiêu khi ban đầu là 0?

**Đáp án.** Là 1. Khác tên biến vẫn có thể là cùng object.

## Tình huống thực tế

Bảng đếm khách có một bộ đếm cho mỗi cửa. Khi đổi ca, nhân viên có thể đặt lại riêng cửa của mình.

## Thực hành

Viết bộ đếm có tăng và reset. Hai bộ đếm hoạt động độc lập và reset đưa số đếm về 0. [Bài tham khảo 04](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/04-counter)

## Lời giải Java từng bước

1. Giữ `value` riêng tư và công bố `increment`, `reset`, `value`.
2. Tạo hai instance để kiểm tra trạng thái riêng của mỗi bộ đếm.
3. Đặt lại bộ đếm đã tăng và kiểm tra về 0.

[Mã Java](vi-du-java/Lesson004.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson004.java` từ thư mục gốc.

## Lỗi thường gặp

Cho bên ngoài gán trực tiếp value khiến bất kỳ màn hình nào cũng sửa được số đếm. Giữ trường private và đặt thao tác tăng, đặt lại trong lớp.

---

[Bài trước · 03. Giá trị tính từ dữ liệu gốc](03-gia-tri-tinh-tu-du-lieu-goc.md) · [Bài tiếp · 05. Phương thức và dữ liệu của instance](05-phuong-thuc-va-du-lieu-cua-instance.md)
