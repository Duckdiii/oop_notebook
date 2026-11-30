# 39. Ưu tiên composition khi chỉ tái sử dụng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nút hoàn tác cần lấy thao tác vừa làm gần nhất.

## Ví dụ từng bước

1. **Bắt đầu.** Đưa first rồi second vào Stack.
2. **Xử lý.** Stack dùng Deque ở bên trong nhưng chỉ cho bên ngoài gọi push và pop.
3. **Kết quả.** Pop lần lượt nhận second rồi first. Pop thêm thì stack đã rỗng.

**Hiểu theo cách này.** Composition ở đây nghĩa là dùng Deque làm bộ phận lưu dữ liệu, còn Stack quyết định các thao tác được phép.

## Sơ đồ minh họa

`Stack` bọc một `Deque` riêng và chỉ công bố `push` với `pop`. Hình thoi đặc ở phía `Stack` cho thấy deque nội bộ được tạo và quản lý bởi stack.

```mermaid
classDiagram
    class Stack {
        +push(value)
        +pop() T
    }
    class Deque {
        <<interface>>
    }
    Stack "1" *-- "1" Deque : lưu riêng
```

## Mục tiêu học

Viết Stack bọc Deque và kiểm tra thứ tự LIFO lẫn hành vi khi rỗng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Chức năng hoàn tác lấy việc vừa làm sau cùng. **LIFO** nghĩa là vào sau ra trước. **Composition** ở đây là Stack chứa một Deque để lưu dữ liệu, rồi tự chọn các thao tác cho caller.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Hình cho Stack giữ một Deque bên trong. Gọi push với first rồi second. Sau đó Stack.pop lấy second trước, rồi first. Hình thoi phía Stack cho thấy nó tạo và quản lý cấu trúc dùng bên trong.

### Khi áp dụng

Nếu Stack kế thừa List, caller có thể chèn vào giữa hoặc xóa theo chỉ số, làm API cho phép nhiều hơn mô hình hoàn tác. Bọc Deque giúp chương trình sửa cấu trúc lưu bên trong mà không cần thêm các thao tác đó ra ngoài.

Quy định rõ pop rỗng trả gì. Code hiện tại ném `NoSuchElementException`. Một thiết kế khác có thể trả Optional nếu rỗng là tình huống thường gặp và người gọi cần xử lý cú pháp rõ.

### Tự kiểm lý thuyết

**Câu hỏi.** Dùng Deque bên trong có buộc Stack công bố chức năng chèn ở cuối không?

**Đáp án.** Không. Deque phục vụ cài đặt. Stack chỉ cần công bố các thao tác đã hứa.

## Tình huống thực tế

Chức năng hoàn tác giữ lệnh đã chạy và luôn lấy lệnh mới nhất để phục hồi trạng thái giao diện.

## Thực hành

Viết API stack nhỏ, kiểm tra LIFO và quy tắc pop khi rỗng. [Bài tham khảo 39](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/39-composition-over-inheritance)

## Lời giải Java từng bước

1. Giữ `Deque` bên trong `Stack`.
2. Chỉ cho gọi `push` và `pop` để bảo vệ thứ tự LIFO.
3. Lấy hai phần tử theo thứ tự ngược và thử lấy từ stack rỗng.

[Mã Java](vi-du-java/Lesson039.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson039.java` từ thư mục gốc.

## Lỗi thường gặp

Kế thừa toàn bộ collection làm lộ chèn hoặc xóa tùy ý. Bọc collection và chỉ mở push, pop theo quy tắc đã chọn.

---

[Bài trước · 38. Phạm vi truy cập](38-pham-vi-truy-cap.md) · [Bài tiếp · 40. Interface cho thanh toán](../03-da-hinh-va-hop-dong/40-interface-cho-thanh-toan.md)
