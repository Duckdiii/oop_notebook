# 08. Mã và dữ liệu mô tả

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Các bản sao của cùng một đầu sách có thể cùng nhan đề nhưng có mã bản sao khác nhau.

## Mục tiêu học

Phân biệt mã đầu sách, mã bản sao và trạng thái mượn của từng bản vật lý.

## Lý thuyết

Định danh trả lời câu hỏi đang nói về thực thể nào. Mã đầu sách xác định một đầu sách trong danh mục, còn mã bản sao xác định một bản vật lý. Một đầu sách có thể có nhiều bản sao cùng nhan đề.

Trạng thái mượn thuộc về bản sao vì thao tác quét diễn ra trên một quyển cụ thể. Đưa `borrowed` lên đầu sách làm việc mượn một quyển khóa mọi bản cùng đầu sách. Quy tắc mượn lặp được kiểm trên từng bản.

Nếu có hai bản COPY-A và COPY-B cùng mã BOOK-1, sau khi mượn A, B vẫn sẵn sàng. Trong kho dữ liệu, khóa duy nhất của bản sao có thể kết hợp với khóa tham chiếu đầu sách để giữ quan hệ một–nhiều.

### Cơ chế và hợp đồng

`toString()` là điểm mở rộng để cung cấp thông tin gỡ lỗi. Lớp bản sao sách có thể hiển thị mã bản sao, mã đầu sách và trạng thái. Giữ định danh rõ giúp phân biệt hai quyển trùng nhan đề. Dạng mặc định `ClassName@... ` từ `Object` không cam kết xuất nội dung miền hay địa chỉ vật lý.

### Đối chiếu thiết kế

Phân biệt chuỗi debug với định dạng tích hợp. Nếu đối tác cần đọc mã bản sao, dùng DTO hay serialization có trường ổn định. Chuỗi `toString` có thể đổi cách trình bày giữa các bản và cần bỏ dữ liệu người mượn nếu không cần thiết.

### Tự kiểm lý thuyết

**Câu hỏi.** Một cuốn đổi trạng thái sang đã mượn thì có cần đổi mã bản sao không?

**Đáp án.** Không. Trạng thái có thể đổi theo vòng đời. Mã bản sao giữ nguyên để theo dõi đúng thực thể.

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
