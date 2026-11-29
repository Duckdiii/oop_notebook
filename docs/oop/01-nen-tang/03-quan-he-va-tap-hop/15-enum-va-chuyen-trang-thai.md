# 15. Enum và chuyển trạng thái

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Enum giới hạn danh sách trạng thái. Hành động nghiệp vụ giới hạn đường chuyển giữa chúng.

**Thực hành.** Xác nhận đơn nháp thành công. Xác nhận đơn đã hủy bị từ chối và vẫn giữ trạng thái cũ. [Bài tham khảo 15](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/15-order-status)

**Lời giải Java từng bước.**

1. Khai báo enum chứa ba trạng thái của ví dụ.
2. Buộc xác nhận và hủy đi qua `requireDraft()` trước khi cập nhật.
3. Thử xác nhận đơn đã hủy và kiểm tra trạng thái vẫn là `CANCELLED`.

[Mã Java](vi-du-java/Lesson015.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson015.java` từ thư mục gốc.

[Bài trước · 14. Tổng hợp đối tượng con](14-tong-hop-doi-tuong-con.md) · [Bài tiếp · 16. Biểu diễn chuẩn](16-bieu-dien-chuan.md)
