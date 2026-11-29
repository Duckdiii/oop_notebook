# 37. Hành vi chung của tài khoản

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một thao tác chung có thể gọi chính sách phí. Hạn mức phải xét cả số rút và phí.

## Mục tiêu học

Tính tổng số tiền rút và phí trước khi đối chiếu với số dư, kể cả trường hợp vừa đủ.

## Tình huống thực tế

Ví thanh toán miễn phí cho gói cơ bản và thu một mức phí cho giao dịch khác. Số dư phải đủ cho cả hai phần của khoản rút.

## Thực hành

Số dư 100, phí 5, thử rút 98 rồi 95. Lần đầu bị từ chối, lần hai còn 0. [Bài tham khảo 37](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/37-account-types)

## Lời giải Java từng bước

1. Tiêm công thức phí vào tài khoản qua constructor.
2. Tính tổng cần trừ gồm số rút và phí trước khi so số dư.
3. Thử rút 98 rồi 95 từ số dư 100 với phí 5.

[Mã Java](vi-du-java/Lesson037.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/02-ke-thua-va-composition/vi-du-java/Lesson037.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ đối chiếu số tiền rút sẽ có thể để số dư âm sau khi áp phí. Tính tổng bằng phép cộng có kiểm tràn trước khi ghi.

---

[Bài trước · 36. Template Method](36-template-method.md) · [Bài tiếp · 38. Phạm vi truy cập](38-pham-vi-truy-cap.md)
