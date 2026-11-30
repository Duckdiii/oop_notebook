# 65. Factory Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Trong mẫu GoF, lớp cha giao việc chọn kiểu sản phẩm cho hook mà subtype có thể cài đặt. Static factory có tên là một kỹ thuật khởi tạo riêng.

## Mục tiêu học

Đặt bước dùng reader trong lớp cơ sở và dùng factory method override để thay reader theo loại importer.

## Lý thuyết

Trong mẫu Factory Method, lớp cơ sở giữ quy trình cần một sản phẩm trừu tượng và giao việc chọn cài đặt cho một phương thức lớp con có thể override. `Importer` gọi `createReader()`, rồi chỉ biết sản phẩm qua `DocumentReader`.

CSV và văn bản đều đi qua `importDocument`. Subclass chọn reader, còn thứ tự đọc và chuẩn hóa nằm ở lớp cơ sở. [Bài 13](../../01-nen-tang/03-quan-he-va-tap-hop/13-static-factory-co-ten.md) dùng static factory, một phương thức tạo có tên. Factory Method ở đây dựa vào dispatch của instance.

Nếu cần đổi reader lúc chạy hoặc kiểu importer không có quan hệ kế thừa tự nhiên, có thể nhận reader qua constructor. Ví dụ CSV đơn giản chỉ tách trường không có dấu quote. Dữ liệu CSV đầy đủ cần bộ phân tích đúng chuẩn.

### Cơ chế và hợp đồng

Phân biệt ba cách tạo. Static factory gọi bằng tên kiểu và có thể kiểm, đặt tên hoặc trả phiên bản có sẵn. Simple factory chọn kiểu từ input hay cấu hình. Factory Method theo GoF để creator lớp cơ sở gọi hook có thể override để lấy một sản phẩm qua interface.

### Đối chiếu thiết kế

Notebook minh họa GoF với Importer và Reader. Bài nguồn mở rộng lý do gom logic tạo theo mã thanh toán, phù hợp với factory có tên hoặc simple factory tùy cài đặt. Nếu có đối số gây lỗi, validate ở ranh giới tạo. Nếu các biến thể chỉ đổi parser, tiêm parser qua constructor là một lựa chọn ít lớp hơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Một `static createReader(format)` có tự động là mẫu Factory Method của GoF không?

**Đáp án.** Không. Nó là một phương thức tạo static, có thể là simple factory. Mẫu GoF ở bài có creator gọi hook mà subtype override.

## Tình huống thực tế

Hệ thống nhập danh mục cần giữ cùng bước xử lý phần dữ liệu đầu tiên cho tệp văn bản và CSV đơn giản.

## Sơ đồ minh họa

`importDocument` giữ quy trình chung và gọi `createReader()` trên subclass đang dùng. Reader mà factory method trả về được sử dụng thông qua `DocumentReader`.

```mermaid
classDiagram
    class Importer {
        <<abstract>>
        +importDocument(input) String
        createReader() DocumentReader
    }
    class CsvImporter {
        createReader() DocumentReader
    }
    class TextImporter {
        createReader() DocumentReader
    }
    class DocumentReader {
        <<interface>>
        +firstField(input) String
    }
    Importer <|-- CsvImporter
    Importer <|-- TextImporter
    Importer ..> DocumentReader : dùng sản phẩm qua interface
```

## Thực hành

Viết một quy trình dùng cùng hợp đồng Document. Lớp con chọn trình đọc JSON hoặc CSV. [Bài tham khảo 65](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/65-factory-method)

## Lời giải Java từng bước

1. Để `Importer` giữ luồng gọi `createReader()` rồi đọc dữ liệu.
2. Mỗi subclass override factory method để chọn loại reader.
3. Chạy cùng thao tác import trên dạng CSV đơn giản và dòng văn bản.

[Mã Java](vi-du-java/Lesson065.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson065.java` từ thư mục gốc.

## Lỗi thường gặp

Gọi trực tiếp new CsvReader trong quy trình chung khiến lớp con không chọn được sản phẩm. Giao việc tạo cho factory method và giữ quy trình chung.

---

[Bài trước · 64. Null Object](64-null-object.md) · [Bài tiếp · 66. Dependency Inversion](../03-phu-thuoc-va-kiem-thu/66-dependency-inversion.md)
