# 39. Ưu tiên composition khi chỉ tái sử dụng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Stack bọc một Deque để công bố push/pop mà không lộ thao tác chèn tùy ý.

## Mục tiêu học

Viết Stack bọc Deque và kiểm tra thứ tự LIFO lẫn hành vi khi rỗng.

## Lý thuyết

Composition tái sử dụng cài đặt bằng cách chứa đối tượng cộng tác. Một stack có thể dùng `Deque` để lưu dữ liệu, trong khi API công khai chỉ diễn tả push và pop. Caller không cần biết kiểu cấu trúc dữ liệu bên dưới.

LIFO nghĩa là phần tử vào sau lấy ra trước. Bọc Deque giúp giấu thao tác chèn và lấy tùy đầu. Nếu kế thừa nguyên collection, người gọi có thể thao tác theo những cách không nằm trong mô hình stack.

Chọn và công bố hành vi khi rỗng. Ví dụ dùng `pop` ném `NoSuchElementException`. Một API khác có thể trả `Optional`. Lựa chọn ảnh hưởng cách người gọi phân biệt lỗi sử dụng và trạng thái rỗng dự kiến.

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
