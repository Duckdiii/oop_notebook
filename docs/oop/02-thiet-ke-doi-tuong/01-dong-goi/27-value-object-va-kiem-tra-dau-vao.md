# 27. Value object và kiểm tra đầu vào

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một biểu mẫu lấy địa chỉ email. Chuỗi a@ là dữ liệu chưa đủ để lưu.

## Ví dụ từng bước

1. **Bắt đầu.** Thử tạo EmailAddress từ a@example.org và a@.
2. **Xử lý.** Constructor kiểm đúng một dấu @ và có nội dung ở hai phía.
3. **Kết quả.** Địa chỉ đầy đủ được nhận, a@ bị từ chối.

**Hiểu theo cách này.** Value object là kiểu riêng cho một giá trị có ý nghĩa. Kiểm cú pháp cơ bản ở đây chưa xác minh hộp thư có thật.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["a@example.org và a@"] --> B["Kiểm hai phía của dấu @"]
    B --> C["Nhận chuỗi đủ, chặn a@"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo EmailAddress có quy tắc kiểm tra xác định và xác nhận hai giá trị cùng nội dung bằng nhau.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

`String` cho biết dữ liệu là chuỗi, chưa cho biết đây là email hay mã khách. **Value object** là kiểu riêng chứa một giá trị có nghĩa với bài toán. `EmailAddress` gom quy tắc nhận địa chỉ và cách so địa chỉ vào cùng một nơi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ đưa `a@example.org` và `a@` qua bước kiểm hai phía của @. Một bên được tạo, bên thiếu phần sau @ bị chặn. Mọi lối tạo value object dùng cùng phép kiểm.

### Khi áp dụng

Kiểu của ví dụ chỉ kiểm cấu trúc tối thiểu, gồm đúng một dấu @, hai phần có nội dung và không có khoảng trắng. Nó không biết hộp thư có tồn tại hay thuộc về ai. Xác minh hộp thư là quy trình riêng.

Nếu ứng dụng cần chuẩn hóa để tìm trùng, nêu rõ phần nào được chuẩn hóa. Ví dụ thay đổi hoa thường phần tên miền và thay đổi toàn bộ địa chỉ là hai chính sách khác nhau. Chuẩn hóa phải nhất quán với phép so.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên chép kiểm email vào hai form rồi bỏ kiểm tại EmailAddress?

**Đáp án.** Không. Form có thể báo sớm, nhưng kiểu giá trị cần tự giữ quy tắc dùng chung cho mọi đường nhập.

## Tình huống thực tế

Ứng dụng tuyển sinh nhận email từ biểu mẫu và tệp CSV. Cả hai lối nhập dùng chung một quy tắc trước khi lưu hồ sơ.

## Thực hành

Viết EmailAddress với quy tắc đơn giản và công bố giới hạn. Từ chối thiếu phần trước hoặc sau @. [Bài tham khảo 27](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/27-email-address)

## Lời giải Java từng bước

1. Đưa việc kiểm tra vào constructor của `EmailAddress`.
2. Ví dụ chỉ nhận chuỗi có đúng một dấu `@`, hai phần không rỗng và không có khoảng trắng.
3. So hai giá trị cùng nội dung rồi thử thiếu mỗi phần.

[Mã Java](vi-du-java/Lesson027.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson027.java` từ thư mục gốc.

## Lỗi thường gặp

Chép regex ở nhiều nơi hoặc xem kiểm tra cú pháp là xác minh hộp thư. Gom quy tắc đã chọn trong value object và dùng bước xác minh riêng khi cần.

---

[Bài trước · 26. Hành động nghiệp vụ thay setter](26-hanh-dong-nghiep-vu-thay-setter.md) · [Bài tiếp · 28. Defensive copy](28-defensive-copy.md)
