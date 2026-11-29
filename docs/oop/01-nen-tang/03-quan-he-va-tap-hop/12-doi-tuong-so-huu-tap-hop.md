# 12. Đối tượng sở hữu tập hợp

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Lớp học quản lý thành viên bằng hành động thêm hoặc bỏ để bảo vệ sĩ số và tính duy nhất.

## Mục tiêu học

Dùng Set để đảm bảo mỗi mã chỉ có một chỗ và kiểm tra đăng ký ở giới hạn sĩ số.

## Lý thuyết

Một tập hợp `Set` biểu diễn tính duy nhất theo bình đẳng của phần tử. Dùng mã học viên làm phần tử khiến hai lần đăng ký cùng mã không tạo thêm chỗ. Giới hạn sĩ số là một bất biến bổ sung của lớp.

Thao tác enroll kiểm mã trùng và kiểm kích thước trước khi thêm. Hai lý do có thể cùng trả false khi caller chỉ cần biết thất bại. Nếu giao diện cần thông báo khác nhau, API có thể trả kết quả có mã lý do.

Với sức chứa 2, A đăng ký lần đầu thành công, A lặp không chiếm chỗ, B lấy chỗ cuối và C bị từ chối. Trong ứng dụng nhiều luồng, kiểm số chỗ và ghi danh cần diễn ra trong cùng vùng đồng bộ.

### Cơ chế và hợp đồng

Set phù hợp cho ràng buộc duy nhất và mẫu kiểm sĩ số. Khi cần lưu cả điểm hoặc hồ sơ, map từ mã đến Student giúp tra đúng người, hoặc một danh sách có thể được dùng chung với kiểm trùng rõ ràng. Với bảng điểm, tính trung bình cần quy định trường hợp lớp rỗng.

### Đối chiếu thiết kế

Duyệt n học viên để tính tổng hoặc tìm điểm cao nhất có chi phí O(n). Nếu có nhiều học viên đồng hạng, chọn trả tất cả hoặc dùng tiêu chí phụ. Khi chỉ kiểm thuộc lớp theo mã, HashSet thường cho tra trung bình O(1), tùy cách băm và phân bố khóa.

### Tự kiểm lý thuyết

**Câu hỏi.** Lớp rỗng nên trả điểm trung bình 0 hay vắng kết quả?

**Đáp án.** Do hợp đồng quyết định. Giá trị vắng rõ nghĩa hơn nếu cần phân biệt chưa có học viên với lớp thực sự đạt trung bình 0.

## Tình huống thực tế

Hệ thống lớp học từ chối mã đã có và giữ chỗ cuối cho người đăng ký hợp lệ đầu tiên.

## Thực hành

Thêm cùng mã hai lần. Kiểm tra số thành viên và thử thêm khi đủ chỗ. [Bài tham khảo 12](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/12-classroom)

## Lời giải Java từng bước

1. Dùng `Set` để giữ mã học viên duy nhất.
2. Kiểm tra trùng mã trước khi kiểm tra chỗ trống.
3. Thử nhập trùng rồi thêm mã mới khi lớp đã đầy.

[Mã Java](vi-du-java/Lesson012.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson012.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng List rồi lấy size mà không kiểm mã trùng sẽ tính thừa một chỗ. Đặt cả tính duy nhất và kiểm giới hạn trong thao tác đăng ký.

---

[Bài trước · 11. Composition và ủy quyền](11-composition-va-uy-quyen.md) · [Bài tiếp · 13. Static factory có tên](13-static-factory-co-ten.md)
