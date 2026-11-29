# 44. Liskov Substitution

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một subtype phải giữ cam kết hành vi của kiểu cha. Setter chiều rộng độc lập sẽ xung đột với bất biến của hình vuông.

## Mục tiêu học

Dùng cùng một kiểm thử hợp đồng để phát hiện subtype làm thay đổi chiều cao, rồi xác định hợp đồng hình chỉ đọc.

## Tình huống thực tế

Một trình bố cục cho phép thay chiều rộng của vùng và giả định chiều cao giữ nguyên. Một subtype ép hai cạnh bằng nhau sẽ làm vỡ giả định đó.

## Thực hành

Viết test hợp đồng đổi một cạnh. Thử cả hai hình rồi rút hợp đồng chỉ đọc ra kiểu chung. [Bài tham khảo 44](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/44-liskov-substitution)

## Lời giải Java từng bước

1. Viết một test hợp đồng yêu cầu đổi chiều rộng nhưng giữ chiều cao.
2. Cho hình vuông có hai cạnh đồng bộ đi qua test và quan sát vi phạm.
3. Dùng hợp đồng chỉ đọc `Shape` để chia sẻ hành vi về diện tích.

[Mã Java](vi-du-java/Lesson044.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson044.java` từ thư mục gốc.

## Lỗi thường gặp

Đánh giá quan hệ kế thừa chỉ theo tên hình học. Kiểm xem subtype có giữ cam kết của phương thức cha, rồi đưa diện tích vào hợp đồng chung phù hợp.

---

[Bài trước · 43. Hợp đồng lỗi và dự phòng](43-hop-dong-loi-va-du-phong.md) · [Bài tiếp · 45. equals và hashCode](45-equals-va-hashcode.md)
