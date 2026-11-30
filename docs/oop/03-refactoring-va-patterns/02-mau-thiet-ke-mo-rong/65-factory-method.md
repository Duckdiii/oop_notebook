# 65. Factory Method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ứng dụng nhập cả file văn bản lẫn CSV. Mỗi loại cần một cách đọc riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Gọi importDocument() trên CsvImporter hoặc TextImporter.
2. **Xử lý.** Phần xử lý chung gọi createReader(). Lớp cụ thể chọn bộ đọc rồi phần chung xử lý kết quả.
3. **Kết quả.** Cả hai ví dụ lấy được first, nhưng dùng reader khác nhau.

**Hiểu theo cách này.** Factory Method giao việc tạo một thành phần cho lớp con. Lớp cha giữ cách dùng thành phần đó.

## Sơ đồ minh họa

`importDocument` giữ quy trình chung và gọi `createReader()` trên subclass đang dùng. Reader mà factory method trả về được sử dụng thông qua `DocumentReader`.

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
    A["Importer.importDocument chạy quy trình chung"]
    A --> B["createReader do lớp con cài đặt"]
    B --> C["CsvImporter chọn bộ đọc CSV<br/>TextImporter chọn bộ đọc văn bản"]
    C --> D["Quy trình gọi firstField qua DocumentReader"]
    D --> R["Cả hai ví dụ đọc được first"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Đặt bước dùng reader trong lớp cơ sở và dùng factory method override để thay reader theo loại importer.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Factory Method là một điểm tạo đối tượng trong quy trình mà lớp con có thể cung cấp. `Importer` biết các bước nhập dữ liệu. `CsvImporter` và `TextImporter` quyết định cần bộ đọc nào thông qua `createReader()`.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc từ quy trình ở `Importer` đến lời gọi `createReader()`, rồi nhìn hai cách lớp con cài đặt phương thức này. Mỗi nhánh tạo bộ đọc phù hợp với định dạng. Luồng nhập sau đó dùng bộ đọc qua hợp đồng chung, và cả hai ví dụ đều đọc được mục đầu tiên.

### Khi áp dụng

Phương thức tạo là điểm thay thế duy nhất mà luồng nhập cần. Khi thêm định dạng, lớp con cung cấp bộ đọc, còn mã duyệt và xử lý dữ liệu dùng chung ở lớp cha.

Một phương thức tĩnh như `of(...)` cũng là cách tạo đối tượng. Điểm riêng của Factory Method trong bài là luồng có sẵn gọi một phương thức được lớp con cài đặt. Nếu ứng dụng chỉ cần chọn một bộ đọc từ cấu hình, một bảng tra hoặc đối tượng factory có thể đủ.

### Tự kiểm lý thuyết

**Câu hỏi.** CSV và văn bản khác nhau ở đâu trong luồng?

**Đáp án.** Chúng chọn bộ đọc khác nhau qua `createReader()` rồi đi tiếp qua quy trình nhập chung.

Xem liên hệ. [Bài 13](../../01-nen-tang/03-quan-he-va-tap-hop/13-static-factory-co-ten.md).

## Tình huống thực tế

Hệ thống nhập danh mục cần giữ cùng bước xử lý phần dữ liệu đầu tiên cho tệp văn bản và CSV đơn giản.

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
