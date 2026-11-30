# 83. Ranh giới aggregate

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chọn cụm vừa đủ để bảo vệ các quy tắc cần cập nhật nhất quán. Tham chiếu bằng mã có thể tránh kéo theo aggregate khác.

## Mục tiêu học

Đặt bất biến hạn mức ở aggregate Order và kiểm hai yêu cầu cạnh tranh chỉ có một yêu cầu thành công.

## Lý thuyết

Aggregate là ranh giới nhất quán của một nhóm thay đổi. Với đơn có hạn mức tổng, việc kiểm tổng và thêm dòng phải quan sát cùng trạng thái. Hai yêu cầu cạnh tranh có thể cùng đọc số cũ nếu ranh giới chỉ bao quanh bước ghi.

Bài đồng bộ trên mỗi instance `Order`, nên kiểm và tăng tổng kết thúc trong cùng một vùng khóa. Hai dòng 60 cùng vào một đơn giới hạn 100 chỉ chấp nhận một dòng. Hai đơn độc lập có hạn mức riêng nên không cần khóa chung.

`synchronized` chỉ phối hợp các luồng dùng cùng instance trong một tiến trình. Nếu nhiều tiến trình dùng cùng database, cần transaction tương ứng hoặc ghi có điều kiện và kiểm lại bất biến khi phiên bản xung đột. Chọn ranh giới nhỏ nhất vẫn bảo vệ được quy tắc.

### Cơ chế và hợp đồng

Tìm ranh giới bằng một bất biến phải đúng ngay sau lệnh. Nếu muốn giữ hạn mức của tổng đơn, root cần đọc và đổi các dòng đang tham gia tổng như một thay đổi nhất quán. Hai đơn độc lập không cùng tiêu thụ một hạn mức trừ khi miền có thêm quy tắc chung.

### Đối chiếu thiết kế

Ví dụ khóa theo từng instance. Hai giao dịch đọc cùng tổng cũ ở database cần condition theo version hoặc khóa đọc–ghi tại kho. Hạn mức của nhiều đơn có thể thuộc aggregate hạn mức riêng hoặc cần cách phối hợp khác. Dùng sự kiện chỉ khi luật cho phép nhất quán về sau, kèm chính sách bù khi không giữ được.

### Tự kiểm lý thuyết

**Câu hỏi.** Chia mỗi Line thành một aggregate độc lập thì root nào chịu trách nhiệm tổng đơn?

**Đáp án.** Cần một nơi bảo vệ hạn mức qua thao tác ghi nhất quán. Nếu mỗi dòng sửa độc lập mà không có cơ chế đó, việc chia đã làm mất bất biến tổng.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Phòng mua hàng cho hai nhân viên thêm dòng giá 60 vào cùng đơn có hạn mức 100. Các đơn riêng vẫn có thể nhận dòng độc lập.

## Sơ đồ minh họa

Một thứ tự chạy có thể xảy ra khi hai luồng dùng cùng `Order`. Lần đầu thêm được 60. Lần sau đọc tổng 60 và bị từ chối vì hạn mức 100. `synchronized` bao quanh cả phép kiểm lẫn cập nhật trên cùng instance.

```mermaid
sequenceDiagram
    participant A as Luồng A
    participant B as Luồng B
    participant O as Cùng một Order
    A->>O: add(60)
    Note over O: Giữ khóa, tổng 0 thành 60
    O-->>A: true
    B->>O: add(60)
    Note over O: Giữ khóa, tổng dự kiến 120 vượt 100
    O-->>B: false, tổng vẫn 60
```

## Thực hành

Đặt hạn mức tổng cho đơn. So sánh thêm vào hai đơn riêng và thêm đồng thời vào cùng một đơn. [Bài tham khảo 83](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/83-aggregate-boundary)

## Lời giải Java từng bước

1. Đặt bất biến hạn mức trên từng aggregate `Order`.
2. Dồn việc kiểm và tăng tổng trong cùng vùng khóa của mỗi đơn.
3. Gửi hai yêu cầu cùng lúc cho một đơn rồi thử cùng số tiền trên hai đơn độc lập.

[Mã Java](vi-du-java/Lesson083.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson083.java` từ thư mục gốc.

## Lỗi thường gặp

Tách bước kiểm tổng và bước ghi thành hai thao tác không bảo vệ cho phép cả hai cùng vượt hạn mức. Dùng khóa trong ví dụ hoặc giao dịch và điều kiện phiên bản ở kho dùng chung.

---

[Bài trước · 82. Entity và value object theo ngữ cảnh](82-entity-va-value-object-theo-ngu-canh.md) · [Bài tiếp · 84. Domain event và outbox](84-domain-event-va-outbox.md)
