# 74. Vòng đời tài nguyên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Job đang đọc tệp thì gặp lỗi. Tệp vẫn phải được đóng.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo tài nguyên thử nghiệm rồi đưa vào try-with-resources.
2. **Xử lý.** consume() ném lỗi. Java gọi close() khi rời phạm vi dùng tài nguyên.
3. **Kết quả.** Bên gọi vẫn nhận lỗi đọc và bộ đếm đóng bằng 1.

**Hiểu theo cách này.** Vòng đời tài nguyên gồm mở, sử dụng và giải phóng. Try-with-resources gắn việc đóng với phạm vi sử dụng.

## Sơ đồ minh họa

Tài nguyên đã vào phạm vi try-with-resources. Khi `consume()` thất bại, Java vẫn gọi `close()`, sau đó lỗi ban đầu truyền về caller. Ví dụ kiểm bộ đếm đóng bằng 1.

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
    A["Bên gọi chạy use(resource)"]
    A --> B["consume() ném lỗi đọc"]
    B --> C["Java gọi close() khi thoát try-with-resources"]
    C --> D["Tài nguyên được đóng một lần"]
    D --> E["Bên gọi vẫn nhận lỗi đọc ban đầu"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng try-with-resources và chứng minh close được gọi đúng một lần khi xử lý ném lỗi.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một tài nguyên như tệp hoặc kết nối thường cần được đóng. Trong Java, `try-with-resources` gọi `close()` cho mỗi tài nguyên `AutoCloseable` đã mở thành công khi thoát khối, kể cả khi việc xử lý ném lỗi.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, nhánh thành công và nhánh ném lỗi đều đi qua bước đóng. Ví dụ vẫn ghi nhận một lần đóng dù bên trong khối bị lỗi. Thử quan sát cả lỗi trả ra lẫn số lần tài nguyên được đóng.

### Khi áp dụng

Khai báo nhiều tài nguyên thì Java đóng theo thứ tự ngược với lúc khai báo. Nếu thân khối ném lỗi rồi `close()` cũng lỗi, lỗi thân khối được ném chính và lỗi đóng nằm trong `getSuppressed()`.

Giữ phạm vi khối vừa đủ cho thao tác cần tài nguyên. Nếu một phương thức nhận tài nguyên đã mở từ chỗ khác, cần xác định ai là bên chịu trách nhiệm đóng để tránh đóng quá sớm.

### Tự kiểm lý thuyết

**Câu hỏi.** Thân khối ném lỗi thì `close()` có chạy không?

**Đáp án.** Có, nếu tài nguyên đó đã được tạo thành công và được quản lý bởi `try-with-resources`.

Đọc thêm. [Đặc tả Java 17 về try-with-resources](https://docs.oracle.com/javase/specs/jls/se17/html/jls-14.html#jls-14.20.3)

## Tình huống thực tế

Job nhập tệp gặp bản ghi lỗi ở giữa. Tệp cần được đóng để lần chạy sau và tiến trình khác vẫn mở được nó.

## Thực hành

Dùng AutoCloseable giả ném lỗi trong quá trình xử lý. Kiểm tra close được gọi đúng một lần. [Bài tham khảo 74](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/74-resource-lifecycle)

## Lời giải Java từng bước

1. Dùng `AutoCloseable` cho tài nguyên và `try`-with-resources trong thao tác.
2. Cho thao tác ném lỗi sau khi mở tài nguyên.
3. Kiểm tra lỗi vẫn được báo và `close()` được gọi đúng một lần.

[Mã Java](vi-du-java/Lesson074.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson074.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ gọi close ở cuối đường thành công làm rò tài nguyên khi có ngoại lệ. Gắn tài nguyên vào phạm vi try-with-resources và test nhánh lỗi.

---

[Bài trước · 73. Bất biến và with-method](73-bat-bien-va-with-method.md) · [Bài tiếp · 75. Khóa băm và giá trị thay đổi](75-khoa-bam-va-gia-tri-thay-doi.md)
