# 18. Tùy chọn và chi phí

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tách việc xác thực lựa chọn khỏi việc cộng thành tiền giúp quy tắc dễ kiểm thử.

## Mục tiêu học

Tính giá từ cỡ và danh sách topping, rồi phát hiện topping bị lặp trước khi tính.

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
