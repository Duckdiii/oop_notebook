# 52. Interface Segregation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên tổng đài cần tra đơn nhưng màn hình này không có chức năng sửa.

## Ví dụ từng bước

1. **Bắt đầu.** Đưa một OrderReader vào OrderScreen.
2. **Xử lý.** Màn hình gọi find(id) để tra A hoặc B. Nó chỉ cần thao tác đọc.
3. **Kết quả.** A hiện Keyboard, B hiện Not found.

**Hiểu theo cách này.** Interface Segregation nghĩa là cho mỗi nơi dùng đúng phần giao diện nó cần. Màn hình tra cứu chỉ nhận quyền đọc.

## Sơ đồ minh họa

Màn hình có đường phụ thuộc tới `OrderReader` qua constructor. Cổng ghi vẫn tồn tại cho caller có nhu cầu ghi. Hình thể hiện phạm vi hợp đồng công bố cho màn hình.

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["OrderScreen gọi find(id)"]
    A --> R["OrderReader: hợp đồng chỉ đọc"]
    R --> V["A: Keyboard<br/>B: Not found"]
    W["OrderWriter: hợp đồng lưu riêng"]
    W ~~~ A
```

## Mục tiêu học

Cho màn hình chỉ phụ thuộc OrderReader và kiểm tra cả kết quả tìm thấy lẫn không tìm thấy.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Nhân viên tổng đài chỉ cần xem đơn. **Interface Segregation** là tách hợp đồng theo việc từng nơi cần làm. Màn hình nhận OrderReader để đọc, còn luồng lưu có thể dùng OrderWriter.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ chỉ vẽ mũi tên từ màn hình tới OrderReader. Khi tra A, màn hình nhận Keyboard. Khi tra mã B chưa có, nó chọn Not found. OrderWriter tồn tại bên cạnh cho nhu cầu ghi, không tham gia hai ca đọc đó.

### Khi áp dụng

Một adapter có thể cài cả hai interface và giữ dữ liệu chung một chỗ. Kiểu được đưa vào màn hình chỉ công bố khả năng đọc. Nếu buộc kho chỉ đọc cài save rồi ném lỗi, mọi caller dễ tưởng thao tác ghi là được hỗ trợ.

Tách theo quyền và use case thay vì đếm số phương thức. Nếu toàn bộ caller cần cùng nhóm thao tác, gom lại có thể rõ hơn. Khi test màn hình, chỉ cần chuẩn bị khả năng tìm.

### Tự kiểm lý thuyết

**Câu hỏi.** Một adapter có cả đọc và ghi có dùng được cho màn hình không?

**Đáp án.** Có. Màn hình nhận qua OrderReader và chỉ dựa vào phần đọc.

## Tình huống thực tế

Màn hình tra cứu đơn cho tổng đài chỉ cần đọc thông tin đơn. Adapter dùng cho màn hình có thể trỏ đến bản sao chỉ đọc.

## Thực hành

Tạo màn hình chỉ nhận OrderReader. Kiểm tra nó có thể dùng một adapter không có khả năng ghi. [Bài tham khảo 52](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/52-interface-segregation)

## Lời giải Java từng bước

1. Tách `OrderReader` và `OrderWriter` theo nhu cầu của caller.
2. Cho màn hình nhận `OrderReader` và định nghĩa cách hiển thị khi thiếu.
3. Lắp lambda chỉ đọc và chạy hai trường hợp tìm thấy và không thấy.

[Mã Java](vi-du-java/Lesson052.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson052.java` từ thư mục gốc.

## Lỗi thường gặp

Bắt adapter đọc cài cả save rồi ném lỗi khi bị gọi tạo hợp đồng dễ dùng nhầm. Tách quyền đọc và ghi theo nhu cầu thực tế của caller.

---

[Bài trước · 51. Dependency injection](51-dependency-injection.md) · [Bài tiếp · 53. Entity và value object](53-entity-va-value-object.md)
