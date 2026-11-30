# 56. Single Responsibility

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Xác định ai yêu cầu thay đổi và dữ liệu nào đổi cùng nhau. Thuế, định dạng và gửi hóa đơn thường có lịch thay đổi riêng.

## Mục tiêu học

Chạy cùng kiểm thử tổng tiền trước và sau khi tách định dạng hóa đơn, rồi đổi nhãn mà không ảnh hưởng phép tính.

## Lý thuyết

Single Responsibility Principle xét lý do thay đổi, thường xuất phát từ nhóm nghiệp vụ khác nhau. Tổng tiền thay đổi khi cách định giá hoặc thuế đổi. Cách trình bày thay đổi theo nhu cầu giao diện hoặc định dạng xuất.

Đặt phép tính trong `Invoice` và chuyển việc tạo chuỗi sang hàm render. Phần trình bày lấy tổng qua API của hóa đơn. Nhờ vậy, đổi nhãn không ảnh hưởng công thức, còn sửa công thức có thể được kiểm với dữ liệu dòng hàng.

Dùng test cũ làm tiêu chuẩn trước khi tách. Tránh đếm số phương thức để quyết định trách nhiệm, vì nhiều phương thức có thể cùng bảo vệ một bất biến. Tách khi hai nhóm thay đổi có thể tiến hóa độc lập.

### Cơ chế và hợp đồng

Khi xét trách nhiệm, hỏi ai yêu cầu thay đổi và một thay đổi kéo theo những gì. Thuế do quy định tài chính, bố cục do nhóm hiển thị. Một application service có thể điều phối cả hai mà vẫn có một mục đích nếu chi tiết phép tính và trình bày thuộc cộng tác viên riêng.

### Đối chiếu thiết kế

Kiểm bằng hai thay đổi thử. Đổi nhãn Total thành Amount không đổi số tính. Đổi chính sách tiền không đổi cách trình bày. Khi hai thao tác luôn cùng bảo vệ một bất biến, giữ chúng gần nhau. Việc tách lớp chỉ vì thấy nhiều dòng có thể làm quy tắc phải nhảy qua nhiều lớp khó đọc.

### Tự kiểm lý thuyết

**Câu hỏi.** Một hàm phát hành hóa đơn gọi tính tiền và render có tự động vi phạm SRP không?

**Đáp án.** Không. Nếu hàm chỉ điều phối use case, trách nhiệm quyết định thuế và định dạng có thể nằm riêng và thay đổi độc lập.

## Tình huống thực tế

Bộ phận kế toán đổi quy tắc thuế, còn nhóm giao diện đổi câu hiển thị trên hóa đơn. Hai thay đổi cần được triển khai độc lập.

## Sơ đồ minh họa

`Invoice.total()` quyết định phép tính. `render(invoice, label)` dùng tổng để tạo văn bản. Đổi nhãn chỉ ảnh hưởng bước trình bày.

```mermaid
flowchart LR
    L["Danh sách dòng hàng"] --> I["Invoice.total"]
    I -->|Tổng tiền| R["render"]
    N["Nhãn hiển thị"] --> R
    R --> T["Văn bản hóa đơn"]
```

## Thực hành

Tách cách trình bày khỏi tính tiền. Dùng cùng test tổng trước và sau thay đổi. [Bài tham khảo 56](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/56-single-responsibility)

## Lời giải Java từng bước

1. Giữ quy tắc tính tiền trong `Invoice`.
2. Tách trình bày sang `render` để định dạng thay đổi độc lập.
3. Kiểm tra đầu ra cũ và xác nhận đổi nhãn không đổi tổng.

[Mã Java](vi-du-java/Lesson056.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson056.java` từ thư mục gốc.

## Lỗi thường gặp

Tách lớp theo số dòng thường để lại quy tắc đổi cùng nhau ở nhiều nơi. Tìm lý do thay đổi và giữ phép tính, trình bày ở đúng nơi.

---

[Bài trước · 55. Thực hành tổng hợp hệ đặt hàng](../../02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/55-thuc-hanh-tong-hop-he-dat-hang.md) · [Bài tiếp · 57. Extract Collaborator](57-extract-collaborator.md)
