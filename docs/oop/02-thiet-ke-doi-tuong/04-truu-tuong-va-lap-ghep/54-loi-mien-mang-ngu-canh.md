# 54. Lỗi miền mang ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên thử thêm dòng sau khi đơn đã xác nhận.

## Ví dụ từng bước

1. **Bắt đầu.** Đơn A có một dòng, sau đó được xác nhận.
2. **Xử lý.** addLine() thấy đơn đã khóa, báo lỗi với mã ORDER_NOT_EDITABLE kèm A trước khi sửa.
3. **Kết quả.** Đơn vẫn chỉ có một dòng. Giao diện dùng mã lỗi để chọn lời giải thích phù hợp.

**Hiểu theo cách này.** Lỗi miền mô tả luật nghiệp vụ khiến thao tác không làm được, khác với lỗi kết nối hay lỗi máy chủ.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Đơn A đã xác nhận"] --> B["Yêu cầu thêm dòng"]
    B --> C["Báo lỗi có mã, giữ đơn cũ"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Trả lỗi có mã ổn định và mã đơn kèm theo, rồi kiểm tra lệnh lỗi không làm thay đổi số dòng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Thử sửa đơn đã xác nhận. **Lỗi miền** là lỗi do luật nghiệp vụ, như “đơn đã khóa”. Nó khác lỗi kỹ thuật như kho mất kết nối. Bên gọi cần biết loại nào để quyết định sửa yêu cầu hay thử lại.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Hình đưa lệnh thêm dòng vào đơn A. Trước khi sửa, addLine báo `ORDER_NOT_EDITABLE` kèm mã A. Ô cuối giữ số dòng cũ. Kiểm mã lỗi và trạng thái sau lỗi là hai phần riêng của hợp đồng.

### Khi áp dụng

Giữ mã ổn định để giao diện chọn thông báo tiếng Việt hay tiếng Anh. Mã đơn giúp chỉ đúng đối tượng cần hỗ trợ. Không dựa vào nguyên câu lỗi để điều khiển chương trình nếu câu đó có thể đổi theo ngôn ngữ.

Lỗi dự kiến có thể dùng kết quả có mã hoặc ngoại lệ nghiệp vụ. Chọn theo cách caller xử lý. Ở biên API, chỉ công bố dữ liệu cần thiết và tránh lẫn thông tin nội bộ với lời giải thích của nghiệp vụ.

### Tự kiểm lý thuyết

**Câu hỏi.** Sửa câu thông báo có cần đổi ORDER_NOT_EDITABLE không?

**Đáp án.** Không nếu nguyên nhân và cách xử lý vẫn giữ nguyên. Mã có nhiệm vụ ổn định cho bên gọi.

## Tình huống thực tế

Ứng dụng quản trị cần chuyển lỗi đơn đã xác nhận thành thông báo đúng ngôn ngữ, đồng thời ghi mã đơn cho nhóm hỗ trợ.

## Thực hành

Trả mã ORDER_NOT_EDITABLE khi thêm dòng sau xác nhận. Kiểm tra mã lỗi và trạng thái cũ. [Bài tham khảo 54](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/54-domain-exception)

## Lời giải Java từng bước

1. Tạo lỗi miền mang mã ổn định và mã đơn.
2. Trước khi thêm dòng, kiểm tra đơn đã xác nhận chưa.
3. Bắt lỗi để kiểm mã và xác nhận số dòng cũ được giữ.

[Mã Java](vi-du-java/Lesson054.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson054.java` từ thư mục gốc.

## Lỗi thường gặp

Cho bên gọi dựa vào nguyên văn thông báo để quyết định hành vi khiến đổi câu chữ dễ làm gãy tích hợp. Công bố mã lỗi và dữ liệu có cấu trúc.

---

[Bài trước · 53. Entity và value object](53-entity-va-value-object.md) · [Bài tiếp · 55. Thực hành tổng hợp hệ đặt hàng](55-thuc-hanh-tong-hop-he-dat-hang.md)
