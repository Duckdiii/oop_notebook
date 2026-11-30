# 23. Hàm static

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ô tìm kiếm có tab, xuống dòng và nhiều dấu cách. Bạn muốn các từ cách nhau đúng một dấu cách.

## Ví dụ từng bước

1. **Bắt đầu.** Nhập some và words, giữa chúng có nhiều ký tự khoảng trắng.
2. **Xử lý.** Gọi normalize() để gom mỗi cụm khoảng trắng thành một dấu cách rồi bỏ khoảng trắng hai đầu.
3. **Kết quả.** Nhận some words. Chạy lại với kết quả này vẫn như cũ.

**Hiểu theo cách này.** Hàm static gọi được qua lớp, không cần tạo đối tượng. Trong ví dụ kết quả chỉ phụ thuộc chuỗi đầu vào.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Chuỗi nhiều khoảng trắng"] --> B["Gom cụm và bỏ hai đầu"]
    B --> C["Chuỗi some words"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Viết hàm static thuần chuẩn hóa khoảng trắng và kiểm tra tính ổn định khi áp dụng hai lần.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bạn muốn biến chuỗi có tab, xuống dòng và nhiều dấu cách thành “some words”. **Static** nghĩa là gọi phương thức qua lớp mà không cần tạo một đối tượng riêng. **Hàm thuần** là hàm trả kết quả từ đầu vào mà không sửa dữ liệu bên ngoài.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Ô giữa trong sơ đồ làm hai việc: gom các cụm khoảng trắng thành một dấu cách và bỏ dấu cách ở hai đầu. Ô cuối là chuỗi chuẩn hóa. Nếu đưa kết quả đó vào lại, chuỗi không đổi.

### Khi áp dụng

Static và thuần là hai khái niệm khác nhau. Một phương thức static tăng bộ đếm toàn cục vẫn tạo tác dụng phụ. Hàm normalize() có thể gọi độc lập từ form hoặc từ kiểm thử vì không giữ trạng thái từ lần gọi trước.

Nếu cần các chính sách khác nhau cho từng ngôn ngữ hoặc loại màn hình, có thể đưa bộ quy tắc thành giá trị truyền vào hoặc tạo đối tượng giữ cấu hình. Chọn rõ loại khoảng trắng cần xử lý, nhất là khi nhận văn bản Unicode.

### Tự kiểm lý thuyết

**Câu hỏi.** Áp dụng normalize hai lần cho cùng kết quả có tên gọi gì?

**Đáp án.** Đó là tính lũy đẳng. Áp dụng tiếp sau lần đầu không làm kết quả thay đổi nữa.

## Tình huống thực tế

Công cụ làm sạch tên sản phẩm cần đồng nhất dấu cách, tab và xuống dòng trước khi tìm kiếm hoặc so bản ghi.

## Thực hành

Chuẩn hóa khoảng trắng. Kiểm tra chuỗi rỗng và việc áp dụng hai lần. [Bài tham khảo 23](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/23-text-utils)

## Lời giải Java từng bước

1. Định nghĩa thao tác thuần chuẩn hóa khoảng trắng bằng hàm `static`.
2. Thay mỗi dãy khoảng trắng thành một dấu cách rồi bỏ khoảng trắng hai đầu.
3. Kiểm tra chuỗi rỗng và tính ổn định khi chạy hai lần.

[Mã Java](vi-du-java/Lesson023.java) · Chạy `java --source 17 docs/oop/01-nen-tang/04-khoi-tao-doi-tuong/vi-du-java/Lesson023.java` từ thư mục gốc.

## Lỗi thường gặp

Giữ một bộ đệm static mutable khiến kết quả phụ thuộc lượt gọi. Trả giá trị từ đầu vào và kiểm tra chuỗi rỗng cùng chuỗi nhiều dòng.

---

[Bài trước · 22. Comparator và tiêu chí hòa](22-comparator-va-tieu-chi-hoa.md) · [Bài tiếp · 24. Builder](24-builder.md)
