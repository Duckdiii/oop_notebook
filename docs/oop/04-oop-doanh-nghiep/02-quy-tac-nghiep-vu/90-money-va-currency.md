# 90. Money và currency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cộng 55 cent với 5 cent được 60 cent. Cộng 55 cent với 5 đồng thì không có nghĩa khi chưa quy đổi.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo số tiền 55 cent USD.
2. **Xử lý.** Kiểm đơn vị trước khi cộng. Khi tính 10% của 55 cent, làm tròn 5,5 lên 6 cent theo quy tắc của bài.
3. **Kết quả.** Cộng cùng USD được 60 cent; khoản khác loại tiền bị chặn.

**Hiểu theo cách này.** Money giữ cả số lượng và loại tiền. Minor unit là đơn vị nhỏ nhất được dùng để lưu, như cent.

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
    A["55 cent USD"]
    A --> B["Cộng cùng đơn vị: thêm 5 cent USD được 60 cent"]
    B --> C["Cộng khác đơn vị: thêm 5 VND bị từ chối"]
    C --> D["10% của 55 cent là 5,5 cent"]
    D --> E["HALF_UP làm tròn thành 6 cent USD"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Cộng Money cùng tiền tệ, từ chối đơn vị khác và kiểm cách làm tròn giảm giá tại ngưỡng nửa đơn vị nhỏ nhất.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Đối tượng giá trị `Money` giữ số tiền cùng đơn vị. Ví dụ 55 xu USD cộng 5 xu USD thành 60 xu USD. Một số tiền VND không thể cộng trực tiếp vào số tiền USD vì phép tính cần tỷ giá và quy tắc chuyển đổi riêng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo nhánh kiểm tra đơn vị trước khi cộng. Cùng USD đi vào phép cộng, còn khác đơn vị đi vào đường lỗi. Nhánh tính phần trăm cho thấy 10% của 55 xu là 5,5 xu và quy tắc của bài làm tròn thành 6 xu.

### Khi áp dụng

Có thể lưu số tiền bằng số nguyên theo đơn vị nhỏ nhất hoặc dùng `BigDecimal` để tính thập phân. Kiểu dấu phẩy động nhị phân có thể xấp xỉ số thập phân, nên cần quy định kiểu và cách làm tròn.

`BigDecimal.equals()` xét cả số chữ số thập phân, còn `compareTo()` có thể xem `1.0` và `1.00` bằng nhau về số. Nếu dùng kiểu này trong `Money`, chọn một quy tắc so sánh và băm nhất quán.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao cùng con số 5 nhưng USD và VND cho hai kết quả khác nhau khi cộng với USD?

**Đáp án.** Đơn vị là một phần của giá trị. Phép cộng trực tiếp trong bài chỉ nhận số tiền cùng đơn vị.

Đọc thêm. [Tài liệu BigDecimal của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html)

## Tình huống thực tế

Cửa hàng nhận thanh toán quốc tế. Tổng VND và USD phải được báo riêng cho tới khi có phép quy đổi với tỷ giá rõ ràng.

## Thực hành

Kiểm tra cộng cùng đơn vị, từ chối cộng khác đơn vị và làm tròn nhất quán tại ngưỡng giảm giá. [Bài tham khảo 90](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/90-money-currency)

## Lời giải Java từng bước

1. Giữ số tiền nguyên theo đơn vị nhỏ nhất cùng mã tiền tệ.
2. Từ chối cộng khác đơn vị và dùng phép cộng kiểm tràn.
3. Làm tròn giảm giá khi đổi từ `BigDecimal` về đơn vị nhỏ nhất.

[Mã Java](vi-du-java/Lesson090.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson090.java` từ thư mục gốc.

## Lỗi thường gặp

Xem cả hai số nguyên là cùng đơn vị sẽ cộng nhầm tiền. Giữ currency trong kiểu và làm tròn rõ tại bước chuyển về đơn vị nhỏ nhất.

---

[Bài trước · 89. State Pattern](89-state-pattern.md) · [Bài tiếp · 91. Idempotency](../03-nhat-quan-va-tich-hop/91-idempotency.md)
