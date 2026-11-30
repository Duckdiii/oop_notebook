# 71. Aggregate Root

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn mua nội bộ có hạn mức 100. Một dòng giá 65 đã được duyệt.

## Ví dụ từng bước

1. **Bắt đầu.** Đơn đang chứa một dòng và tổng 65.
2. **Xử lý.** Yêu cầu thêm giá 36 đi qua Order.addLine. Order thấy tổng dự kiến là 101.
3. **Kết quả.** Yêu cầu bị chặn; tổng và danh sách cũ đều giữ nguyên.

**Hiểu theo cách này.** Aggregate root là đối tượng đứng ở cửa cập nhật. Nó kiểm quy tắc của cả nhóm trước khi cho đổi.

## Sơ đồ minh họa

Bên gọi đi qua `Order.addLine()` để kiểm hạn mức còn lại trước khi cập nhật. Sau đó, `lines()` cung cấp snapshot để đọc. Nhánh từ chối giữ nguyên cả danh sách lẫn tổng.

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
    A["Order đang có một dòng, tổng 65"]
    A --> L["addLine kiểm giá dương và hạn mức còn lại"]
    L --> V["Thêm 36 dự kiến thành 101, vượt hạn 100"]
    V --> X["Báo lỗi, tổng vẫn 65"]
    X --> R["Order.lines vẫn trả snapshot một dòng"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Buộc thêm dòng đi qua aggregate root và kiểm thử vượt hạn mức không đổi danh sách hoặc tổng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Aggregate là nhóm đối tượng được sửa qua một điểm vào để giữ một quy tắc chung. `Order` là aggregate root, tức đối tượng đứng đầu nhóm. Dòng hàng là thành phần của đơn, nên thêm dòng phải đi qua đơn để kiểm tra tổng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần từ người gọi qua `Order.addLine(...)` đến bước kiểm tra tổng. Đơn đang có 65, thêm dòng 36 cho 101, vượt giới hạn 100. Nhánh từ chối giữ nguyên tổng 65 và danh sách dòng.

### Khi áp dụng

Trả một ảnh chụp của danh sách giúp mã bên ngoài đọc mà không tự thêm dòng. Nếu phần tử có thể thay đổi và tác động tổng, cần bảo vệ cả phần tử hoặc thiết kế chúng bất biến.

Kiểm tra điều kiện trước khi cập nhật nhiều trường liên quan. Quy tắc cục bộ này xử lý một đơn trong mô hình. Hệ thống ghi nhiều luồng còn cần cơ chế lưu trữ giữ nhất quán cho cùng đơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao thêm dòng qua danh sách trả ra sẽ phá hợp đồng?

**Đáp án.** Thao tác đó đi vòng qua `addLine(...)` và có thể làm tổng vượt hạn mức mà không được kiểm tra.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Hệ thống mua sắm nội bộ đặt hạn mức theo đơn. Nhân viên chỉ được thêm mặt hàng nếu cả đơn vẫn trong hạn.

## Thực hành

Thử thêm dòng vượt hạn mức. Danh sách và tổng tiền phải giữ nguyên. [Bài tham khảo 71](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/71-aggregate-root)

## Lời giải Java từng bước

1. Cho root quản lý danh sách dòng và tổng.
2. Tính tổng dự kiến và kiểm hạn mức trước khi sửa.
3. Thử thêm dòng vượt hạn mức rồi kiểm tra cả danh sách và tổng cũ.

[Mã Java](vi-du-java/Lesson071.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson071.java` từ thư mục gốc.

## Lỗi thường gặp

Trả danh sách mutable cho caller sẽ cho phép thêm dòng qua đường không kiểm hạn mức. Trả snapshot và để root kiểm trước khi sửa.

---

[Bài trước · 70. Test seam](../03-phu-thuoc-va-kiem-thu/70-test-seam.md) · [Bài tiếp · 72. Builder cho cấu hình phức tạp](72-builder-cho-cau-hinh-phuc-tap.md)
