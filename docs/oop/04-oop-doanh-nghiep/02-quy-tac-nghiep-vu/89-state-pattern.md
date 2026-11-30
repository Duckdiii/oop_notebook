# 89. State Pattern

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn nháp chưa thể giao. Chỉ sau khi xác nhận, hành động giao mới có nghĩa.

## Ví dụ từng bước

1. **Bắt đầu.** Bắt đầu với một Draft.
2. **Xử lý.** Draft từ chối ship nhưng cho confirm, tạo Confirmed. Confirmed mới cho ship và tạo Shipped.
3. **Kết quả.** Sau khi giao, gọi ship lần nữa bị từ chối.

**Hiểu theo cách này.** Với State Pattern, mỗi trạng thái giữ hành động nó cho phép. Khi đổi trạng thái, cũng đổi nhóm hành động hợp lệ.

## Sơ đồ minh họa

Các kiểu `Draft`, `Confirmed` và `Shipped` triển khai `State`. Hình tập trung vào những phương thức được từng lớp ghi đè. `Shipped` dùng hành vi mặc định từ chối cả hai lệnh.

```mermaid
flowchart TD
    A["Draft triển khai State: chỉ cho confirm"]
    A -->|confirm| B["Confirmed triển khai State: cho ship"]
    B -->|ship| C["Shipped triển khai State"]
    C -->|Thử ship lại| D["Bị từ chối, vẫn Shipped"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Cài mỗi trạng thái với hành động cho phép, rồi kiểm cả đường nháp–xác nhận–giao lẫn lệnh bị cấm ở mỗi mốc.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

State Pattern chuyển hành vi theo trạng thái sang các lớp cùng một hợp đồng. Đơn ở `Draft` có thể xác nhận. Đơn ở `Confirmed` có thể giao. Sau khi `Shipped`, việc giao lại bị từ chối theo quy tắc hiện tại.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Trong sơ đồ, ba trạng thái dùng chung hợp đồng `State`. Đọc theo các mũi tên có nhãn để thấy thao tác nào tạo trạng thái kế tiếp. `Draft` cung cấp hành vi `confirm()`, `Confirmed` cung cấp `ship()`, còn thao tác sai ở `Shipped` dùng đường từ chối mặc định.

### Khi áp dụng

Thử cả chuyển trạng thái hợp lệ lẫn thao tác sai. Nếu việc xác nhận thành công, các lời gọi sau phải được kiểm tra theo trạng thái mới. Đối tượng chủ nên giữ quyền đổi trạng thái từ kết quả hợp lệ.

Enum kèm bảng chuyển trạng thái có thể đủ nếu mỗi bước chỉ có điều kiện đơn giản. Các lớp trạng thái có ích khi mỗi trạng thái có nhiều hành vi riêng và việc đọc một khối điều kiện lớn trở nên khó.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao `ship()` hợp lệ sau xác nhận nhưng bị từ chối khi còn nháp?

**Đáp án.** Cùng thao tác được xử lý bởi trạng thái hiện tại. Quy tắc giao nằm ở `Confirmed`.

## Tình huống thực tế

Quy trình kho cho phép giao chỉ sau xác nhận. Các công việc như in nhãn hoặc hủy có thể được phân theo giai đoạn khi quy trình lớn dần.

## Thực hành

Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

## Lời giải Java từng bước

1. Đặt thao tác chuyển trạng thái vào triển khai riêng của mỗi state.
2. Cho hợp đồng mặc định từ chối lệnh mà state không hỗ trợ.
3. Chạy mọi lệnh bị cấm ở các mốc và kiểm tra đường đúng nháp–xác nhận–giao.

[Mã Java](vi-du-java/Lesson089.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson089.java` từ thư mục gốc.

## Lỗi thường gặp

Cài mặc định bỏ qua lệnh sai khiến caller tưởng giao hàng thành công. Cho trạng thái mặc định từ chối và viết test theo bảng chuyển.

---

[Bài trước · 88. Policy object](88-policy-object.md) · [Bài tiếp · 90. Money và currency](90-money-va-currency.md)
