# 19. Association và sở hữu

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Nhân viên A chuyển phòng. Cả quản lý cũ và quản lý mới đều mở danh sách.

## Ví dụ từng bước

1. **Bắt đầu.** A đang ở Design.
2. **Xử lý.** Directory đổi ánh xạ của A từ Design sang Engineering.
3. **Kết quả.** Danh sách Design mất A. Engineering có A một lần.

**Hiểu theo cách này.** Association là mối liên hệ giữa các đối tượng. Trong bài, mỗi nhân viên có tối đa một phòng hiện tại.

## Sơ đồ minh họa

Đây là mô hình quan hệ nghiệp vụ. Một nhân viên có tối đa một phòng hiện tại và một phòng có thể có nhiều nhân viên. Ví dụ Java biểu diễn quan hệ bằng `Directory` và map từ mã nhân viên đến mã phòng.

```mermaid
classDiagram
    class Employee {
        employeeId
    }
    class Department {
        departmentId
    }
    Department "0..1" -- "0..*" Employee : phân công hiện tại
```

## Mục tiêu học

Dùng một nơi sở hữu việc gán phòng để sau khi chuyển, nhân viên chỉ xuất hiện ở phòng mới.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Nhân viên A chuyển sang phòng mới thì vẫn là nhân viên A. **Association** là quan hệ giữa hai kiểu, ở đây là “đang thuộc phòng nào”. Vòng đời nhân viên không gắn chặt với sự tồn tại của một phòng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ ghi một nhân viên có thể thuộc 0 hoặc 1 phòng, còn một phòng có thể có nhiều người. Trong code, Directory lưu từ mã A tới phòng hiện tại. Đổi A từ Design sang Engineering là thay một giá trị trong map.

### Khi áp dụng

Cả hai danh sách phòng đọc từ cùng nguồn nên phòng cũ không còn A và phòng mới có A một lần. Nếu lưu cả trường phòng trên nhân viên và danh sách thành viên trên phòng, cần một thao tác đổi cả hai phía để tránh một bên quên cập nhật.

Map hiện tại chỉ giữ phòng mới nhất. Khi nghiệp vụ cần xem lần chuyển trước, dùng bản ghi chuyển phòng có ngày hoặc khoảng hiệu lực. Nếu người có thể tham gia nhiều phòng cùng lúc, thay quan hệ và phép kiểm tương ứng.

### Tự kiểm lý thuyết

**Câu hỏi.** Có thể biết ngày A rời Design bằng map hiện tại không?

**Đáp án.** Không. Map đã thay giá trị cũ và không lưu thời điểm.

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
