# 63. Decorator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Decorator chuyển tiếp hợp đồng rồi bổ sung hành vi. Thứ tự ghép có thể đổi kết quả vì hai lớp thực hiện việc khác nhau.

## Mục tiêu học

Lắp decorator đo lượt gọi và cache theo hai thứ tự, rồi giải thích vì sao số đo lần lượt là 2 và 1.

## Tình huống thực tế

Nhóm vận hành muốn phân biệt số lượt truy cập tổng với số lượt thật sự xuống kho dữ liệu để xem cache giúp được bao nhiêu.

## Thực hành

Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

## Lời giải Java từng bước

1. Cài hai decorator tuân cùng hợp đồng: cache và đo số lượt gọi.
2. Lắp bộ đo ngoài cache rồi đảo thứ tự lắp.
3. Gọi cùng khóa hai lần và kiểm tra bộ đo lần lượt thấy hai lượt và một lượt.

[Mã Java](vi-du-java/Lesson063.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson063.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn thứ tự bọc theo thói quen có thể đếm sai đại lượng cần đo. Gọi lặp cùng khóa để xác định bộ đo đang ở trước hay sau cache.

---

[Bài trước · 62. Handler registry](62-handler-registry.md) · [Bài tiếp · 64. Null Object](64-null-object.md)
