# 96. Event sourcing

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Event sourcing dùng chuỗi sự kiện làm nguồn trạng thái có thẩm quyền. Ghi version, hỗ trợ replay và định nghĩa tương thích dữ liệu sự kiện.

## Mục tiêu học

Replay chuỗi sự kiện theo version để dựng snapshot và kiểm projection gặp sự kiện lặp chỉ áp dụng một lần.

## Lý thuyết

Event sourcing lưu dòng sự kiện làm nguồn có thẩm quyền. Trạng thái được dựng lại bằng cách áp dụng sự kiện theo thứ tự của stream. Mô hình này khác với lưu trạng thái hiện tại rồi phát vài sự kiện thông báo.

Ví dụ replay kiểm sequence liền kề rồi áp dụng delta để dựng số lượng. Projection có thể đọc lại cùng event. Mã sự kiện giúp phía đọc tránh áp dụng tác dụng thêm lần nữa, độc lập với quy tắc thứ tự của stream gốc.

Một snapshot có thể giảm số sự kiện cần replay nếu gắn đúng version. Cần quy định tiến hóa schema sự kiện, checkpoint của projection và cách phục hồi khi replay lỗi. Đây là chi phí nên cân nhắc nếu lịch sử đầy đủ hoặc khả năng dựng lại thực sự cần thiết.

### Cơ chế và hợp đồng

Command xét trạng thái đã dựng và đề xuất event mới. Hàm apply dùng event đã lưu để cập nhật snapshot mà không gọi I/O hay áp lại luật ở phiên bản hiện tại. Khi giao lặp, projection dùng event ID hoặc checkpoint phù hợp. Stream thể hiện thứ tự theo version chứ không dựa vào timestamp.

### Đối chiếu thiết kế

Nếu thêm trường vào event, reader cần hiểu bản cũ hoặc chuyển đổi khi replay. Snapshot là tối ưu có thể dựng lại. Với ghi cạnh tranh, append cần expected stream version. Dùng event store khi cần lịch sử làm nguồn sự thật, thay vì áp dụng chỉ vì ứng dụng phát event tích hợp.

### Tự kiểm lý thuyết

**Câu hỏi.** Trong replay đơn cũ, có nên gọi lại dịch vụ thanh toán hoặc áp luật giảm giá mới không?

**Đáp án.** Không. Apply chỉ tái hiện điều đã ghi. Gọi I/O hoặc luật mới sẽ làm lịch sử đổi kết quả và có thể lặp tác dụng phụ.

Đọc thêm. [Event sourcing trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/event-sourcing)

## Tình huống thực tế

Một nhóm cần dựng lại số lượng đặt tại một version để đối soát. Projection có thể đọc lại một đoạn sau khi khởi động lại.

## Sơ đồ minh họa

Cùng chuỗi sự kiện phục vụ hai mục tiêu. `replay` áp dụng theo `sequence` để dựng snapshot. Projection có quy tắc riêng là bỏ qua event ID đã thấy khi nhận giao lặp.

```mermaid
flowchart LR
    E["Dòng sự kiện đã lưu"] --> R["replay kiểm sequence liền kề"]
    R -->|Đúng thứ tự| S["Snapshot version và quantity"]
    R -->|Sai thứ tự| F["Từ chối dựng snapshot"]
    E --> P["Projection.accept"]
    P --> Q{"Đã thấy event ID?"}
    Q -->|Có| N["Bỏ lượt lặp"]
    Q -->|Không| U["Cộng delta và nhớ ID"]
```

## Thực hành

Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

## Lời giải Java từng bước

1. Dùng event có số thứ tự và chỉ chấp nhận replay liên tục để dựng trạng thái.
2. Áp dụng phép thay đổi của từng event lên snapshot mới.
3. Dùng mã event để projection bỏ lượt đọc trùng và thử một luồng thiếu sự kiện.

[Mã Java](vi-du-java/Lesson096.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson096.java` từ thư mục gốc.

## Lỗi thường gặp

Lấy timestamp thay cho sequence có thể làm đảo thứ tự khi mốc trùng. Kiểm phiên bản liên tục khi replay và lưu định danh event đã áp dụng cho projection lâu bền.

---

[Bài trước · 95. CQRS ở mức đơn giản](95-cqrs-o-muc-don-gian.md) · [Bài tiếp · 97. Saga và bù trừ](97-saga-va-bu-tru.md)
