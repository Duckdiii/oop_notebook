# 52. Interface Segregation

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chia giao diện theo nhu cầu của người gọi. Màn hình chỉ đọc có thể phụ thuộc vào thao tác tìm.

## Mục tiêu học

Cho màn hình chỉ phụ thuộc OrderReader và kiểm tra cả kết quả tìm thấy lẫn không tìm thấy.

## Lý thuyết

Interface Segregation thiết kế hợp đồng theo cách từng caller dùng. Màn hình tra cứu cần `OrderReader`, còn luồng lưu có thể cần `OrderWriter`. Hai vai trò có thể được cùng một adapter triển khai khi adapter có đủ quyền.

Tách interface giúp caller chỉ được thấy thao tác liên quan. Adapter chỉ đọc không phải xây phương thức ghi giả. Điều này cũng giảm số phụ thuộc cần giả lập khi test màn hình.

Chia quá nhỏ thành một interface cho mỗi phương thức có thể làm việc lắp ghép khó theo dõi. Gom những thao tác mà cùng nhóm caller thường dùng, rồi chỉ tách khi quyền hoặc lý do thay đổi khác nhau.

### Cơ chế và hợp đồng

Tách interface theo caller sử dụng dữ liệu, không theo số phương thức tùy ý. Màn hình cần find, luồng ghi cần save, còn công cụ quản trị có thể dùng cả hai. Một adapter vẫn có thể triển khai hai interface để tái sử dụng cài đặt mà kiểu của caller giữ quyền hẹp.

### Đối chiếu thiết kế

Nếu một thao tác bắt đầu vừa đọc vừa ghi trong cùng ranh giới nghiệp vụ, có thể nhận cả hai cổng hoặc dùng hợp đồng hợp lý cho use case đó. Tách quá nhỏ làm tăng wiring và không giúp gì nếu mọi caller đều cần mọi phương thức. Quan sát quyền, luồng thay đổi và nhu cầu test.

### Tự kiểm lý thuyết

**Câu hỏi.** Một adapter có cả find và save có thể phục vụ màn hình chỉ nhận OrderReader không?

**Đáp án.** Có. Kiểu OrderReader chỉ công bố thao tác dùng để đọc. Bản cài đặt phía sau có thể có thêm khả năng.

## Tình huống thực tế

Màn hình tra cứu đơn cho tổng đài chỉ cần đọc thông tin đơn. Adapter dùng cho màn hình có thể trỏ đến bản sao chỉ đọc.

## Sơ đồ minh họa

Màn hình có đường phụ thuộc tới `OrderReader` qua constructor. Cổng ghi vẫn tồn tại cho caller có nhu cầu ghi. Hình thể hiện phạm vi hợp đồng công bố cho màn hình.

```mermaid
classDiagram
    class OrderScreen {
        +show(id) String
    }
    class OrderReader {
        <<interface>>
        +find(id)
    }
    class OrderWriter {
        <<interface>>
        +save(id, description)
    }
    OrderScreen --> "1" OrderReader : chỉ đọc
```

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
