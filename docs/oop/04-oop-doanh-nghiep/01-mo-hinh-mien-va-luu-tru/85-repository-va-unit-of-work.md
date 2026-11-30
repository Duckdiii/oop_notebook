# 85. Repository và Unit of Work

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Repository định nghĩa cách đọc và ghi theo nhu cầu miền. Unit of Work phối hợp commit hoặc rollback các thay đổi của một thao tác.

## Mục tiêu học

Dùng Unit of Work gom cập nhật đơn và outbox, rồi chứng minh lỗi ở bước ghi sự kiện làm cả cụm giữ nguyên.

## Lý thuyết

Repository mô tả thao tác truy cập mô hình. Unit of Work theo dõi các thay đổi thuộc cùng đơn vị nghiệp vụ và phối hợp việc ghi. Application service thường chọn phạm vi giao dịch cho một lệnh, còn repository có thể tham gia giao dịch đó.

Ví dụ `transact` tạo một tập thay đổi tạm. Lệnh sửa bản đơn và thêm outbox vào tập đó. Nếu tất cả thao tác thành công, store công bố snapshot. Ngoại lệ trước bước công bố giữ trạng thái trước lệnh.

Trong hệ thật, tính nguyên tử phụ thuộc cả hai lần ghi tham gia cùng giao dịch của kho. Hai repository tự commit hoặc hai kho độc lập không tự có đảm bảo này. Kiểm thất bại ở lần ghi thứ hai để phát hiện ranh giới đặt sai.

### Cơ chế và hợp đồng

Repository diễn tả cách truy cập tập đối tượng miền. Unit of Work theo dõi các thay đổi mới, sửa hoặc xóa thuộc cùng lời gọi và phối hợp commit. Trong ORM, dirty tracking có thể hỗ trợ theo dõi nhưng phạm vi transaction cần được chọn theo use case, đặc biệt khi nhiều adapter tham gia.

### Đối chiếu thiết kế

Một cách kiểm là ghi đơn nháp, lỗi khi thêm outbox rồi đọc lại từ kho độc lập. Nếu repository của đơn tự commit trước thì rollback ở nơi điều phối không thể undo phần đã commit. Giữ cùng kết nối và giao dịch khi cần atomicity. Ví dụ bộ nhớ dùng snapshot thay vì bảo đảm durability.

### Tự kiểm lý thuyết

**Câu hỏi.** Unit of Work tự bảo đảm atomicity khi ghi hai kho độc lập không?

**Đáp án.** Không. Nó điều phối thay đổi nhưng cần cơ chế giao dịch chung hoặc giao thức nhất quán khác thích hợp giữa các kho.

Đọc thêm. [Unit of Work của Martin Fowler](https://martinfowler.com/eaaCatalog/unitOfWork.html)

## Tình huống thực tế

Quy trình xác nhận đơn ghi hai bảng. Khi gặp ràng buộc lỗi ở bảng sự kiện, bộ phận vận hành cần thấy đơn vẫn ở trạng thái cũ.

## Sơ đồ minh họa

`Store.transact()` tạo `UnitOfWork` trên bản trạng thái hiện tại. Các thao tác sửa bản tạm. Chỉ khi callback hoàn tất mới công bố snapshot chứa cả đơn lẫn outbox.

```mermaid
sequenceDiagram
    participant C as Bên gọi
    participant S as Store
    participant U as UnitOfWork
    C->>S: transact(operation)
    S->>U: Tạo bản tạm từ State hiện tại
    S->>C: Thực thi callback với bản tạm
    C->>U: saveOrder(id) trong callback
    C->>U: addEvent(event) trong callback
    alt Callback hoàn tất
        S->>S: Công bố State mới
        S-->>C: Ghi thành công
    else Có ngoại lệ
        Note over S,U: Bỏ bản tạm và giữ State cũ
        S-->>C: Truyền lỗi
    end
```

## Thực hành

Lưu đơn và bản ghi outbox trong cùng transaction. Ép lỗi ở bước lưu thứ hai và kiểm tra cả hai được rollback. [Bài tham khảo 85](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/85-repository-unit-of-work)

## Lời giải Java từng bước

1. Cho mỗi `UnitOfWork` giữ bản thay đổi chưa công bố.
2. Ghi cả đơn lẫn mục outbox rồi commit một snapshot bất biến.
3. Ép lỗi khi ghi sự kiện; sau rollback chỉ thấy các thay đổi của lần thành công.

[Mã Java](vi-du-java/Lesson085.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson085.java` từ thư mục gốc.

## Lỗi thường gặp

Cho mỗi repository tự commit sẽ biến một use case thành các giao dịch độc lập. Đặt ranh giới giao dịch ở thao tác điều phối và ép lỗi sau bước ghi đầu.

---

[Bài trước · 84. Domain event và outbox](84-domain-event-va-outbox.md) · [Bài tiếp · 86. Domain service](../02-quy-tac-nghiep-vu/86-domain-service.md)
