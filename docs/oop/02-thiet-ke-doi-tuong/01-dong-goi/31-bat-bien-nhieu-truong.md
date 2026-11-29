# 31. Bất biến nhiều trường

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Khoảng thời gian yêu cầu start nhỏ hơn end. Kiểm tra cả cặp trong một thao tác.

## Mục tiêu học

Tạo khoảng thời gian hợp lệ và xác định chính xác giao nhau theo quy ước đầu phải mở.

## Tình huống thực tế

Lịch mượn phòng cho phép một ca 9:00–10:00 và ca sau bắt đầu đúng 10:00 mà không báo trùng.

## Thực hành

Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

## Lời giải Java từng bước

1. Kiểm tra `start < end` cùng lúc khi tạo khoảng.
2. Quy ước đầu phải mở và so start của mỗi khoảng với end của khoảng kia.
3. Kiểm tra chạm biên, chồng lấn và khoảng rỗng.

[Mã Java](vi-du-java/Lesson031.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson031.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng <= khi dò giao nhau làm hai khoảng chạm biên bị coi là trùng. Dùng so sánh nghiêm ngặt và từ chối start >= end khi tạo.

---

[Bài trước · 30. Bảo vệ dữ liệu nhạy cảm](30-bao-ve-du-lieu-nhay-cam.md) · [Bài tiếp · 32. Máy trạng thái của đơn](32-may-trang-thai-cua-don.md)
