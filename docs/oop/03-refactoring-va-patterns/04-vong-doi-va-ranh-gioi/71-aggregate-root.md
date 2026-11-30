# 71. Aggregate Root

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Root quản lý thay đổi các đối tượng con và giữ bất biến của cả cụm. Snapshot giúp bên ngoài đọc mà vẫn giữ quyền kiểm soát tại root.

## Mục tiêu học

Buộc thêm dòng đi qua aggregate root và kiểm thử vượt hạn mức không đổi danh sách hoặc tổng.

## Lý thuyết

Aggregate gom những đối tượng phải tuân cùng một bất biến khi cập nhật. Aggregate root là điểm truy cập và điều phối thay đổi từ bên ngoài. Ở ví dụ, đơn kiểm hạn mức dựa trên tổng tất cả dòng trước khi chấp nhận dòng mới.

Caller thêm dòng qua root. Khi tổng vượt giới hạn, cả danh sách và số tiền giữ nguyên. Bản đọc trả snapshot để caller không thể chỉnh tập hợp bên trong qua tham chiếu đã lấy ra.

Aggregate được chọn theo ranh giới nhất quán, không chỉ theo quan hệ dữ liệu. Gom quá nhiều đối tượng làm thao tác ghi và khóa nặng. Tách quá nhỏ có thể khiến quy tắc cần cập nhật đồng thời khó thực thi.

### Cơ chế và hợp đồng

Root chịu trách nhiệm cho thay đổi trong aggregate. Một dòng hàng có thể là kiểu nội bộ, nhưng bên ngoài ra lệnh qua đơn để đảm bảo hạn mức xét cả tổng lẫn dòng. Quy tắc gồm kiểm và cập nhật trong một ranh giới. Snapshot cho phép quan sát mà khó sửa lén cấu trúc.

### Đối chiếu thiết kế

Nhận diện bất biến bằng việc hỏi dữ liệu nào phải đúng ngay sau lệnh. Nếu một quy tắc chỉ cần đồng bộ về sau, dữ liệu có thể thuộc aggregate khác và trao đổi qua sự kiện. Nếu hai thao tác phải cạnh tranh cùng một giới hạn, xem lại version hoặc transaction bảo vệ ở nơi lưu.

### Tự kiểm lý thuyết

**Câu hỏi.** Trả List không sửa được đủ bảo vệ nếu phần tử là Line mutable không?

**Đáp án.** Chưa. Caller vẫn có thể sửa trường trên Line. Trả snapshot bất biến của dòng hoặc cung cấp truy vấn hẹp.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Hệ thống mua sắm nội bộ đặt hạn mức theo đơn. Nhân viên chỉ được thêm mặt hàng nếu cả đơn vẫn trong hạn.

## Sơ đồ minh họa

Bên gọi đi qua `Order.addLine()` để kiểm hạn mức còn lại trước khi cập nhật. Sau đó, `lines()` cung cấp snapshot để đọc. Nhánh từ chối giữ nguyên cả danh sách lẫn tổng.

```mermaid
flowchart TD
    C["Bên gọi yêu cầu thêm dòng"] --> O["Order.addLine"]
    O --> V{"Số tiền dương và không vượt phần hạn mức còn lại?"}
    V -->|Không| E["Báo lỗi, giữ tổng và danh sách cũ"]
    V -->|Có| A["Thêm dòng và tăng tổng"]
    C --> R["Order.lines"]
    R --> S["Snapshot danh sách"]
```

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
