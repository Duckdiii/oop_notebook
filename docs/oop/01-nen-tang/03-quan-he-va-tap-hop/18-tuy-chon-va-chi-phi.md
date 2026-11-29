# 18. Tùy chọn và chi phí

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách việc xác thực lựa chọn khỏi việc cộng thành tiền giúp quy tắc dễ kiểm thử.

## Mục tiêu học

Tính giá từ cỡ và danh sách topping, rồi phát hiện topping bị lặp trước khi tính.

## Lý thuyết

Giá có thể được phân thành giá cơ sở theo cỡ và giá theo tùy chọn. Enum gắn mức phí với từng lựa chọn trong tập hữu hạn. Khi lựa chọn có quy tắc riêng, đối tượng cấu hình cần kiểm trước khi tính.

Bài giữ `List` để có thứ tự topping và dùng số lượng phần tử duy nhất để phát hiện lặp. Chính sách giữ danh sách gốc hợp lệ hay từ chối mới tác động đến giá. Tự lọc trùng lúc tính sẽ cho dữ liệu cấu hình và hóa đơn nói khác nhau.

Cỡ trung 100 cộng bắp 20 và phô mai 30 cho giá 150. Khi doanh nghiệp cho phép thêm gấp đôi topping, biểu diễn lựa chọn với số lượng thay cho vô tình nhận hai dòng giống hệt.

## Tình huống thực tế

Kiosk đặt pizza cần ngăn một lần bấm lặp phô mai bị tính phí hai lần khi chính sách chỉ cho chọn mỗi topping một lần.

## Thực hành

Tạo pizza cỡ trung với hai topping. Tính tổng rồi thử lặp một topping khi mỗi loại chỉ được thêm một lần. [Bài tham khảo 18](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/18-pizza-order)

## Lời giải Java từng bước

1. Gán giá cho từng cỡ và topping bằng enum.
2. Từ chối topping lặp khi tạo, sau đó cộng giá cơ sở và giá từng lựa chọn.
3. Kiểm tra pizza trung giá 100 với topping 20 và 30 có tổng 150.

[Mã Java](vi-du-java/Lesson018.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson018.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ bỏ topping trùng lúc cộng tiền, nhưng vẫn giữ cấu hình trùng trong đơn. Kiểm tra tính duy nhất khi tạo và thống nhất danh sách dùng để tính.

---

[Bài trước · 17. Snapshot danh sách](17-snapshot-danh-sach.md) · [Bài tiếp · 19. Association và sở hữu](19-association-va-so-huu.md)
