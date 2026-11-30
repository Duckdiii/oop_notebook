# 32. Máy trạng thái của đơn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Liệt kê các lệnh hợp lệ theo trạng thái. Báo lỗi trước khi sửa bất kỳ dữ liệu nào.

## Mục tiêu học

Lập bảng trạng thái theo từng lệnh và kiểm thử thao tác hợp lệ, vượt bước và thao tác sau hủy.

## Lý thuyết

Máy trạng thái định nghĩa các trạng thái cùng lệnh có thể chuyển giữa chúng. Bài có nháp, xác nhận, giao và hủy. Lệnh giao chỉ áp dụng khi đơn đã xác nhận. Lệnh hủy trong ví dụ áp dụng ở nháp.

Mỗi lệnh chọn nguồn và đích, rồi `transition` kiểm trạng thái nguồn trước khi ghi. Quy tắc này giữ các điều kiện cùng một chỗ mà vẫn có tên nghiệp vụ rõ ràng cho caller.

Có thể lập bảng với một hàng cho mỗi trạng thái và cột cho mỗi lệnh. Điền đích cho lệnh được phép và lỗi cho trường hợp còn lại. Bảng là đầu vào tốt cho kiểm thử, đặc biệt khi thêm hoàn trả hoặc hủy sau xác nhận.

### Cơ chế và hợp đồng

Luật trạng thái và luật đường đi cần kiểm riêng. Enum có thể xác nhận giá trị SHIPPED thuộc tập trạng thái. Lịch sử nghiệp vụ còn đòi một lệnh xác nhận đã xảy ra trước khi giao. Một hàng hợp lệ trong cơ sở dữ liệu chưa chứng minh được đường chuyển đã đi qua.

### Đối chiếu thiết kế

Lập ma trận cho từng hành động với đích và lý do từ chối. Nếu cần khôi phục đối tượng từ lưu trữ, dùng đường rehydrate có kiểm trạng thái hợp lệ và giữ quyền thay đổi qua hành động miền. Ràng buộc lịch sử đặc biệt có thể cần trạng thái bổ sung, ví dụ đã giao bao nhiêu phần.

### Tự kiểm lý thuyết

**Câu hỏi.** Sau một lệnh ship khi đơn còn nháp, nên test gì ngoài việc bắt ngoại lệ?

**Đáp án.** Kiểm trạng thái vẫn nháp và không có tác dụng bên ngoài như ghi giờ giao hoặc phát sự kiện báo giao.

## Tình huống thực tế

Ứng dụng giao nhận nhận lệnh giao từ một tiến trình tự động. Khi đơn còn nháp, tiến trình phải nhận lỗi và giữ bản nháp để xử lý tiếp.

## Sơ đồ minh họa

Mũi tên ghi tên lệnh hợp lệ. Ví dụ cho phép hủy từ `DRAFT`, còn `ship()` chỉ chuyển được từ `CONFIRMED`. Một lệnh không có cạnh đi ra từ trạng thái hiện tại bị từ chối và giữ nguyên trạng thái.

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> CONFIRMED : confirm()
    DRAFT --> CANCELLED : cancel()
    CONFIRMED --> SHIPPED : ship()
    SHIPPED --> [*]
    CANCELLED --> [*]
```

## Thực hành

Kiểm tra xác nhận rồi giao, giao từ nháp, và xác nhận lại sau khi hủy. [Bài tham khảo 32](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/32-order-state-machine)

## Lời giải Java từng bước

1. Định nghĩa trạng thái bằng enum và hành động bằng phương thức riêng.
2. Mỗi hành động kiểm tra trạng thái nguồn trước khi ghi trạng thái đích.
3. Thử giao từ nháp, giao sau xác nhận và xác nhận sau hủy.

[Mã Java](vi-du-java/Lesson032.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson032.java` từ thư mục gốc.

## Lỗi thường gặp

Kiểm trạng thái sau khi đã ghi đích làm lần gọi sai vẫn thay đổi đơn. Xác thực trạng thái nguồn trước cập nhật và kiểm cả đường bị từ chối.

---

[Bài trước · 31. Bất biến nhiều trường](31-bat-bien-nhieu-truong.md) · [Bài tiếp · 33. Phân cấp kiểu](../02-ke-thua-va-composition/33-phan-cap-kieu.md)
