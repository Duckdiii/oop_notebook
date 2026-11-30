# 08. Mã và dữ liệu mô tả

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai bản của cùng một cuốn sách nằm trên giá. Một người chỉ mượn một bản.

## Ví dụ từng bước

1. **Bắt đầu.** Cả hai bản có mã đầu sách BOOK-1. Mã từng bản là COPY-A và COPY-B.
2. **Xử lý.** Nhân viên quét COPY-A và đổi tình trạng của chính bản này sang đã mượn.
3. **Kết quả.** COPY-B vẫn sẵn sàng cho người tiếp theo.

**Hiểu theo cách này.** Định danh là mã dùng để biết chính xác đang nói tới món nào. Mã đầu sách và mã bản sao trả lời hai câu hỏi khác nhau.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Hai bản cùng BOOK-1"] --> B["Quét bản COPY-A"]
    B --> C["COPY-B vẫn còn"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Phân biệt mã đầu sách, mã bản sao và trạng thái mượn của từng bản vật lý.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Thư viện có hai quyển cùng nội dung. **Mã đầu sách** cho biết chúng thuộc cùng nhan đề. **Mã bản sao** giúp tìm đúng quyển được quét tại quầy. Hai mã trả lời hai câu hỏi khác nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ bắt đầu bằng hai bản cùng BOOK-1. Nhân viên quét COPY-A, nên chỉ bản A đổi trạng thái. Ô cuối cho thấy COPY-B vẫn cho mượn được. Nếu đặt trạng thái mượn trên đầu sách chung, cả hai quyển có thể bị khóa nhầm.

### Khi áp dụng

Trong hệ thống lưu trữ, mỗi bản sao nên có mã riêng và trường chỉ về đầu sách. Việc đổi nhan đề hoặc sửa thông tin tác giả không cần đổi mã bản sao. Trạng thái đang mượn cũng thay đổi mà định danh của quyển vẫn giữ nguyên.

Khi ghi log, `toString()` có thể hiển thị mã bản sao để bạn phân biệt chúng lúc gỡ lỗi. Dùng dữ liệu có tên trường rõ ràng nếu một ứng dụng khác cần đọc mã đó. Chuỗi debug có thể thay khi đổi cách trình bày.

### Tự kiểm lý thuyết

**Câu hỏi.** Quét mã đầu sách có đủ để biết quyển nào đã ra khỏi thư viện không?

**Đáp án.** Không nếu có nhiều bản. Cần mã bản sao hoặc một cách xác định rõ đúng quyển vật lý.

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
