# 34. Constructor lớp cha

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai loại nhân viên nhập từ hai nguồn nhưng cùng phải có mã hợp lệ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Staff với mã S1 và Contractor với mã C1.
2. **Xử lý.** Constructor của hai lớp con gọi super(id). Lớp Employee kiểm mã chung.
3. **Kết quả.** Cả hai loại hợp lệ được tạo. Mã trống bị loại ở cùng một chỗ.

**Hiểu theo cách này.** Kế thừa cho lớp con dùng phần chung của lớp cha. super gọi constructor cha để thiết lập phần dữ liệu đó.

## Sơ đồ minh họa

Mũi tên tam giác nét liền hướng về lớp cha. Cả `Staff` và `Contractor` đều gọi `super(id)`, vì vậy việc chặn mã rỗng diễn ra trong cùng một constructor.

```mermaid
flowchart TD
    A["Tạo Staff S1 hoặc Contractor C1"]
    A --> B["Constructor của lớp con gọi super(id)"]
    B --> C["Employee kiểm mã trong constructor chung"]
    C --> D["Mã hợp lệ: tạo được<br/>Mã trống: báo lỗi"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Gọi super để dùng chung quy tắc mã nhân viên và kiểm tra cả hai subtype từ chối mã rỗng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Staff và Contractor đều là nhân viên phải có mã. **Lớp cha** giữ phần chung. **Constructor cha** là đoạn khởi tạo phần đó. Lớp con dùng `super(id)` để đưa mã vào cùng nơi kiểm.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, constructor của Staff và Contractor cùng chuyển mã tới Employee. Mã S1 và C1 được nhận, còn mã trắng bị chặn trước khi Staff hoặc Contractor dùng được.

### Khi áp dụng

Trong Java 17, gọi constructor cha tường minh phải ở đầu constructor con. Khi lớp cha chỉ có constructor nhận mã, lớp con cần gọi đúng chữ ký. Constructor không tự được thừa hưởng theo cách phương thức được kế thừa.

`super.someMethod()` gọi phần cài của cha sau khi đã tạo đối tượng, khác với `super(...)`. Tránh gọi phương thức có thể ghi đè trong constructor cha vì phần dữ liệu riêng của lớp con có thể chưa sẵn sàng.

### Tự kiểm lý thuyết

**Câu hỏi.** Staff muốn có cách tạo nhận id. Nó có tự được dùng `Employee(id)` không?

**Đáp án.** Không. Staff khai constructor của mình và gọi `super(id)` để khởi tạo phần Employee.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Hệ thống nhân sự nhập nhân viên chính thức và nhà thầu từ hai nguồn. Hai loại đều phải có mã trước khi xuất báo cáo.

## Thực hành

Tạo hai loại nhân viên. Cả hai đều từ chối cùng một mã rỗng. [Bài tham khảo 34](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/34-super-constructor)

## Lời giải Java từng bước

1. Đặt kiểm tra mã chung trong constructor lớp cha.
2. Hai constructor lớp con chuyển mã vào `super`.
3. Dựng hai loại hợp lệ rồi thử mã trống trên cả hai.

[Mã Java](vi-du-java/Lesson034.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson034.java` từ thư mục gốc.

## Lỗi thường gặp

Chép xác thực sang từng lớp con dễ khiến quy tắc lệch nhau. Chuyển dữ liệu vào constructor lớp cha, đồng thời tránh gọi phương thức override từ constructor.

---

[Bài trước · 33. Phân cấp kiểu](33-phan-cap-kieu.md) · [Bài tiếp · 35. Override và overload](35-override-va-overload.md)
