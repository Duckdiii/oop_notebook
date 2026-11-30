# 72. Builder cho cấu hình phức tạp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn có thể bật lời nhắc gia hạn, nhưng nhắc sau ngày kết thúc là vô nghĩa.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Builder cho gói có ngày kết thúc đã biết.
2. **Xử lý.** Thử build với ngày nhắc đúng hạn và thử ngày sau hạn.
3. **Kết quả.** Ngày đúng hạn hợp lệ. Ngày sau hạn bị từ chối khi tạo Plan.

**Hiểu theo cách này.** Builder gom dữ liệu đang nhập. Đối tượng được tạo cần kiểm các trường khi đặt cạnh nhau.

## Sơ đồ minh họa

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    B["Builder nhận ngày kết thúc và ngày nhắc tùy chọn"] --> C["build tạo Plan và kiểm hai ngày"]
    C -->|Không nhắc hoặc nhắc đúng hạn| O["Tạo Plan thành công"]
    C -->|Nhắc sau hạn| E["Từ chối tạo Plan"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    O ~~~ MobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dựng gói có tùy chọn ngày nhắc và kiểm trường hợp ngày đúng hạn hoặc sau hạn.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Builder là đối tượng thu thập các lựa chọn trước khi tạo kết quả. Với `Plan`, người gọi cung cấp ngày kết thúc và có thể đặt nhắc lịch. Quy tắc chỉ kiểm tra được trọn vẹn khi biết cả ngày nhắc lẫn ngày kết thúc.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, builder nhận từng giá trị rồi `build()` đưa chúng đến nơi kiểm tra. Không đặt nhắc lịch vẫn hợp lệ. Nhắc đúng ngày kết thúc hợp lệ. Nhắc sau ngày kết thúc đi vào nhánh từ chối.

### Khi áp dụng

Giữ kiểm tra chéo ở chỗ tạo `Plan` để mọi đường tạo đều áp dụng cùng luật. Các phương thức builder có thể kiểm tra sớm từng giá trị đơn lẻ nếu phản hồi đó hữu ích.

Builder giúp đọc tên từng lựa chọn khi có nhiều tùy chọn. Với ít tham số có nghĩa rõ, constructor hoặc factory có tên phù hợp có thể dễ theo dõi hơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Đặt ngày nhắc trước khi đặt ngày kết thúc có nhất thiết là lỗi không?

**Đáp án.** Có thể thu thập theo thứ tự đó. Khi tạo `Plan` mới đối chiếu hai giá trị với quy tắc hạn.

## Tình huống thực tế

Người dùng cấu hình gói dùng thử với hạn kết thúc và có thể bật nhắc gia hạn vào một ngày trước đó.

## Thực hành

Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

## Lời giải Java từng bước

1. Để builder giữ ngày kết thúc và lịch nhắc tùy chọn.
2. Buộc xác thực tổ hợp ngày ở constructor của giá trị cuối.
3. Tạo gói hợp lệ và thử lịch nhắc sau ngày kết thúc.

[Mã Java](vi-du-java/Lesson072.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson072.java` từ thư mục gốc.

## Lỗi thường gặp

Kiểm mỗi ngày riêng mà bỏ quy tắc giữa hai ngày. Kiểm toàn bộ tổ hợp trong constructor của đối tượng cuối để mọi cách khởi tạo đều an toàn.

---

[Bài trước · 71. Aggregate Root](71-aggregate-root.md) · [Bài tiếp · 73. Bất biến và with-method](73-bat-bien-va-with-method.md)
