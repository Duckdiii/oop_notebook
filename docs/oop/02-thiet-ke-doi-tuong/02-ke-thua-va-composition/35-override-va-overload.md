# 35. Override và overload

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Override thay triển khai của cùng chữ ký. Overload thêm chữ ký và Java chọn theo kiểu tĩnh của đối số.

## Mục tiêu học

Dự đoán overload được chọn từ kiểu tĩnh và override được gọi trên instance lúc chạy.

## Lý thuyết

Overload là nhiều phương thức cùng tên nhưng khác danh sách tham số. Trình biên dịch chọn chữ ký dựa trên kiểu tĩnh của receiver và đối số. Override thay triển khai instance của một chữ ký tương thích đã có.

Nếu biến có kiểu `Formatter` và lớp này chỉ khai báo `describe(Object)`, Java chọn chữ ký đó cho chuỗi x. Khi instance thực tế là `DetailedFormatter`, bản override `describe(Object)` chạy. Overload `describe(String)` chỉ được xét tại chỗ gọi có kiểu phù hợp.

Dùng `@Override` để trình biên dịch bắt chữ ký gõ sai. Việc thêm một overload về sau có thể đổi cách chọn chữ ký khi biên dịch lại caller. Kiểm đặc biệt các lời gọi qua kiểu cha, kiểu con và giá trị null nếu API chấp nhận.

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
