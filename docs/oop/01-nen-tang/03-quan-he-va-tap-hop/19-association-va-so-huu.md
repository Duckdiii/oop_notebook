# 19. Association và sở hữu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên có thể đổi phòng ban. Một thao tác quản lý quan hệ giúp hai phía nhất quán.

## Mục tiêu học

Dùng một nơi sở hữu việc gán phòng để sau khi chuyển, nhân viên chỉ xuất hiện ở phòng mới.

## Tình huống thực tế

Bộ phận nhân sự chuyển nhân viên sang nhóm mới trong khi hai quản lý đang xem danh sách riêng của phòng mình.

## Thực hành

Chuyển nhân viên A sang phòng B. Phòng cũ mất một thành viên, phòng mới có đúng một bản ghi A. [Bài tham khảo 19](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/19-employee-department)

## Lời giải Java từng bước

1. Để danh bạ sở hữu ánh xạ mỗi nhân viên sang một phòng.
2. Cập nhật phòng bằng một thao tác thay thế; truy vấn thành viên từ cùng ánh xạ.
3. Chuyển A sang phòng mới và kiểm tra cả hai kết quả truy vấn.

[Mã Java](vi-du-java/Lesson019.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson019.java` từ thư mục gốc.

## Lỗi thường gặp

Duy trì hai danh sách phòng độc lập mà chỉ thêm vào phòng mới sẽ để nhân viên xuất hiện hai lần. Cập nhật qua một ánh xạ chuẩn hoặc một thao tác nhất quán.

---

[Bài trước · 18. Tùy chọn và chi phí](18-tuy-chon-va-chi-phi.md) · [Bài tiếp · 20. Giỏ hàng và khóa gộp](20-gio-hang-va-khoa-gop.md)
