# 55. Thực hành tổng hợp hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kết hợp bất biến, đa hình, cổng lưu trữ và Clock trong một luồng có thể chạy bằng bộ nhớ.

## Mục tiêu học

Ghép đơn nháp, policy giá, repository và Clock thành luồng xác nhận rồi kiểm tra đơn rỗng và sửa sau xác nhận.

## Lý thuyết

Một ứng dụng đặt hàng nhỏ có thể ghép giá trị bất biến, hành động miền, một policy và cổng lưu. Đơn nháp giữ dữ liệu đủ để kiểm số tiền. Khi xác nhận, đơn tính tổng và kiểm giá sau giảm trước khi tạo snapshot đã chốt.

Ứng dụng phối hợp việc tạo nháp, thêm dòng, xác nhận và lưu. `Clock` cung cấp thời điểm và policy cho phép đổi cách tính mà không đưa I/O vào phép định giá. Kho bộ nhớ quan sát snapshot đã được xác nhận.

Thử đơn rỗng, dòng không hợp lệ và thêm sau xác nhận để kiểm các bất biến độc lập. Commit ra database, idempotency và xử lý cạnh tranh là các bước mở rộng. Dự án tổng hợp đặt các yêu cầu đó ở một ranh giới khác với logic tại lớp.

### Cơ chế và hợp đồng

Luồng đi qua các vai trò rõ: dòng hàng giữ giá trị, đơn giữ bất biến và trạng thái, policy cung cấp cách tính, application service điều phối và repository lưu. `Clock` đặt thời gian ở thời điểm đã xác định. Một lỗi ở validation phải xảy ra trước thao tác lưu đã xác nhận.

### Đối chiếu thiết kế

Chạy ví dụ theo đường số cụ thể. Tổng 200 + 100 là 300, giảm 10% còn 270. Sau xác nhận, không thể thêm dòng qua API của snapshot. Nếu policy trả tiền âm hoặc hơn tổng, service phải từ chối thay vì lưu một đơn có giá sai.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi thêm policy giảm theo ngưỡng, nên kiểm biên nào ngoài một đơn đạt ngưỡng?

**Đáp án.** Kiểm ngay dưới và đúng ngưỡng, khoản giảm vượt tổng, đơn rỗng và trạng thái sau lỗi. Như vậy biết luật giá và bất biến đơn đều được giữ.

## Tình huống thực tế

Một cửa hàng áp dụng giảm giá khi chốt đơn, sau đó giữ bản đã xác nhận để đối soát số tiền và thời điểm.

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
