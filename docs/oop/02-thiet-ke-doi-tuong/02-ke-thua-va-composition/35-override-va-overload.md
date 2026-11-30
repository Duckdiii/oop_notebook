# 35. Override và overload

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cùng chữ x nhưng Java có thể chọn khác tùy kiểu biến bạn khai báo.

## Ví dụ từng bước

1. **Bắt đầu.** DetailedFormatter có describe(Object) và describe(String).
2. **Xử lý.** Gọi qua biến kiểu cha, Java chỉ thấy describe(Object). Sau đó Java chạy bản ghi đè Object của lớp con.
3. **Kết quả.** Gọi qua biến kiểu con với String thì chọn describe(String). Hai kết quả là object:x và string:x.

**Hiểu theo cách này.** Nạp chồng chọn chữ ký khi biên dịch. Ghi đè chọn bản cài của đúng chữ ký trên đối tượng thực tế.

## Sơ đồ minh họa

```mermaid
flowchart TD
    X["Cùng gọi describe với chuỗi x"]
    X --> F["Biến kiểu Formatter<br/>Chọn describe(Object)<br/>Lớp con ghi đè: object:x"]
    X --> D["Biến kiểu DetailedFormatter<br/>Chọn describe(String)<br/>Kết quả: string:x"]
    F ~~~ D

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dự đoán overload được chọn từ kiểu tĩnh và override được gọi trên instance lúc chạy.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

**Nạp chồng** là nhiều phương thức cùng tên với các kiểu tham số khác nhau. **Ghi đè** là lớp con cung cấp cách làm mới cho cùng chữ ký đã có. Với `describe`, Java phải trả lời hai câu hỏi này ở hai thời điểm.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ở nhánh `Formatter`, trình biên dịch chỉ thấy `describe(Object)`. Khi chạy, Java dùng bản ghi đè chữ ký đó của `DetailedFormatter` và trả `object:x`. Ở nhánh `DetailedFormatter`, trình biên dịch thấy cả hai chữ ký và chọn `describe(String)` cho chuỗi `x`, nên kết quả là `string:x`.

### Khi áp dụng

Nếu gọi qua biến kiểu DetailedFormatter, `describe(String)` xuất hiện trong tập có thể chọn và cho `string:x`. Ép đối số về Object đổi chữ ký được chọn. Chỉ đổi kiểu trả về không đủ nạp chồng.

Dùng `@Override` để Java bắt lỗi chữ ký không khớp. Phương thức static có cách chọn theo kiểu nhìn thấy ở chỗ gọi, nên đừng suy ngang cơ chế ghi đè của phương thức instance.

| Lời gọi trên cùng một `DetailedFormatter` | Chữ ký được chọn | Kết quả cho giá trị `x` |
| --- | --- | --- |
| `baseView.describe("x")` | `describe(Object)` | `object:x` |
| `formatter.describe("x")` | `describe(String)` | `string:x` |
| `formatter.describe((Object) "x")` | `describe(Object)` | `object:x` |

### Tự kiểm lý thuyết

**Câu hỏi.** `equals(Product other)` có thay được `equals(Object)` mà collection Java gọi không?

**Đáp án.** Không. Nó là chữ ký khác. Viết `equals(Object)` và dùng `@Override` để kiểm.

Đọc thêm. [Đặc tả Java 17 về lời gọi phương thức](https://docs.oracle.com/javase/specs/jls/se17/html/jls-15.html#jls-15.12)

## Tình huống thực tế

Một bộ định dạng dùng qua interface chung, còn công cụ nội bộ có thêm chữ ký riêng cho String. Cùng đối số có thể dẫn đến chữ ký khác khi đổi kiểu biến.

## Thực hành

Thử annotation @Override trên phương thức sai chữ ký, sửa lại và kiểm tra lời gọi qua kiểu cha. [Bài tham khảo 35](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/35-override-vs-overload)

## Lời giải Java từng bước

1. Override `describe(Object)` với đúng chữ ký và annotation `@Override`.
2. Thêm overload `describe(String)` trên lớp con.
3. Dùng biến kiểu cha và kiểu con để phân biệt lựa chọn chữ ký với dispatch lúc chạy.

[Mã Java](vi-du-java/Lesson035.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson035.java` từ thư mục gốc.

## Lỗi thường gặp

Thêm tham số cụ thể hơn rồi nghĩ mình đang override sẽ tạo overload riêng. Dùng @Override và test lời gọi qua cả kiểu cha lẫn kiểu con.

---

[Bài trước · 34. Constructor lớp cha](34-constructor-lop-cha.md) · [Bài tiếp · 36. Template Method](36-template-method.md)
