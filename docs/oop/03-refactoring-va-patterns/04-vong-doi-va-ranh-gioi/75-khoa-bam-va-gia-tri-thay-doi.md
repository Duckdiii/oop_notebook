# 75. Khóa băm và giá trị thay đổi

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Thay đổi trường dùng cho hashCode khi object đã ở trong HashMap có thể làm lookup thất bại.

## Mục tiêu học

Tái hiện lookup thất bại sau khi khóa băm đổi, rồi chứng minh đọc và xóa bằng khóa bất biến hoạt động.

## Lý thuyết

HashMap định vị một entry bằng mã băm tại lúc chèn. Khi cùng object đổi trường ảnh hưởng tới hashCode hoặc equals, phép tra sau đó có thể tìm vùng khác hoặc so ra khác. Entry cũ vẫn tồn tại cho đến khi được dọn bằng cách phù hợp.

Bài đổi id của khóa từ 1 sang 2 sau khi chèn. `size()` vẫn là 1 nhưng `get` thất bại. Key dạng record có thành phần bất biến cho phép tái tạo cùng giá trị và đọc hoặc xóa đúng entry.

Một khóa có thể tham chiếu dữ liệu mutable miễn những dữ liệu đó không tham gia phép so. Khi định danh thực sự phải đổi, di chuyển giá trị bằng khóa cũ và khóa mới như một thao tác có kiểm soát.

### Cơ chế và hợp đồng

Khóa băm dẫn Map vào vùng lưu dựa trên hash lúc chèn. Sửa trường tham gia băm có thể đưa phép tra tới vùng khác dù dùng chính tham chiếu đã chèn. Entry vẫn giữ giá trị nên một cache có thể giữ dữ liệu ngoài dự kiến cho hết vòng đời.

### Đối chiếu thiết kế

Thiết kế khóa tách định danh bất biến khỏi entity mutable. Nếu cần đổi mã có thể xóa mapping theo khóa cũ rồi thêm khóa mới với xử lý xung đột rõ. Khi tái hiện lỗi, kiểm cả size, get và remove để thấy khác nhau giữa mất khả năng tra và entry thật sự đã bị xóa.

### Tự kiểm lý thuyết

**Câu hỏi.** `map.remove(mutatedKey)` có chắc giải phóng entry cũ không?

**Đáp án.** Không. Phép remove cũng tìm theo khóa hiện tại. Tốt nhất tránh thay trường tham gia equals/hashCode sau khi chèn.

## Tình huống thực tế

Cache gắn nhãn khách theo mã. Nếu sửa mã trên object đã làm khóa, bản ghi cũ vẫn nằm trong cache nhưng khó tìm lại.

## Thực hành

Tái hiện với khóa mutable rồi chuyển sang khóa bất biến. Kiểm tra lookup và remove hoạt động. [Bài tham khảo 75](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/75-hash-key-mutation)

## Lời giải Java từng bước

1. Tạo khóa mutable có hash thay đổi và dùng nó trong `HashMap`.
2. Sửa khóa sau khi chèn để quan sát việc tìm kiếm thất bại.
3. Thay bằng `record` bất biến và kiểm tra đọc, xóa bằng khóa tương đương.

[Mã Java](vi-du-java/Lesson075.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson075.java` từ thư mục gốc.

## Lỗi thường gặp

Cho trường mutable tham gia hashCode sẽ đổi vị trí logic của khóa. Dùng một khóa bất biến hoặc xóa theo khóa cũ trước khi đổi.

---

[Bài trước · 74. Vòng đời tài nguyên](74-vong-doi-tai-nguyen.md) · [Bài tiếp · 76. Fail fast và đầu vào tương thích](../05-xu-ly-loi-va-refactoring/76-fail-fast-va-dau-vao-tuong-thich.md)
