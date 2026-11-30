# 85. Repository và Unit of Work

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn cần lưu một đơn và bản ghi sự kiện trong cùng lần xử lý. Nếu phần sau lỗi, phần đầu cũng phải được bỏ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo UnitOfWork từ trạng thái hiện tại.
2. **Xử lý.** Ghi đơn vào bản tạm rồi thử thêm sự kiện không hợp lệ. Lỗi xảy ra trước lúc công bố bản tạm.
3. **Kết quả.** Kho vẫn giữ trạng thái trước lệnh. Mô hình Java dùng bản sao bộ nhớ để minh họa rollback.

**Hiểu theo cách này.** Unit of Work là nơi gom các thay đổi của một công việc để cuối cùng công bố cùng lúc hoặc bỏ tất cả.

## Sơ đồ minh họa

`Store.transact()` tạo `UnitOfWork` trên bản trạng thái hiện tại. Các thao tác sửa bản tạm. Chỉ khi callback hoàn tất mới công bố snapshot chứa cả đơn lẫn outbox.

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    A["Store.transact tạo UnitOfWork tạm"]
    A --> B["Callback ghi đơn vào bản tạm"]
    B --> C["Callback thêm sự kiện"]
    C --> V{"Callback hoàn tất?"}
    V -->|Có| S["Công bố cả đơn và sự kiện"]
    V -->|Có lỗi| E["Bỏ bản tạm, giữ dữ liệu cũ"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    S ~~~ MobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng Unit of Work gom cập nhật đơn và outbox, rồi chứng minh lỗi ở bước ghi sự kiện làm cả cụm giữ nguyên.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Unit of Work gom các thay đổi thuộc một lượt nghiệp vụ để lưu cùng nhau. Ví dụ tạo đơn và ghi sự kiện đi kèm dùng chung một đơn vị công việc. Nếu bước thứ hai lỗi, bên gọi không nên thấy đơn mới tồn tại một mình.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, `store.transact(...)` tạo `UnitOfWork`. Hàm gọi lại thêm đơn và thêm sự kiện vào đó. Chỉ đường thành công công bố cả hai. Đường phát sinh lỗi giữ dữ liệu đã có từ trước.

### Khi áp dụng

Trong ví dụ, vùng làm việc tạm minh họa việc gom thay đổi. Trong cơ sở dữ liệu, cả hai thao tác cần cùng giao dịch thực sự trên kho hỗ trợ rollback. Hai lần lưu tự động commit riêng vẫn có thể dở dang.

Xác định ranh giới giao dịch theo điều phải hoàn tất cùng nhau. Thao tác gửi dịch vụ bên ngoài thường cần cơ chế riêng như outbox vì rollback của kho không thu hồi được lời gọi đã gửi.

### Tự kiểm lý thuyết

**Câu hỏi.** Bước ghi sự kiện lỗi thì đơn vừa thêm có xuất hiện ở kho sau lượt gọi không?

**Đáp án.** Theo hợp đồng của lượt ghi chung, dữ liệu trước đó được giữ và đơn mới chưa được công bố.

Đọc thêm. [Unit of Work của Martin Fowler](https://martinfowler.com/eaaCatalog/unitOfWork.html)

## Tình huống thực tế

Quy trình xác nhận đơn ghi hai bảng. Khi gặp ràng buộc lỗi ở bảng sự kiện, bộ phận vận hành cần thấy đơn vẫn ở trạng thái cũ.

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
