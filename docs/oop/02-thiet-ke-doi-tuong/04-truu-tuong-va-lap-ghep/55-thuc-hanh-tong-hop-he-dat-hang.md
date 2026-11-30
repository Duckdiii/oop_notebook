# 55. Thực hành tổng hợp hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một đơn có hai dòng, tổng 300, và được áp dụng giảm 10%.

## Ví dụ từng bước

1. **Bắt đầu.** Checkout nhận danh sách giá, chính sách giảm, đồng hồ và kho lưu.
2. **Xử lý.** Đơn nháp nhận các dòng. Khi xác nhận, chính sách tính số phải trả từ tổng 300.
3. **Kết quả.** Đơn được lưu với giá 270. Đơn rỗng bị chặn, đơn đã xác nhận không thêm dòng được.

**Hiểu theo cách này.** Luồng đặt hàng phối hợp nhiều vai trò. Đơn giữ luật, chính sách tính giá, checkout điều phối và repository lưu.

## Sơ đồ minh họa

Checkout điều phối việc tạo đơn nháp, thêm dòng, gọi policy lúc xác nhận và lưu kết quả. Khi xác nhận ném lỗi, luồng dừng trước `Repository.save()`. Sơ đồ tập trung vào bước xác nhận với các dòng đã thêm hợp lệ.

```mermaid
sequenceDiagram
    participant C as Bên gọi
    participant A as Checkout
    participant O as Order
    participant P as Chính sách giá
    participant R as Repository
    C->>A: place(id, lines)
    A->>O: Tạo Order nháp với thời điểm từ Clock
    loop Thêm từng dòng hợp lệ
        A->>O: addLine(amount)
        O-->>A: Snapshot nháp mới
    end
    A->>O: confirm(pricePolicy)
    alt Đơn rỗng
        O-->>A: Ngoại lệ trước khi gọi policy
        A-->>C: Yêu cầu thất bại, chưa lưu
    else Đơn có dòng hàng
        O->>P: applyAsLong(total)
        P-->>O: Giá phải trả
        alt Giá hợp lệ
            O-->>A: Order đã xác nhận
            A->>R: save(order)
            A-->>C: Order đã xác nhận
        else Giá ngoài khoảng
            O-->>A: Ngoại lệ
            A-->>C: Yêu cầu thất bại, chưa lưu
        end
    end
```

## Mục tiêu học

Ghép đơn nháp, policy giá, repository và Clock thành luồng xác nhận rồi kiểm tra đơn rỗng và sửa sau xác nhận.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một lượt đặt đơn cần giá, kiểm hợp lệ và lưu. **Đơn hàng** giữ luật về dòng và trạng thái. **Policy giá** giữ cách tính. **Checkout** phối hợp cả lượt gọi. **Repository** nhận đơn hợp lệ để lưu.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trong hình trình tự, checkout tạo đơn nháp, thêm từng dòng rồi yêu cầu Order xác nhận. Nếu đơn rỗng thì dừng trước policy. Nếu có dòng, policy tính trên tổng 300 và cho 270. Chỉ khi kết quả hợp lệ mới gọi save.

### Khi áp dụng

Đặt Clock ở bên ngoài rồi truyền vào để test được thời điểm. Tách phép tính giá khỏi I/O để có thể thử các ngưỡng khác nhau. Sau xác nhận, snapshot được lưu không cho thêm dòng qua lệnh của đơn.

Kiểm cả đường đúng và đường lỗi: đơn rỗng chưa được lưu, khoản giảm ngoài miền không làm xuất hiện đơn nửa vời. Bài dùng kho bộ nhớ. Khi ghi vào database hoặc xử lý cùng khóa nhiều lần, cần thêm cơ chế riêng.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi đổi cách giảm giá, có cần sửa Repository không?

**Đáp án.** Không nếu dữ liệu và hợp đồng lưu vẫn giống. Thay policy rồi kiểm lại biên của phép tính.

## Tình huống thực tế

Một cửa hàng áp dụng giảm giá khi chốt đơn, sau đó giữ bản đã xác nhận để đối soát số tiền và thời điểm.

## Thực hành

Chạy rồi mở rộng [dự án Java](../../05-du-an-dat-hang/README.md). Thêm một chính sách giảm giá và kiểm tra cả đơn rỗng lẫn thao tác sau xác nhận. [Bài tham khảo 55](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/55-capstone-order-system)

## Lời giải Java từng bước

1. Tạo đơn nháp và thêm từng dòng qua hành động có kiểm tra số tiền.
2. Tiêm policy tính giá, repository và đồng hồ vào dịch vụ, rồi xác nhận và lưu snapshot.
3. Kiểm tra giảm giá, ngày đặt, đơn rỗng và việc khóa chỉnh sửa sau xác nhận.

[Mã Java](vi-du-java/Lesson055.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson055.java` từ thư mục gốc.

## Lỗi thường gặp

Lưu đơn trước khi kiểm đơn rỗng hoặc kiểm mức giảm có thể để lại trạng thái dở dang. Chỉ ghi snapshot sau khi quy tắc đã qua kiểm tra và dùng Clock cố định trong test.

---

[Bài trước · 54. Lỗi miền mang ngữ cảnh](54-loi-mien-mang-ngu-canh.md) · [Bài tiếp · 56. Single Responsibility](../../03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/56-single-responsibility.md)
