# 44. Liskov Substitution

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trình bố cục muốn đổi chiều ngang mà giữ chiều cao của hình.

## Ví dụ từng bước

1. **Bắt đầu.** Với Rectangle, gọi setWidth() phải chỉ đổi chiều ngang.
2. **Xử lý.** BrokenSquare giữ hai cạnh bằng nhau bằng cách đổi cả chiều cao.
3. **Kết quả.** Kiểm thử chung của Rectangle thất bại khi dùng BrokenSquare.

**Hiểu theo cách này.** Thay thế Liskov nghĩa là dùng kiểu con ở chỗ kiểu cha mà các cam kết người gọi dựa vào vẫn đúng.

## Sơ đồ minh họa

`BrokenSquare` là ví dụ vi phạm hợp đồng đặt chiều rộng độc lập của `Rectangle`. Trong thiết kế chung phù hợp, `Square` chỉ cùng thực hiện `Shape` và chia sẻ thao tác đọc `area()` với `Rectangle`.

```mermaid
---
config:
  class:
    padding: 6
    dividerMargin: 5
    hideEmptyMembersBox: true
    nodeSpacing: 16
    rankSpacing: 38
---
classDiagram
    class Shape {
        <<interface>>
        +area() int
    }
    class Rectangle {
        +setWidth(width)
        +area() int
    }
    class BrokenSquare
    class Square
    Shape <|.. Rectangle
    Rectangle <|-- BrokenSquare : đổi cả chiều cao
    Shape <|.. Square
```

## Mục tiêu học

Dùng cùng một kiểm thử hợp đồng để phát hiện subtype làm thay đổi chiều cao, rồi xác định hợp đồng hình chỉ đọc.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một trình bố cục dùng `setWidth` và tin chiều cao giữ nguyên. **Hợp đồng hành vi** là điều caller được quyền tin trước và sau lời gọi. **Liskov Substitution** yêu cầu khi đưa kiểu con vào chỗ kiểu cha, lời hứa đó vẫn đúng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Hình có BrokenSquare kế thừa Rectangle. Nó đổi cả hai cạnh để giữ hình vuông, khiến test của Rectangle hỏng. Ở nhánh khác, Square và Rectangle chỉ cùng thực hiện Shape, với lời hứa chung là đọc diện tích.

### Khi áp dụng

Có ba điều nên xem khi thay kiểu: caller được truyền gì, nó nhận gì sau lệnh và quy tắc nào phải tiếp tục đúng. Nếu Rectangle cho phép đặt chiều ngang riêng, kiểu con không thể từ chối mọi giá khác chiều cao mà vẫn giữ đúng hợp đồng.

Tên hình học có thể đúng ngoài đời nhưng API mutable vẫn xung đột. Tách theo hành vi được phép. Một hợp đồng chỉ đọc `area()` dùng chung được, còn chức năng đổi một cạnh có thể chỉ nằm ở Rectangle.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu BrokenSquare ném lỗi khi muốn đổi một cạnh, lỗi thay thế đã được sửa chưa?

**Đáp án.** Chưa. Caller của Rectangle được phép gọi hợp lệ và mong chiều cao giữ nguyên. Kiểu con đã đòi thêm điều kiện.

Đọc thêm. [Bài báo của Barbara Liskov và Jeannette Wing](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html)

## Tình huống thực tế

Một trình bố cục cho phép thay chiều rộng của vùng và giả định chiều cao giữ nguyên. Một subtype ép hai cạnh bằng nhau sẽ làm vỡ giả định đó.

## Thực hành

Viết test hợp đồng đổi một cạnh. Thử cả hai hình rồi rút hợp đồng chỉ đọc ra kiểu chung. [Bài tham khảo 44](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/44-liskov-substitution)

## Lời giải Java từng bước

1. Viết một test hợp đồng yêu cầu đổi chiều rộng nhưng giữ chiều cao.
2. Cho hình vuông có hai cạnh đồng bộ đi qua test và quan sát vi phạm.
3. Dùng hợp đồng chỉ đọc `Shape` để chia sẻ hành vi về diện tích.

[Mã Java](vi-du-java/Lesson044.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson044.java` từ thư mục gốc.

## Lỗi thường gặp

Đánh giá quan hệ kế thừa chỉ theo tên hình học. Kiểm xem subtype có giữ cam kết của phương thức cha, rồi đưa diện tích vào hợp đồng chung phù hợp.

---

[Bài trước · 43. Hợp đồng lỗi và dự phòng](43-hop-dong-loi-va-du-phong.md) · [Bài tiếp · 45. equals và hashCode](45-equals-va-hashcode.md)
