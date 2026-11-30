# 79. Tiến hóa hợp đồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Client cũ chỉ gửi mã đơn. Client mới có thể chọn nhãn trên phiếu.

## Ví dụ từng bước

1. **Bắt đầu.** Gửi mã A mà không chọn nhãn.
2. **Xử lý.** Server dùng mặc định Order. Nếu client mới gửi Invoice thì chọn nhãn mới.
3. **Kết quả.** Client cũ vẫn nhận Order A. Client mới có thể nhận Invoice A.

**Hiểu theo cách này.** Tương thích hợp đồng nghĩa là các lối gọi cũ còn nhận hành vi mà trước đó chúng được hứa.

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
    A["Cùng gửi mã A"] --> Q{"Có gửi label?"}
    Q -->|Không| D["Dùng mặc định Order"]
    Q -->|Có, gửi Invoice| I["Dùng nhãn Invoice"]
    D --> O["Order A"]
    I --> N["Invoice A"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    O ~~~ MobileSpace
    N ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng fixture cũ và mới để xác nhận trường tùy chọn mới vẫn giữ mặc định cho client hiện có.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Tương thích ngược nghĩa là đầu vào cũ còn được hệ thống mới xử lý theo nghĩa mà người dùng cũ dựa vào. Ví dụ trước đây đơn `A` có nhãn mặc định `Order A`. Nếu thêm trường nhãn tùy chọn, dữ liệu cũ vẫn phải tạo được nhãn đó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo hai nhánh trên sơ đồ, bản ghi cũ thiếu nhãn đi qua giá trị mặc định để ra `Order A`. Đầu vào mới có nhãn `Invoice A` giữ lựa chọn đó. Hai đường cùng đưa dữ liệu về một mô hình mà phần sau hiểu được.

### Khi áp dụng

Giá trị mặc định cần giữ cả ý nghĩa hiển thị và cách hệ thống vận hành. Đọc được tệp là tương thích cú pháp. Trả đúng nhãn người dùng cũ đã trông đợi là tương thích hành vi.

Kiểm thử với mẫu dữ liệu từ phiên bản cũ. Nếu yêu cầu mới làm thay đổi ý nghĩa bắt buộc của một trường, cân nhắc phiên bản hợp đồng hoặc bước di chuyển thay vì để mặc định đoán thay.

### Tự kiểm lý thuyết

**Câu hỏi.** Thêm trường nhãn tùy chọn thì kiểm tra trường hợp cũ bằng cách nào?

**Đáp án.** Đọc lại bản ghi `A` thiếu nhãn và kiểm tra kết quả vẫn là `Order A`.

## Tình huống thực tế

API xuất đơn thêm nhãn tùy chọn cho client mới. Client in hóa đơn cũ vẫn cần cùng nội dung khi không gửi nhãn.

## Thực hành

Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

## Lời giải Java từng bước

1. Chốt fixture request cũ chứa ID và cách phản hồi cũ.
2. Đọc thêm trường tùy chọn với mặc định tương thích.
3. Kiểm tra request cũ, request mới có mặc định và request chủ động thay đổi tùy chọn.

[Mã Java](vi-du-java/Lesson079.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson079.java` từ thư mục gốc.

## Lỗi thường gặp

Thay mặc định cùng lúc thêm trường tạo lỗi dù request cũ vẫn biên dịch. So phản hồi cũ và mới bằng fixture có và không có trường thêm.

---

[Bài trước · 78. Ánh xạ DTO](78-anh-xa-dto.md) · [Bài tiếp · 80. Refactor một lớp ôm nhiều việc](80-refactor-mot-lop-om-nhieu-viec.md)
