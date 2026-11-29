# 07. Đối tượng bất biến

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Phép dịch chuyển có thể trả về điểm mới. Các nơi đang giữ điểm cũ vẫn thấy cùng tọa độ.

## Mục tiêu học

Trả một điểm mới từ phép dịch chuyển và kiểm tra điểm gốc không bị sửa.

## Lý thuyết

Đối tượng bất biến giữ nguyên trạng thái quan sát được sau khi khởi tạo. Các thành phần nguyên thủy của `Point` đã đủ để trạng thái của record không đổi. Một biến khác có thể dùng cùng điểm mà không làm điểm đổi tọa độ.

Một phép dịch chuyển lấy tọa độ cũ cùng độ lệch và trả điểm mới. `p.translate(dx, dy)` cho một kết quả, nên caller phải giữ kết quả nếu muốn dùng tọa độ mới. Bản gốc vẫn có thể dùng làm mốc.

Điểm (2, 3) dịch (−1, 4) tạo (1, 7). Hai điểm có thể chia sẻ tham chiếu an toàn nếu không có thành phần con mutable. Với record chứa danh sách, cần phòng vệ ở biên như [bài 17](../03-quan-he-va-tap-hop/17-snapshot-danh-sach.md).

### Cơ chế và hợp đồng

Có thể cung cấp nhiều cách khởi tạo điểm mà vẫn giữ một nơi xác thực. Với lớp Java thường, constructor mặc định gốc tọa độ có thể ủy quyền bằng `this(0, 0)`. Với record có constructor bổ sung, nó cũng phải chuyển về đường tạo chuẩn. Cách này tránh lặp bất biến khi có thêm kiểu khởi tạo.

### Đối chiếu thiết kế

Phân biệt sao giá trị và biến đổi: `new Point(p.x(), p.y())` tạo object có cùng dữ liệu, `p.translate(0, 0)` có thể cho giá trị bằng p. API bất biến nên hứa kết quả theo giá trị. Caller chỉ nên trông đợi cùng tham chiếu nếu hợp đồng công bố tối ưu đó.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu bỏ qua kết quả của `p.translate(2, 0)` thì p đổi x không?

**Đáp án.** Không. Phép gọi trả giá trị mới, nên caller phải nhận nó để dùng tọa độ mới.

## Tình huống thực tế

Trình vẽ có thể giữ điểm gốc để hoàn tác thao tác kéo thả, trong khi hiển thị một điểm mới trên canvas.

## Thực hành

Dịch (2, 3) thêm (−1, 4). Điểm gốc giữ nguyên, điểm mới là (1, 7). [Bài tham khảo 07](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/07-point)

## Lời giải Java từng bước

1. Giữ tọa độ trong một `record` bất biến.
2. Tạo điểm mới từ tọa độ cũ và độ dịch.
3. Kiểm tra đồng thời điểm gốc và điểm mới.

[Mã Java](vi-du-java/Lesson007.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson007.java` từ thư mục gốc.

## Lỗi thường gặp

Sửa tọa độ chung rồi trả lại this sẽ làm chức năng undo thấy cả hai bản giống nhau. Dùng giá trị bất biến và tạo kết quả mới.

---

[Bài trước · 06. Hành động bảo vệ số dư](06-hanh-dong-bao-ve-so-du.md) · [Bài tiếp · 08. Mã và dữ liệu mô tả](08-ma-va-du-lieu-mo-ta.md)
