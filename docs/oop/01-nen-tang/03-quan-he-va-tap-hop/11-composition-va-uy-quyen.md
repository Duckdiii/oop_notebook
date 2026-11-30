# 11. Composition và ủy quyền

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Xe chứa động cơ và giao hành vi khởi động cho động cơ. Mỗi thành phần giữ trạng thái riêng.

## Mục tiêu học

Lắp Engine vào Car và xác minh mỗi lệnh start được chuyển đúng một lần.

## Lý thuyết

Composition cho một đối tượng giữ và phối hợp các đối tượng khác. Trong bài, `Car` có một `Engine`. Khi khởi động, xe ủy quyền sang động cơ qua hợp đồng `start()` thay vì tự thực hiện cơ chế của từng loại.

Dependency có thể được truyền khi tạo xe. Lõi xe chỉ biết hành vi cần gọi, nên động cơ thật và động cơ đếm lời gọi cùng thực hiện một hợp đồng. Chọn thành phần nào nằm ở nơi lắp ghép.

Quan hệ có-một khác với quan hệ là-một. Xe cần hành vi của động cơ nhưng vẫn có API riêng. Việc kiểm số lần chuyển tiếp ở đây xác nhận trách nhiệm điều phối của xe, còn từng loại động cơ cần kiểm cách khởi động của nó.

### Cơ chế và hợp đồng

Quan hệ có-một không tự khẳng định vòng đời. Car nhận Engine từ ngoài trong notebook để có thể thay bằng bản đếm lời gọi. Bài nguồn minh họa Car tự tạo và quản lý Engine. Nếu xe sở hữu bộ phận và không cho dùng chung, có thể biểu diễn quan hệ toàn thể–bộ phận chặt hơn.

### Đối chiếu thiết kế

Phân biệt ba câu hỏi: ai tạo Engine, ai được chia sẻ nó và ai chịu trách nhiệm dừng hoặc đóng nếu nó giữ tài nguyên. Tiêm từ ngoài chỉ trả lời câu tạo hoặc lắp ghép. Hợp đồng sở hữu vẫn cần rõ nếu hai xe có thể cùng nhận một engine.

### Tự kiểm lý thuyết

**Câu hỏi.** Động cơ được truyền qua constructor có luôn là tài nguyên dùng chung không?

**Đáp án.** Không. Một caller có thể cấp một instance riêng và chuyển quyền sở hữu. Quy tắc chia sẻ phải được xác định độc lập với cú pháp truyền.

## Tình huống thực tế

Nhà sản xuất dùng cùng quy trình khởi động xe cho động cơ điện và động cơ xăng, mỗi loại nhận lệnh theo cách riêng.

## Sơ đồ minh họa

`Car` giữ một `Engine` đã được truyền vào và ủy quyền `start()`. Mũi tên nét đứt biểu diễn `CountingEngine` thực hiện interface. Ví dụ kiểm số lần ủy quyền và để ngỏ quyền sở hữu vòng đời động cơ.

```mermaid
classDiagram
    class Car {
        +start()
    }
    class Engine {
        <<interface>>
        +start()
    }
    class CountingEngine {
        -int starts
        +start()
    }
    Car --> "1" Engine : giữ tham chiếu
    Engine <|.. CountingEngine : triển khai
```

## Thực hành

Dùng động cơ giả đếm lời gọi. Khởi động xe một lần phải chuyển đúng một lời gọi. [Bài tham khảo 11](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/11-car-engine)

## Lời giải Java từng bước

1. Để `Car` giữ một tham chiếu `Engine`.
2. Chuyển tiếp thao tác `start()` sang động cơ đã nhận.
3. Lắp động cơ đếm lời gọi rồi xác nhận xe chuyển đúng một lần.

[Mã Java](vi-du-java/Lesson011.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson011.java` từ thư mục gốc.

## Lỗi thường gặp

Car tự tạo một động cơ cố định sẽ khó đổi cài đặt và khó quan sát lời gọi. Nhận Engine qua tham số rồi kiểm tra với bản đếm lời gọi.

---

[Bài trước · 10. Trạng thái và thời điểm](../02-bat-bien-va-gia-tri/10-trang-thai-va-thoi-diem.md) · [Bài tiếp · 12. Đối tượng sở hữu tập hợp](12-doi-tuong-so-huu-tap-hop.md)
