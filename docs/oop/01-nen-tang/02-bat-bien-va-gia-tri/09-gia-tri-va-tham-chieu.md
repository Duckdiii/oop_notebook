# 09. Giá trị và tham chiếu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn viết “50.000 VND” lên hai tờ giấy riêng. Hai tờ giấy khác nhau nhưng cùng ghi một giá trị.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo hai đối tượng Money cùng số tiền 50.000 và cùng đơn vị VND.
2. **Xử lý.** Dùng == để hỏi có phải cùng một đối tượng. Dùng equals để hỏi số tiền và đơn vị có giống nhau.
3. **Kết quả.** == trả false, equals trả true. HashSet giữ một giá trị.

**Hiểu theo cách này.** Tham chiếu trả lời “có phải cùng một object?”. So giá trị trả lời “nội dung có bằng nhau?”.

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
    A["Hai Money khác nhau cùng ghi 50.000 VND"]
    A -->|So bằng ==| B["false: khác đối tượng"]
    A -->|So bằng equals| C["true: cùng giá trị"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dự đoán kết quả của ==, equals và HashSet với hai object cùng giá trị tiền được tạo riêng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Tạo hai đối tượng cùng ghi 50.000 VND. **Cùng tham chiếu** nghĩa là hai biến chỉ đúng một đối tượng. **Bằng theo giá trị** nghĩa là nội dung cần so giống nhau, dù hai đối tượng được tạo riêng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ rẽ thành hai câu hỏi. Với `==`, Java kiểm có cùng đối tượng không nên trả false. Với `equals`, record so số tiền và đơn vị nên trả true. Nếu đơn vị đổi thành USD, cùng con số không còn là cùng giá trị.

### Khi áp dụng

`hashCode()` tạo một số hỗ trợ map hoặc set khoanh vùng tìm kiếm. Hai đối tượng bằng nhau phải có cùng số băm để được tìm trong cùng vùng. Nếu hai đối tượng khác nhau vô tình có cùng số băm, `equals` vẫn phân biệt được.

Record `Money` dùng cả hai thành phần khi so. Nếu biểu diễn tiền bằng `BigDecimal`, lưu ý `1.0` và `1.00` có thể nằm ở cùng giá trị số học nhưng khác nhau theo `equals` vì số chữ số sau dấu thập phân khác.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao thêm hai bản 50.000 VND vào HashSet chỉ còn một phần tử?

**Đáp án.** HashSet thấy chúng bằng nhau theo nội dung và dùng mã băm nhất quán để nhận ra bản đã có.

Đọc thêm. [Hợp đồng Object trong Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Object.html)

## Tình huống thực tế

Ứng dụng tổng hợp giá khuyến mãi từ hai tệp cần lọc trùng theo cả số tiền lẫn loại tiền.

## Thực hành

Tạo hai khoản VND bằng nhau từ hai lần tạo riêng. Hai tham chiếu khác nhau và HashSet chỉ giữ một giá trị. [Bài tham khảo 09](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/09-money)

## Lời giải Java từng bước

1. Biểu diễn tiền bằng `record Money` chứa số tiền và đơn vị.
2. Dùng `==` để so tham chiếu và `equals` để so các thành phần.
3. Dùng `HashSet` để xác nhận hai giá trị bằng nhau chỉ xuất hiện một lần.

[Mã Java](vi-du-java/Lesson009.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson009.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng == để so object sẽ bỏ qua các bản tạo riêng. Định nghĩa equals theo nội dung và giữ hashCode dùng cùng các thành phần.

---

[Bài trước · 08. Mã và dữ liệu mô tả](08-ma-va-du-lieu-mo-ta.md) · [Bài tiếp · 10. Trạng thái và thời điểm](10-trang-thai-va-thoi-diem.md)
