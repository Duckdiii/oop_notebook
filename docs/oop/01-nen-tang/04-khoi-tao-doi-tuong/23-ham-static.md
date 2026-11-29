# 23. Hàm static

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Biến đổi thuần có thể là phương thức static. Đối tượng có ích nếu các lời gọi cần cấu hình dùng chung.

## Mục tiêu học

Viết hàm static thuần chuẩn hóa khoảng trắng và kiểm tra tính ổn định khi áp dụng hai lần.

## Lý thuyết

Phương thức `static` thuộc về lớp và không có `this`. Dùng nó cho biến đổi chỉ dựa trên tham số, ví dụ chuẩn hóa một chuỗi. Việc chọn static riêng nó chưa đảm bảo thuần nếu phương thức vẫn đọc hay ghi trạng thái dùng chung.

Ví dụ rút mỗi cụm khoảng trắng thành một dấu cách rồi bỏ khoảng trắng ở hai đầu. Sau một lần, chuỗi đã có dạng chuẩn. Chạy lần hai cho cùng kết quả, gọi là tính lũy đẳng của phép biến đổi.

Chuỗi chỉ có khoảng trắng thành chuỗi rỗng. Khi các nơi gọi cần quy tắc khác nhau theo ngôn ngữ hoặc cấu hình, một đối tượng lưu chính sách rõ ràng có thể phù hợp hơn hàm dùng giá trị mặc định toàn cục.

### Cơ chế và hợp đồng

Một utility class có thể gom hàm thuần dùng rộng rãi. Constructor private giúp ngăn tạo instance không có nghĩa. `static` hỗ trợ gọi trực tiếp nhưng không nên kéo theo cache mutable toàn cục nếu phép biến đổi cần kết quả lặp lại.

### Đối chiếu thiết kế

Chuẩn hóa bài này thay các cụm khoảng trắng bằng dấu cách thường, rồi bỏ hai đầu. Với tên hiển thị, giữ nguyên một số ký tự có thể quan trọng. Với nhập liệu tìm kiếm, chuẩn hóa dễ so hơn. Chọn rõ tập ký tự và thử cả khoảng trắng Unicode nếu hợp đồng nói hỗ trợ.

### Tự kiểm lý thuyết

**Câu hỏi.** Một hàm static có thay đổi biến static đếm lượt gọi còn là hàm thuần không?

**Đáp án.** Không. Nó gây hiệu ứng quan sát được dù chuỗi trả về có thể giữ nguyên.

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
