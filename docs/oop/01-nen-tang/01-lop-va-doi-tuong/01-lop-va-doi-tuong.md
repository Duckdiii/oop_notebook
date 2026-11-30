# 01. Lớp và đối tượng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hãy tưởng tượng bạn cần tính diện tích hai tấm kính, một tấm 2 × 3 và một tấm 3 × 4.

## Ví dụ từng bước

1. **Bắt đầu.** Ghi một lần rằng mỗi hình cần có chiều rộng, chiều cao và cách tính diện tích. Trong Java, phần mô tả chung đó có tên Rectangle.
2. **Xử lý.** Tạo hình a với hai cạnh 2 và 3. Tạo hình b với hai cạnh 3 và 4. Hai hình giữ số đo riêng.
3. **Kết quả.** Gọi a.area() được 6. Gọi b.area() được 12. Cách tính giống nhau, dữ liệu đem tính khác nhau.

**Hiểu theo cách này.** Lớp là phần mô tả chung. Đối tượng là một hình cụ thể làm theo phần mô tả đó. Kiểu Rectangle cho Java biết đây là một hình chữ nhật và ta có thể gọi area() trên nó.

```java
Rectangle a = new Rectangle(2, 3);
Rectangle b = new Rectangle(3, 4);

System.out.println(a.area()); // 6
System.out.println(b.area()); // 12
```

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
    R["Lớp Rectangle: hai cạnh và cách tính diện tích"]
    R -->|new Rectangle| A["a: cạnh 2 và 3"]
    R -->|new Rectangle| B["b: cạnh 3 và 4"]
    A -->|a.area| C["2 × 3 = 6"]
    B -->|b.area| D["3 × 4 = 12"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo hai hình chữ nhật từ cùng một lớp, tính diện tích từng hình và giải thích vì sao kết quả khác nhau.

## Lý thuyết

Hãy đọc dòng tạo hình a theo hai nửa. Bên phải, `new Rectangle(2, 3)` tạo một hình chữ nhật cụ thể. Bên trái, `Rectangle a` khai báo biến `a` để giữ tham chiếu tới một hình chữ nhật. Tên `Rectangle` ở đầu dòng là **kiểu của biến**. Nó cho Java biết giá trị nào được phép gán vào biến và ta có thể gọi những thao tác nào, chẳng hạn `area()`.

Khi viết định nghĩa lớp `Rectangle`, ta viết một lần dữ liệu mà mỗi hình cần giữ và cách tính diện tích. Vì thế mới nói “khai báo lớp đồng thời định nghĩa một kiểu”. Trong hình a, chiều rộng và chiều cao là **trường dữ liệu** (*field*). `area()` là **phương thức** (*method*), tức phần việc mà một hình có thể thực hiện khi được gọi.

Thử thêm `Rectangle same = a`. Bây giờ `same` và `a` là hai tên cùng chỉ một hình. Dòng này không tạo hình thứ ba. Nếu muốn có hình khác mang cùng số đo, hãy gọi `new Rectangle(2, 3)` lần nữa.

Chiều rộng là dữ liệu của từng hình, vì hình a và b có thể rộng khác nhau. Trường có từ khóa `static` thuộc về cả lớp và được dùng chung. Nếu đặt chiều rộng là `static`, hai hình sẽ không còn giữ được hai chiều rộng riêng.

### Cơ chế và hợp đồng

Mã đầy đủ viết `Rectangle` bằng `record`, một cách viết lớp ngắn gọn khi cần giữ các giá trị cố định. Java tự tạo các phương thức đọc như `width()` và `height()`. Phương thức `area()` đọc hai cạnh của hình đang gọi. Nó dùng `Math.multiplyExact` để báo lỗi nếu diện tích quá lớn để lưu bằng kiểu số nguyên `int`.

### Đối chiếu thiết kế

Hai biến có thể cùng chỉ một hình mà không ảnh hưởng nhau trong ví dụ này, vì số đo của hình không đổi sau khi tạo. Nếu thiết kế cho phép sửa chiều rộng qua một biến, biến còn lại cũng sẽ thấy thay đổi trên chính hình đó. Khi dùng vào công cụ đo, nhớ ghi rõ đơn vị vì `2 × 3` có thể là 6 m² hoặc 6 cm².

### Tự kiểm lý thuyết

**Câu hỏi.** Với `a = new Rectangle(2, 3), b = a, c = new Rectangle(2, 3)`, những cặp nào cùng tham chiếu và cùng giá trị?

**Đáp án.** a và b cùng tham chiếu. a và c là hai đối tượng khác nhau nhưng equals của record trả true.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Công cụ báo giá cắt kính tạo một hình chữ nhật cho từng tấm để tính diện tích theo số đo của tấm đó.

## Thực hành

Tạo hình 2 × 3 và 3 × 4. Kiểm tra diện tích 6 và 12. Thử tạo một hình có cạnh bằng 0. [Bài tham khảo 01](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/01-rectangle)

## Lời giải Java từng bước

1. Đặt hai cạnh trong mỗi `Rectangle` và kiểm tra chúng ngay khi tạo.
2. Tính diện tích bằng tích hai cạnh trong `area()`.
3. Tạo hai hình riêng và thử cạnh 0 để kiểm tra bất biến.

[Mã Java](vi-du-java/Lesson001.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson001.java` từ thư mục gốc.

## Lỗi thường gặp

Khai báo chiều rộng là static khiến các tấm dùng chung số đo. Đặt kích thước trong từng instance và kiểm tra hai tấm có cạnh khác nhau.

---

[Bài tiếp · 02. Constructor và bất biến](02-constructor-va-bat-bien.md)
