# 73. Bất biến và with-method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

final cố định tham chiếu. Giá trị thực sự bất biến còn cần dữ liệu con bất biến hoặc sao chép khi đi qua biên.

## Mục tiêu học

Dùng withAddress tạo bản mới, giữ các trường còn lại và kiểm hai snapshot không bị thay đổi từ bên ngoài.

## Lý thuyết

With-method mô tả cập nhật bất biến. Phương thức trả một đối tượng mới với trường được thay, còn đối tượng cũ vẫn biểu diễn snapshot trước đó. Các trường không đổi có thể dùng chung nếu kiểu dữ liệu của chúng bất biến.

`withAddress` dựng `Shipment` mới, và constructor chụp cấu trúc danh sách. `final` khóa tham chiếu, còn `List.copyOf` ngăn thêm hoặc xóa phần tử trên snapshot. Các phần tử con mutable vẫn cần thiết kế riêng.

Hai bản shipment có thể giữ cùng dữ liệu mặt hàng vì phần tử là String. Nếu danh sách rất lớn và thường xuyên thay đổi, cân nhắc chi phí sao và kiểu dữ liệu phù hợp, nhưng vẫn phải giữ nghĩa snapshot của API.

### Cơ chế và hợp đồng

With-method tạo bản mới qua constructor của kiểu giá trị. Nhờ vậy, các luật tạo vẫn chạy sau cập nhật. Có thể chia sẻ giá trị con bất biến giữa hai snapshot. Nếu có collection mutable, cần sao hoặc chuyển kiểu trước khi lưu để đảm bảo cả bản cũ và mới độc lập.

### Đối chiếu thiết kế

Giữ nghĩa thao tác: `withAddress` chỉ đổi địa chỉ, còn danh sách hàng giữ giá trị. Khi có quy tắc giữa địa chỉ và vùng, constructor cần suy lại hoặc kiểm cả hai. Với đối tượng lớn, cân nhắc chia thành các giá trị bất biến nhỏ thay vì sao toàn bộ đồ thị đối tượng mỗi lần.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu withAddress tạo đối tượng mới nhưng truyền chung một ArrayList biến đổi, bất biến có được bảo đảm không?

**Đáp án.** Chưa. Hai phiên bản có thể cùng đổi nội dung qua tham chiếu danh sách. Chụp snapshot ở constructor.

## Tình huống thực tế

Kho tạo phương án giao sang địa chỉ khác để báo phí, trong khi vẫn cần xem cấu hình giao hiện tại.

## Thực hành

Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

## Lời giải Java từng bước

1. Sao chép danh sách con tại constructor để giữ bất biến.
2. Tạo phiên bản mới qua `withAddress` và giữ các giá trị còn lại.
3. Thay danh sách gốc và kiểm bản cũ, bản mới cùng giữ snapshot.

[Mã Java](vi-du-java/Lesson073.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson073.java` từ thư mục gốc.

## Lỗi thường gặp

Tưởng final làm bất biến cả danh sách bên trong sẽ để người giữ danh sách gốc sửa hai phiên bản. Sao chép cấu trúc và chỉ chia sẻ phần tử bất biến.

---

[Bài trước · 72. Builder cho cấu hình phức tạp](72-builder-cho-cau-hinh-phuc-tap.md) · [Bài tiếp · 74. Vòng đời tài nguyên](74-vong-doi-tai-nguyen.md)
