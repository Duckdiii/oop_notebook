# 70. Test seam

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chương trình cũ xuất báo cáo ra một đích khó đọc trong test. Ta muốn kiểm văn bản mà chưa đổi cách trình bày.

## Ví dụ từng bước

1. **Bắt đầu.** Chọn đầu ra mong đợi Order;ABC của mã cũ.
2. **Xử lý.** Đưa Output vào hàm export. Trong test, đích nhận là một danh sách.
3. **Kết quả.** Test đọc đúng Order;ABC trong danh sách mà không chạy I/O thật.

**Hiểu theo cách này.** Test seam là điểm nhỏ cho phép thay một cộng tác viên để quan sát hành vi cần kiểm.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Kỳ vọng đầu ra cũ"] --> B["Thay đích Output trong test"]
    B --> C["Thu được cùng văn bản"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo chỗ nối Output và chứng minh định dạng xuất ra vẫn giống hành vi cũ bằng một kỳ vọng chung.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Test seam là điểm cho phép thay một cộng tác viên lúc kiểm thử trong khi vẫn chạy phần logic cần kiểm tra. Khi in đơn, phần cần giữ là cách tạo dòng `Order;ABC`. Điểm có thể thay là nơi dòng đó được gửi tới.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, luồng cũ gắn trực tiếp với nơi xuất. Sau khi thêm `Output`, luồng vẫn tạo cùng chuỗi, rồi một đối tượng xuất thật hoặc đối tượng ghi lại kết quả nhận chuỗi. Quan sát nội dung nhận được ở cả hai đường.

### Khi áp dụng

Truyền `Output` từ ngoài giúp kiểm tra đầu ra mà không phụ thuộc cửa sổ terminal. Viết phép thử quan sát cùng giá trị trước và sau khi thay cấu trúc.

Nếu thay luôn phần tạo nội dung bằng một đối tượng trả sẵn, phép thử sẽ mất khả năng phát hiện lỗi định dạng. Chỉ thay ranh giới xuất, nơi kiểm tra cần kiểm soát hoặc quan sát.

### Tự kiểm lý thuyết

**Câu hỏi.** Nên thay phần nào để kiểm thử đúng dòng `Order;ABC`?

**Đáp án.** Thay nơi nhận dòng. Mã tạo nội dung phải chạy thật.

## Tình huống thực tế

Một job báo cáo cũ ghi ra đích khó quan sát trong test. Chuyển đích qua hợp đồng mỏng giúp chụp kết quả mà không cần đổi định dạng.

## Thực hành

Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

## Lời giải Java từng bước

1. Chốt chuỗi đầu ra bằng test hành vi của bản cũ.
2. Tạo seam `Output` để viết vào đích thay thế rồi tách phần xuất.
3. Thu đầu ra sau khi tách và dùng lại cùng kỳ vọng.

[Mã Java](vi-du-java/Lesson070.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson070.java` từ thư mục gốc.

## Lỗi thường gặp

Viết lại toàn bộ lớp trước khi chốt hành vi có thể phá output mà test không phát hiện. Ghi kỳ vọng cũ rồi tách điểm gọi I/O nhỏ nhất.

---

[Bài trước · 69. Temporal coupling](69-temporal-coupling.md) · [Bài tiếp · 71. Aggregate Root](../04-vong-doi-va-ranh-gioi/71-aggregate-root.md)
