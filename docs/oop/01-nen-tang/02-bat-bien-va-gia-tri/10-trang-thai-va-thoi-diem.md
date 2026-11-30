# 10. Trạng thái và thời điểm

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Vé hết hạn đúng 10:00. Máy quét cần biết có cho vào ở chính thời điểm đó không.

## Ví dụ từng bước

1. **Bắt đầu.** Chọn mốc hết hạn 10:00 UTC.
2. **Xử lý.** So thời điểm quét với mốc này. Quy tắc của bài chỉ nhận nếu còn sớm hơn.
3. **Kết quả.** Ngay trước 10:00 thì được vào. Đúng 10:00 và sau đó đều bị chặn.

**Hiểu theo cách này.** Instant là một mốc thời gian cụ thể. Dùng cùng mốc giúp các máy ở múi giờ khác nhau đưa ra cùng quyết định.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Vé hết hạn 10:00 UTC"] --> B["So giờ quét với hạn"]
    B --> C["Đúng 10:00 thì hết hạn"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Kiểm tra vé còn hiệu lực ngay trước hạn và hết hiệu lực ngay tại hoặc sau hạn bằng Instant.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Vé hết hạn lúc 10 giờ UTC. **Instant** là cách ghi một thời điểm trên cùng một trục thời gian. Máy ở hai múi giờ có thể hiển thị giờ khác nhau, nhưng vẫn so được với cùng một mốc.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trong sơ đồ, ô giữa hỏi lúc quét có sớm hơn lúc hết hạn không. `now.isBefore(expiresAt)` trả true ngay trước 10 giờ và false đúng 10 giờ. Vì vậy ô cuối ghi hết hạn ở chính mốc này. Đây là một lựa chọn nghiệp vụ khá phổ biến nhưng cần nêu rõ.

### Khi áp dụng

Cho người gọi truyền thời điểm quét giúp kiểm ba ca trước hạn, đúng hạn và sau hạn một cách lặp lại. Nếu yêu cầu là hết hạn cuối một ngày địa phương, xác định múi giờ của ngày đó rồi mới đổi ra instant để so.

Cách cấp mã vé là quy tắc khác với thời hạn vé. Bộ đếm `static` trong bài nguồn có thể cấp số trong một tiến trình. Nếu cần giữ mã qua lần khởi động lại hoặc nhiều máy cùng cấp, chọn nguồn định danh bền vững hơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu vé phải được nhận đúng 10 giờ, có thể giữ nguyên `isBefore` không?

**Đáp án.** Không. Phải đổi điều kiện cho phép bằng mốc và bổ sung phép thử đúng ranh giới đó.

## Tình huống thực tế

Cổng vào sự kiện đóng quyền quét vé lúc 10:00 UTC. Máy quét ở nhiều múi giờ cần áp dụng cùng một mốc.

## Thực hành

Chọn quy tắc hết hạn tại đúng mốc. Kiểm tra ngay trước, ngay tại và ngay sau mốc. [Bài tham khảo 10](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/10-ticket)

## Lời giải Java từng bước

1. Giữ thời điểm hết hạn bằng `Instant`.
2. Dùng `now.isBefore(expiresAt)` làm điều kiện còn hiệu lực.
3. Kiểm tra ngay trước, đúng mốc và ngay sau mốc.

[Mã Java](vi-du-java/Lesson010.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson010.java` từ thư mục gốc.

## Lỗi thường gặp

So chuỗi giờ địa phương hoặc dùng điều kiện bao gồm thời điểm hết hạn gây sai ở ranh giới. Truyền Instant của lượt quét và dùng isBefore.

---

[Bài trước · 09. Giá trị và tham chiếu](09-gia-tri-va-tham-chieu.md) · [Bài tiếp · 11. Composition và ủy quyền](../03-quan-he-va-tap-hop/11-composition-va-uy-quyen.md)
