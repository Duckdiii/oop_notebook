# 49. Chọn interface hoặc abstract class

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trang web muốn bọc tài liệu và ảnh trong cùng khung HTML.

## Ví dụ từng bước

1. **Bắt đầu.** Doc và ảnh đều có thể xuất HTML.
2. **Xử lý.** Interface Exportable cho caller gọi html(). Lớp HtmlAsset giữ phần thẻ bọc chung.
3. **Kết quả.** Tài liệu xuất nội dung document, ảnh xuất image trong cùng khuôn article.

**Hiểu theo cách này.** Interface mô tả khả năng mà caller cần. Lớp trừu tượng có thể giữ một phần cài đặt để các lớp con dùng chung.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Exportable đặt hợp đồng html()"]
    A --> B["HtmlAsset triển khai html() bằng thẻ article"]
    B -->|Document kế thừa| D["kind(): document"]
    B -->|Image kế thừa| I["kind(): image"]
    D ~~~ I

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    I ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng interface cho vai trò xuất HTML và đặt phần bọc chung trong lớp cơ sở khi các kiểu có cài đặt phù hợp.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Trang web muốn ảnh và tài liệu xuất HTML. **Interface** nói “kiểu này làm được việc này”. **Lớp trừu tượng** có thể giữ mã dùng chung khi nhiều kiểu thực hiện cùng cách.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho thấy HtmlAsset thực hiện hợp đồng Exportable, rồi Document và Image kế thừa HtmlAsset. Hai loại dùng chung thẻ article, mỗi loại cung cấp nội dung khác nhau qua `kind()`.

### Khi áp dụng

Java cho một lớp thực hiện nhiều interface nhưng chỉ có một lớp cha trực tiếp. Interface có thể chứa phương thức mặc định, nhưng không giữ trạng thái instance như một lớp cơ sở. Vì vậy trước tiên hỏi cần vai trò hay cần chia sẻ cài đặt.

Nếu ảnh và tài liệu đã có hai lớp cha khác, vẫn có thể dùng Exportable và truyền vào một bộ dựng HTML dùng chung. Dùng abstract class khi cả cấu trúc lẫn cách làm chung thực sự thuộc về cùng nhóm.

### Tự kiểm lý thuyết

**Câu hỏi.** Ai gọi Exportable có phải biết object là Document hay Image không?

**Đáp án.** Không, nếu việc họ cần chỉ là gọi html() và đọc chuỗi trả về.

## Tình huống thực tế

Trang quản trị hiển thị tài liệu và ảnh trong cùng khung HTML. Phần hiển thị chỉ cần khả năng xuất, còn mỗi loại xác định nội dung của mình.

## Thực hành

Cho tài liệu và ảnh cùng hỗ trợ Exportable, rồi tách phần xuất HTML dùng chung theo cách phù hợp. [Bài tham khảo 49](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/49-interface-vs-abstract)

## Lời giải Java từng bước

1. Định nghĩa vai trò `Exportable` cho tài liệu và ảnh.
2. Đặt việc bọc kết quả HTML trong lớp cơ sở có cài đặt chung.
3. Gọi qua interface và kiểm tra đúng payload của hai loại.

[Mã Java](vi-du-java/Lesson049.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson049.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn abstract class chỉ vì hai kiểu có cùng phương thức có thể kéo thêm phụ thuộc không cần thiết. Tách vai trò qua interface, rồi chia sẻ cài đặt khi thật sự giống nhau.

---

[Bài trước · 48. Lớp trừu tượng](48-lop-truu-tuong.md) · [Bài tiếp · 50. Repository interface](50-repository-interface.md)
