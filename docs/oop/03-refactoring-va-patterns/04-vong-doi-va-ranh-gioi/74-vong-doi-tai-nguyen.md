# 74. Vòng đời tài nguyên

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đóng tài nguyên cả khi thao tác chính ném lỗi. try-with-resources gắn trách nhiệm đóng với phạm vi sử dụng.

## Mục tiêu học

Dùng try-with-resources và chứng minh close được gọi đúng một lần khi xử lý ném lỗi.

## Lý thuyết

Tài nguyên như tệp, socket hoặc kết nối cần được giải phóng khi phạm vi sử dụng kết thúc. Java cho `AutoCloseable` đi cùng try-with-resources. `close()` cũng chạy khi phần thân ném ngoại lệ.

Nếu có nhiều tài nguyên, Java đóng theo thứ tự ngược với lúc mở. Nếu thân try và close cùng ném lỗi, lỗi từ thân try là lỗi chính và lỗi đóng được đính kèm dưới dạng suppressed exception.

Bài dùng tài nguyên giả đếm close để kiểm nhánh lỗi mà không cần tệp thật. Khi hàm nhận tài nguyên từ caller, xác định rõ bên nào sở hữu việc đóng. Tránh đóng một tài nguyên mà bên gọi còn cần sử dụng.

### Cơ chế và hợp đồng

Quyền sở hữu quyết định nơi đóng tài nguyên. Biến khai báo trong try-with-resources sẽ được đóng sau phần thân, theo thứ tự ngược nếu có nhiều tài nguyên. Nếu mở tài nguyên thứ hai lỗi, tài nguyên đầu đã mở vẫn được đóng. Cách này giữ vòng đời ngay cạnh nơi sử dụng.

### Đối chiếu thiết kế

Khi lỗi đọc và lỗi đóng xảy ra cùng lúc, Java giữ lỗi đọc làm chính và lỗi đóng nằm trong danh sách suppressed. Test với fake có thể đo số lần đóng, thứ tự và lỗi bị báo. Với tài nguyên được caller quản lý, chỉ đóng nếu API nói đã chuyển giao quyền sở hữu.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu thân try ném lỗi, close có bị bỏ qua không?

**Đáp án.** Không với tài nguyên đã khởi tạo trong try-with-resources. Java vẫn chạy close và giữ lỗi chính theo quy tắc suppressed.

Đọc thêm. [Đặc tả Java 17 về try-with-resources](https://docs.oracle.com/javase/specs/jls/se17/html/jls-14.html#jls-14.20.3)

## Tình huống thực tế

Job nhập tệp gặp bản ghi lỗi ở giữa. Tệp cần được đóng để lần chạy sau và tiến trình khác vẫn mở được nó.

## Sơ đồ minh họa

Tài nguyên đã vào phạm vi try-with-resources. Khi `consume()` thất bại, Java vẫn gọi `close()`, sau đó lỗi ban đầu truyền về caller. Ví dụ kiểm bộ đếm đóng bằng 1.

```mermaid
sequenceDiagram
    participant C as Bên gọi
    participant U as Hàm use
    participant R as TrackedResource
    C->>U: use(resource)
    U->>R: consume()
    R-->>U: IllegalStateException
    U->>R: close()
    R-->>U: Đã đóng một lần
    U-->>C: Truyền lỗi consume ban đầu
```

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
