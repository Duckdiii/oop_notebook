# 32. Máy trạng thái của đơn

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho nhận lệnh giao trong khi cửa hàng chưa xác nhận đơn.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo đơn ở trạng thái DRAFT.
2. **Xử lý.** Gọi ship() ngay thì lỗi. Gọi confirm() trước rồi ship() mới đúng thứ tự.
3. **Kết quả.** Đường hợp lệ là DRAFT → CONFIRMED → SHIPPED.

**Hiểu theo cách này.** Máy trạng thái quy định tại mỗi trạng thái hiện tại, lệnh nào chạy được và sau lệnh sẽ ở trạng thái nào.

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

## Mục tiêu học

Lập bảng trạng thái theo từng lệnh và kiểm thử thao tác hợp lệ, vượt bước và thao tác sau hủy.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Đơn có thể đang nháp, xác nhận, giao hoặc hủy. **Máy trạng thái** là bảng nói từ trạng thái hiện tại có thể nhận lệnh nào và đi tới đâu. Trạng thái hợp lệ chưa đủ để chứng minh đơn đã đi đúng quy trình.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Bắt đầu tại DRAFT trên sơ đồ. Theo `confirm()` tới CONFIRMED rồi `ship()` tới SHIPPED. Nhánh khác dùng `cancel()` khi còn nháp. Không có mũi tên `ship()` ra từ DRAFT, nên gọi ngay sẽ báo lỗi.

### Khi áp dụng

Trong Java, từng phương thức biết trạng thái nguồn nó chấp nhận. Kiểm nguồn trước khi gán đích. Khi lệnh lỗi, đọc lại xem trạng thái giữ nguyên và không có tác dụng như ghi giờ giao.

Khi thêm hoàn trả hoặc cho hủy sau xác nhận, viết lại bảng theo cặp trạng thái và lệnh rồi kiểm cả các ô không cho phép. Nếu chỉ đọc trạng thái cuối từ kho, không thể suy ra mọi lệnh trước đó đã được gọi đúng.

### Tự kiểm lý thuyết

**Câu hỏi.** Một đơn còn nháp nhận ship() thì nên ở đâu sau lời gọi?

**Đáp án.** Vẫn ở DRAFT. Lệnh sai không đưa đơn sang trạng thái khác.

## Tình huống thực tế

Ứng dụng giao nhận nhận lệnh giao từ một tiến trình tự động. Khi đơn còn nháp, tiến trình phải nhận lỗi và giữ bản nháp để xử lý tiếp.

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
