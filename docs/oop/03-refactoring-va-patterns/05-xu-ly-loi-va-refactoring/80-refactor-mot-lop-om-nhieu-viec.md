# 80. Refactor một lớp ôm nhiều việc

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn muốn test công thức giá mà chưa cần mở kho lưu và dịch vụ thông báo.

## Ví dụ từng bước

1. **Bắt đầu.** Chạy checkout cũ cho tổng 100 và ghi nhận đầu ra lẫn thứ tự gọi.
2. **Xử lý.** Tách price() để có thể chạy giá riêng. Checkout vẫn gọi lưu rồi thông báo.
3. **Kết quả.** Giá riêng cho cùng kết quả mà không làm I/O. Checkout đầy đủ cho thứ tự hiệu ứng như cũ.

**Hiểu theo cách này.** Refactoring là đổi cách tổ chức bên trong và chứng minh hành vi quan sát được vẫn giữ nguyên.

## Sơ đồ minh họa

Đường A mô tả mã trước khi tách. Đường B đưa phép tính vào `price()`. Luồng checkout vẫn lưu trước khi gửi thông báo, còn bài kiểm tra giá gọi riêng `price()` và không làm I/O.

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
    A["Trước: checkout tự tính giá"]
    B["Sau: checkout gọi price"]
    A --> C["Cùng đầu vào 100, cùng giá sau giảm"]
    B --> C
    C --> D["Cả hai đều lưu rồi thông báo"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

So đầu ra và thứ tự I/O trước, sau khi tách phép tính giá khỏi bước lưu và thông báo.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Refactoring là đổi cách tổ chức mã trong khi giữ hành vi người dùng có thể quan sát. Tách cách tính giảm giá ra khỏi luồng lưu đơn giúp đọc công thức dễ hơn. Giá đầu vào 100 vẫn cho cùng giá sau giảm theo quy tắc hiện có.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

So hai đường trên sơ đồ. Luồng cũ tính giá rồi lưu và báo. Luồng mới gọi phần tính giá đã tách, sau đó vẫn lưu trước và báo sau. Cả kết quả giá và thứ tự tác động đều là thứ cần đối chiếu.

### Khi áp dụng

Kiểm thử đặc tả hành vi hiện tại dùng ví dụ đã biết để ghi nhận kết quả trước khi sửa. Kiểm tra cả thứ tự lưu rồi mới gửi, vì đổi thứ tự có thể làm phía ngoài nhận tin về đơn chưa được lưu.

Hàm tính giá thuần chỉ dùng dữ liệu đầu vào và trả giá. Để thao tác lưu và gửi ở luồng điều phối giúp thử nhiều trường hợp giá mà không cần dựng kho hay bộ gửi.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao so giá sau giảm vẫn chưa đủ?

**Đáp án.** Thứ tự lưu và thông báo cũng quan sát được. Bản mới cần giữ cả kết quả giá và thứ tự đó.

Đọc thêm. [Refactoring của Martin Fowler](https://martinfowler.com/books/refactoring.html)

## Tình huống thực tế

Một dịch vụ checkout khó test giá vì mỗi lần tính đều cần kho lưu và hệ thống gửi tin. Tách phần tính giúp thử quy tắc giá riêng.

## Thực hành

Dùng [dự án đặt hàng](../../05-du-an-dat-hang/README.md) để thử thêm adapter hoặc policy. Ghi trước và sau số phép gọi I/O cần cho test tính tiền. [Bài tham khảo 80](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/80-capstone-refactor)

## Lời giải Java từng bước

1. Ghi lại kết quả của lớp ôm tính giá, lưu đơn và thông báo.
2. Tách `price()` thành phép tính thuần rồi giữ orchestration trong dịch vụ.
3. Chạy lại checkout và dùng bộ đếm để so I/O của riêng phép tính trước và sau.

[Mã Java](vi-du-java/Lesson080.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson080.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ đo giảm số dòng hoặc gọi I/O sau refactor có thể bỏ qua thay đổi hành vi. Giữ cùng kiểm thử đầu ra, thứ tự hiệu ứng và đo phần tính độc lập.

---

[Bài trước · 79. Tiến hóa hợp đồng](79-tien-hoa-hop-dong.md) · [Bài tiếp · 81. Ubiquitous Language](../../04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/81-ubiquitous-language.md)
