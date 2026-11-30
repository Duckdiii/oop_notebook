# 34. Constructor lớp cha

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

super truyền dữ liệu chung cho nơi sở hữu bất biến. Tránh gọi hook có thể override trong constructor.

## Mục tiêu học

Gọi super để dùng chung quy tắc mã nhân viên và kiểm tra cả hai subtype từ chối mã rỗng.

## Lý thuyết

Constructor lớp cha thiết lập trạng thái dùng chung trước phần thân constructor con. Lời gọi `super(id)` chuyển tham số sang nơi kiểm bất biến chung. Khi cha từ chối mã, đối tượng con cũng không được trả ra.

Hai subtype cùng giữ `id` hợp lệ mà không sao chép quy tắc xác thực. Mỗi subtype vẫn có thể kiểm trường riêng sau khi gọi constructor cha. Java không kế thừa constructor như kế thừa phương thức.

Tránh gọi hook có thể override trong constructor cha. Java có thể điều phối xuống lớp con trước khi phần trạng thái của lớp con hoàn tất. Dùng thao tác riêng hoặc final cho logic khởi tạo dùng chung.

### Cơ chế và hợp đồng

Trong Java 17, lời gọi constructor cha tường minh phải là lời gọi đầu tiên trong constructor con. Nếu không viết, Java có thể chèn super() không tham số. Khi lớp cha chỉ có constructor nhận mã, lớp con phải chủ động gọi overload phù hợp.

### Đối chiếu thiết kế

Sau khi tạo đối tượng, `super.someMethod()` là cách gọi trực tiếp cài đặt cha để bổ sung hành vi, như tính phần lương cơ sở rồi thêm phụ cấp. Điều đó khác với gọi constructor. Cân nhắc nếu việc cha thay đổi công thức làm lớp con cộng lặp phần đã có.

### Tự kiểm lý thuyết

**Câu hỏi.** Lớp con có tự thừa hưởng constructor `Employee(String id)` không?

**Đáp án.** Không. Nó khai constructor của mình và gọi super(id) để thiết lập phần trạng thái cha.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Hệ thống nhân sự nhập nhân viên chính thức và nhà thầu từ hai nguồn. Hai loại đều phải có mã trước khi xuất báo cáo.

## Sơ đồ minh họa

Mũi tên tam giác nét liền hướng về lớp cha. Cả `Staff` và `Contractor` đều gọi `super(id)`, vì vậy việc chặn mã rỗng diễn ra trong cùng một constructor.

```mermaid
classDiagram
    class Employee {
        <<abstract>>
        id
        Employee(id)
    }
    class Staff {
        Staff(id)
    }
    class Contractor {
        Contractor(id)
    }
    Employee <|-- Staff
    Employee <|-- Contractor
    note for Employee "Constructor kiểm mã nhân viên"
```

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
