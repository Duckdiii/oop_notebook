# 83. Ranh giới aggregate

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai người cùng thử thêm một dòng giá 60 vào đơn có hạn mức 100.

## Ví dụ từng bước

1. **Bắt đầu.** Đơn bắt đầu ở tổng 0 và hai luồng cùng tham gia.
2. **Xử lý.** Mỗi lần thêm giữ khóa khi kiểm và cập nhật. Lần thắng ghi 60; lần sau thấy nếu thêm nữa sẽ thành 120.
3. **Kết quả.** Chỉ một lần thành công, tổng cuối là 60.

**Hiểu theo cách này.** Ranh giới aggregate gom phần dữ liệu cần kiểm và đổi cùng nhau để giữ một quy tắc, ở đây là hạn mức đơn.

## Sơ đồ minh họa

Một thứ tự chạy có thể xảy ra khi hai luồng dùng cùng `Order`. Lần đầu thêm được 60. Lần sau đọc tổng 60 và bị từ chối vì hạn mức 100. `synchronized` bao quanh cả phép kiểm lẫn cập nhật trên cùng instance.

```mermaid
---
config:
  sequence:
    width: 68
    actorMargin: 16
    diagramMarginX: 8
    diagramMarginY: 12
    noteMargin: 4
    boxMargin: 4
    boxTextMargin: 3
    mirrorActors: false
    bottomMarginAdj: 100
    wrap: true
---
sequenceDiagram
    participant A as Luồng A
    participant B as Luồng B
    participant O as Order
    A->>O: add(60)
    Note over O: Khóa: 0 → 60
    O-->>A: true
    B->>O: add(60)
    Note over O: 120 > 100
    O-->>B: false, giữ 60
```

## Mục tiêu học

Đặt bất biến hạn mức ở aggregate Order và kiểm hai yêu cầu cạnh tranh chỉ có một yêu cầu thành công.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Invariant, hay bất biến nghiệp vụ, là điều kiện phải đúng sau mọi thao tác được chấp nhận. Với một `Order`, tổng được giữ dưới hoặc bằng 100. Aggregate root là điểm thao tác chung, giúp kiểm tra và cập nhật tập dữ liệu cần bảo vệ trong một lần.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ tuần tự xét hai lần thêm 60 vào cùng đối tượng. Lần đầu đọc tổng 0 và chấp nhận. Lần sau đọc tổng 60, thấy 120 vượt giới hạn nên từ chối. Kết quả là `true` rồi `false` khi hai lần đi theo thứ tự đó.

### Khi áp dụng

Với một đối tượng Java, khóa như `synchronized` có thể giữ bước đọc, kiểm tra và cập nhật liền nhau cho cùng khóa. Nếu kiểm tra ngoài khóa, cả hai luồng có thể cùng đọc 0.

Hai đối tượng Java nạp từ cùng dòng dữ liệu có thể dùng hai khóa riêng. Khi nhiều phiên ghi cùng đơn, cần cơ chế ở kho dữ liệu, ví dụ cập nhật có điều kiện theo phiên bản trong Bài 92.

### Tự kiểm lý thuyết

**Câu hỏi.** Sao hai đối tượng Java khác nhau đều có thể chấp nhận thêm 60?

**Đáp án.** Mỗi đối tượng có trạng thái và khóa riêng. Chúng chưa tạo ra một quyết định chung cho bản ghi trong kho.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Phòng mua hàng cho hai nhân viên thêm dòng giá 60 vào cùng đơn có hạn mức 100. Các đơn riêng vẫn có thể nhận dòng độc lập.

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
