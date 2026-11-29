# 60. Law of Demeter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tránh phụ thuộc vào cấu trúc sâu của object khác. Đặt câu hỏi theo nghiệp vụ ở nơi biết dữ liệu phù hợp.

**Thực hành.** Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

**Lời giải Java từng bước.**

1. Đưa câu hỏi về vùng giao vào đối tượng đơn hàng.
2. Để bộ tính phí chỉ gọi `deliveryZone()` thay vì duyệt hồ sơ và địa chỉ.
3. Kiểm tra adapter giữ vùng dưới hai biểu diễn cho cùng phí.

[Mã Java](vi-du-java/Lesson060.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson060.java` từ thư mục gốc.

[Bài trước · 59. Command–Query Separation](59-commandquery-separation.md) · [Bài tiếp · 61. Open–Closed Principle](../02-mau-thiet-ke-mo-rong/61-openclosed-principle.md)
