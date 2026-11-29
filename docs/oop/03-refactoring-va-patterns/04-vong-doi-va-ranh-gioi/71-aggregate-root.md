# 71. Aggregate Root

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Root quản lý thay đổi các đối tượng con và giữ bất biến của cả cụm. Snapshot giúp bên ngoài đọc mà vẫn giữ quyền kiểm soát tại root.

## Mục tiêu học

Buộc thêm dòng đi qua aggregate root và kiểm thử vượt hạn mức không đổi danh sách hoặc tổng.

## Tình huống thực tế

Hệ thống mua sắm nội bộ đặt hạn mức theo đơn. Nhân viên chỉ được thêm mặt hàng nếu cả đơn vẫn trong hạn.

## Thực hành

Thử thêm dòng vượt hạn mức. Danh sách và tổng tiền phải giữ nguyên. [Bài tham khảo 71](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/71-aggregate-root)

## Lời giải Java từng bước

1. Cho root quản lý danh sách dòng và tổng.
2. Tính tổng dự kiến và kiểm hạn mức trước khi sửa.
3. Thử thêm dòng vượt hạn mức rồi kiểm tra cả danh sách và tổng cũ.

[Mã Java](vi-du-java/Lesson071.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson071.java` từ thư mục gốc.

## Lỗi thường gặp

Trả danh sách mutable cho caller sẽ cho phép thêm dòng qua đường không kiểm hạn mức. Trả snapshot và để root kiểm trước khi sửa.

---

[Bài trước · 70. Test seam](../03-phu-thuoc-va-kiem-thu/70-test-seam.md) · [Bài tiếp · 72. Builder cho cấu hình phức tạp](72-builder-cho-cau-hinh-phuc-tap.md)
