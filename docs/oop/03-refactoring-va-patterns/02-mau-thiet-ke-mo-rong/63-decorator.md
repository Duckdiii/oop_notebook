# 63. Decorator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn tra cùng một mã hai lần. Lần thứ hai đã có kết quả trong cache.

## Ví dụ từng bước

1. **Bắt đầu.** Đặt bộ đếm ở ngoài cache trong cấu hình A.
2. **Xử lý.** Đặt bộ đếm ở trong cache trong cấu hình B. Lần thứ hai cache trả kết quả sẵn nên không gọi vào trong.
3. **Kết quả.** A đếm 2 lượt người dùng hỏi. B đếm 1 lượt phải hỏi nguồn.

**Hiểu theo cách này.** Decorator là lớp bọc thêm hành vi như đếm lượt. Thứ tự bọc cho biết ta đang đo việc gì.

## Sơ đồ minh họa

Đọc hai nhánh từ trên xuống. Với hai lượt tra cùng khóa, đo ở ngoài cache đếm cả hai lượt. Đo ở trong cache chỉ đếm lượt mà cache phải gọi nguồn.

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
    A["Bên gọi tra cùng khóa hai lần"]
    A -->|Đo ở ngoài cache| B["measured đếm 2"]
    B --> C["cached"]
    C -->|Chỉ khi cache miss| D["source"]
    A -->|Đo ở trong cache| E["cached"]
    E -->|Chỉ khi cache miss| F["measured đếm 1"]
    F --> G["source"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    G ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Lắp decorator đo lượt gọi và cache theo hai thứ tự, rồi giải thích vì sao số đo lần lượt là 2 và 1.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Decorator là đối tượng bọc một đối tượng khác có cùng hợp đồng để thêm hành vi. Bộ nhớ đệm giữ lần đọc trước, còn bộ đếm đo số lần đối tượng bên trong được gọi. Đổi thứ tự lớp bọc làm thay đổi ý nghĩa của số đo.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ có hai đường đi. Khi bộ đo ở ngoài cache, hai lời gọi đều qua bộ đo nên số đếm là 2. Khi cache ở ngoài, lần thứ hai được trả ngay từ cache nên bộ đo bên trong chỉ đếm 1 lần.

### Khi áp dụng

Đọc đường gọi từ lớp ngoài vào trong, rồi đọc kết quả đi ngược ra ngoài. Trên đường có cache, chỉ lần chưa có dữ liệu mới đi đến nguồn. Nhờ giữ cùng hợp đồng, có thể lắp hoặc gỡ lớp bọc mà phía gọi vẫn dùng một cách đọc.

Ngay khi đặt tên chỉ số, xác định muốn đo số yêu cầu đến hay số lần thật sự đọc nguồn. Dùng cùng hai yêu cầu để kiểm tra thứ tự lắp khi thay cấu hình.

### Tự kiểm lý thuyết

**Câu hỏi.** Muốn đo số lần phải đọc nguồn, đặt bộ đo ở đâu?

**Đáp án.** Đặt bên trong cache và trước nguồn để lần cache trả sẵn không qua bộ đo.

## Tình huống thực tế

Nhóm vận hành muốn phân biệt số lượt truy cập tổng với số lượt thật sự xuống kho dữ liệu để xem cache giúp được bao nhiêu.

## Thực hành

Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

## Lời giải Java từng bước

1. Cài hai decorator tuân cùng hợp đồng: cache và đo số lượt gọi.
2. Lắp bộ đo ngoài cache rồi đảo thứ tự lắp.
3. Gọi cùng khóa hai lần và kiểm tra bộ đo lần lượt thấy hai lượt và một lượt.

[Mã Java](vi-du-java/Lesson063.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson063.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn thứ tự bọc theo thói quen có thể đếm sai đại lượng cần đo. Gọi lặp cùng khóa để xác định bộ đo đang ở trước hay sau cache.

---

[Bài trước · 62. Handler registry](62-handler-registry.md) · [Bài tiếp · 64. Null Object](64-null-object.md)
