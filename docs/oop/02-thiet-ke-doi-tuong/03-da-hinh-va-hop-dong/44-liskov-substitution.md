# 44. Liskov Substitution

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một subtype phải giữ cam kết hành vi của kiểu cha. Setter chiều rộng độc lập sẽ xung đột với bất biến của hình vuông.

## Mục tiêu học

Dùng cùng một kiểm thử hợp đồng để phát hiện subtype làm thay đổi chiều cao, rồi xác định hợp đồng hình chỉ đọc.

## Lý thuyết

Nguyên lý thay thế Liskov xét hành vi của subtype khi dùng qua hợp đồng kiểu cha. Subtype phải chấp nhận các đầu vào hợp lệ mà kiểu cha cam kết, giữ kết quả đã hứa và duy trì các bất biến mà caller dựa vào.

Hợp đồng hình chữ nhật mutable cho phép đổi chiều rộng và giữ chiều cao. Hình vuông buộc hai cạnh bằng nhau, nên cài đặt đổi cả hai vi phạm cam kết. Tên gọi hình học không tự quyết định được quan hệ kiểu của một API.

Đặt hợp đồng chung `area()` giữ được điểm giống nhau của hai hình. Viết test dùng cùng một hợp đồng cho các triển khai để phát hiện thay đổi hành vi, kể cả khi compiler chấp nhận kiểu con.

### Cơ chế và hợp đồng

Xem API như hợp đồng gồm tiền điều kiện, hậu điều kiện và bất biến. Subtype không được đòi điều kiện đầu vào nghiêm hơn trong phạm vi hợp đồng cha, hoặc trả những đảm bảo yếu hơn. Nó cũng cần giữ những thay đổi trạng thái mà caller có quyền tin.

### Đối chiếu thiết kế

Hình chữ nhật mutable hứa setWidth giữ chiều cao. Hình vuông giữ cạnh bằng nhau nên khó đồng thời thực hiện cả hai khi đổi một cạnh. Nếu cả hai chỉ công bố area và giá trị bất biến, hợp đồng chung không còn chứa thao tác xung đột.

### Tự kiểm lý thuyết

**Câu hỏi.** Có thể giải quyết chỉ bằng cách thêm exception khi width mới khác height trên hình vuông không?

**Đáp án.** Vẫn vi phạm nếu hợp đồng cha cho phép giá trị đó. Đổi hợp đồng hoặc tách kiểu theo hành vi.

Đọc thêm. [Bài báo của Barbara Liskov và Jeannette Wing](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html)

## Tình huống thực tế

Một trình bố cục cho phép thay chiều rộng của vùng và giả định chiều cao giữ nguyên. Một subtype ép hai cạnh bằng nhau sẽ làm vỡ giả định đó.

## Sơ đồ minh họa

`BrokenSquare` là ví dụ vi phạm hợp đồng đặt chiều rộng độc lập của `Rectangle`. Trong thiết kế chung phù hợp, `Square` chỉ cùng thực hiện `Shape` và chia sẻ thao tác đọc `area()` với `Rectangle`.

```mermaid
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
    class Square {
        +area() int
    }
    Shape <|.. Rectangle
    Rectangle <|-- BrokenSquare : ví dụ vi phạm
    Shape <|.. Square
    note for BrokenSquare "setWidth đổi cả chiều cao"
```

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
