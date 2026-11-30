# 81. Ubiquitous Language

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Báo cáo đang cộng tiền của một đơn đã hủy. Nhìn số thứ tự trạng thái không giúp biết có nên tính khoản đó không.

## Ví dụ từng bước

1. **Bắt đầu.** Có đơn đã thanh toán, đã giao và đã hủy.
2. **Xử lý.** Dùng countsAsRevenue() để nêu đúng quy tắc báo cáo: chỉ cộng đơn thanh toán và đơn đã giao.
3. **Kết quả.** Các đơn hợp lệ cộng thành 200. Một đơn hủy riêng đóng góp 0.

**Hiểu theo cách này.** Ngôn ngữ chung là dùng cùng tên và cùng ý nghĩa trong trao đổi nghiệp vụ, mã và kiểm thử.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Các đơn có nhiều trạng thái"] --> B["Áp tiêu chí countsAsRevenue"]
    B --> C["Chỉ cộng các đơn đủ điều kiện"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Diễn đạt tiêu chí doanh thu bằng tên trạng thái và kiểm tổng với đơn đã đặt, đã thanh toán, đã giao và đã hủy.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Ubiquitous language là bộ từ người làm nghiệp vụ và lập trình viên dùng chung trong một phạm vi. Tên `countsAsRevenue()` nói thẳng quy tắc của báo cáo doanh thu. Ví dụ của bài tính đơn đã thanh toán và đã giao, còn đơn đã hủy không được cộng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo các trạng thái đến câu hỏi có được tính doanh thu hay không. Dữ liệu ví dụ có các đơn đủ điều kiện cho tổng 200. Nếu chỉ có đơn hủy, đường tính cho 0. Dùng hai đầu ra đó để kiểm tra cách hiểu của nhóm.

### Khi áp dụng

Viết quy tắc bằng tên trạng thái hoặc phương thức nghiệp vụ. So sánh số thứ tự `ordinal()` có thể làm luật đổi theo thứ tự khai báo enum. Thêm trạng thái mới cần quyết định nó có được tính trước khi đưa vào báo cáo.

Một từ có thể có nghĩa khác ở nhóm khác. Trong phạm vi kế toán, tên và điều kiện phải phản ánh cách nhóm định nghĩa doanh thu. Báo cáo vận hành có thể đặt một câu hỏi khác về cùng đơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao `countsAsRevenue()` dễ kiểm tra hơn so sánh thứ tự enum?

**Đáp án.** Tên nói rõ quy tắc đang được áp dụng và có thể đối chiếu từng trạng thái với cách nhóm tính doanh thu.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Kế toán và nhóm phát triển thống nhất báo cáo này chỉ cộng đơn đã thanh toán hoặc đã giao. Một đơn bị hủy phải bị loại dù có giá trị cao.

## Thực hành

Viết quy tắc doanh thu bằng tên trạng thái và kiểm tra đơn đã hủy không được cộng. [Bài tham khảo 81](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/81-ubiquitous-language)

## Lời giải Java từng bước

1. Nêu rõ doanh thu trong ví dụ gồm tiền của đơn đã thanh toán hoặc đã giao.
2. Viết `countsAsRevenue` theo tên trạng thái nghiệp vụ.
3. Tính tổng có cả đơn đã hủy và xác nhận đơn đó không được cộng.

[Mã Java](vi-du-java/Lesson081.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson081.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng ordinal hoặc ngưỡng số cho trạng thái làm đổi thứ tự enum đổi luôn báo cáo. Dùng phương thức mang tên nghiệp vụ như countsAsRevenue và kiểm từng trạng thái.

---

[Bài trước · 80. Refactor một lớp ôm nhiều việc](../../03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/80-refactor-mot-lop-om-nhieu-viec.md) · [Bài tiếp · 82. Entity và value object theo ngữ cảnh](82-entity-va-value-object-theo-ngu-canh.md)
