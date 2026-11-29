# 96. Event sourcing

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Event sourcing dùng chuỗi sự kiện làm nguồn trạng thái có thẩm quyền. Ghi version, hỗ trợ replay và định nghĩa tương thích dữ liệu sự kiện.

## Mục tiêu học

Replay chuỗi sự kiện theo version để dựng snapshot và kiểm projection gặp sự kiện lặp chỉ áp dụng một lần.

## Tình huống thực tế

Một nhóm cần dựng lại số lượng đặt tại một version để đối soát. Projection có thể đọc lại một đoạn sau khi khởi động lại.

## Thực hành

Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

## Lời giải Java từng bước

1. Dùng event có số thứ tự và chỉ chấp nhận replay liên tục để dựng trạng thái.
2. Áp dụng phép thay đổi của từng event lên snapshot mới.
3. Dùng mã event để projection bỏ lượt đọc trùng và thử một luồng thiếu sự kiện.

[Mã Java](vi-du-java/Lesson096.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson096.java` từ thư mục gốc.

## Lỗi thường gặp

Lấy timestamp thay cho sequence có thể làm đảo thứ tự khi mốc trùng. Kiểm phiên bản liên tục khi replay và lưu định danh event đã áp dụng cho projection lâu bền.

---

[Bài trước · 95. CQRS ở mức đơn giản](95-cqrs-o-muc-don-gian.md) · [Bài tiếp · 97. Saga và bù trừ](97-saga-va-bu-tru.md)
