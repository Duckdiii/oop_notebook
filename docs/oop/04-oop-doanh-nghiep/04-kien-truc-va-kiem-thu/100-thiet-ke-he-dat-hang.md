# 100. Thiết kế hệ đặt hàng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một yêu cầu bị gửi lại, một lần ghi từ bản cũ và một lỗi khi chuẩn bị sự kiện là ba vấn đề khác nhau.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo đơn A với một khóa yêu cầu và số lượng 2.
2. **Xử lý.** Gửi lại để kiểm không tạo đơn thừa. Xác nhận với phiên bản cũ hoặc cố ý làm lỗi ở bước outbox để kiểm từng đường.
3. **Kết quả.** Lệnh lỗi giữ đơn cũ. Lần xác nhận hợp lệ ghi đơn đã xác nhận cùng một sự kiện.

**Hiểu theo cách này.** Khóa yêu cầu, phiên bản và outbox lần lượt bảo vệ gửi lặp, ghi từ bản cũ và việc lưu đơn cùng ý định phát sự kiện.

## Sơ đồ minh họa

Luồng tổng hợp cho thấy ba điểm kiểm khác nhau. `place()` xử lý lặp yêu cầu. `confirm()` kiểm phiên bản và trạng thái. Bản cập nhật chỉ được ghi khi cả đơn mới và mục outbox đã sẵn sàng trong ví dụ bộ nhớ.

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
    P["place nhận khóa và số lượng 2"]
    P --> K["Khóa đã dùng: nội dung giống trả bản cũ, khác báo xung đột"]
    K -->|Khóa mới| D["Tạo đơn DRAFT, phiên bản 0"]
    D --> C["confirm kiểm phiên bản và trạng thái"]
    C --> V["Sai phiên bản hoặc đơn không còn DRAFT: từ chối"]
    V -->|Hợp lệ| T["Chuẩn bị CONFIRMED và OrderConfirmed"]
    T --> X["Ghi outbox lỗi: giữ đơn cũ<br/>Ghi được: lưu cả đơn và sự kiện"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    X ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Ghép idempotency, phiên bản và outbox, rồi kiểm ba đường lỗi gồm yêu cầu lệch payload, ghi cũ và lỗi chuẩn bị outbox.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Luồng đặt hàng ghép ba quy tắc. Khóa idempotency nhận ra lần gửi lại của cùng yêu cầu. Phiên bản chặn cập nhật từ một ảnh chụp đã cũ. Outbox giữ sự kiện cần gửi cùng trạng thái đã xác nhận. Mỗi quy tắc trả lời một câu hỏi riêng trong cùng ca sử dụng.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, đặt 2 đơn vị tạo đơn `DRAFT`. Gửi lại cùng khóa và số lượng nhận kết quả đã lưu, còn đổi số lượng gây xung đột. Đến bước `confirm` với phiên bản 0, giả lập lỗi outbox giữ đơn nháp và outbox rỗng. Lần thành công ghi `CONFIRMED`, phiên bản 1 và một sự kiện.

### Khi áp dụng

Sau khi xác nhận thành công, gửi lại lệnh xác nhận vẫn với phiên bản 0 sẽ bị từ chối vì dữ liệu đã đổi. Thử ba tình huống riêng trong Java để thấy gửi lại yêu cầu, ghi đè dữ liệu cũ và ghi dở dang được xử lý ở các điểm khác nhau.

Bản Java mô phỏng lưu cùng nhau trong bộ nhớ. Một cách triển khai thật là dùng ràng buộc duy nhất cho khóa, cập nhật có điều kiện theo phiên bản, ghi đơn và outbox trong cùng giao dịch, rồi để worker gửi sự kiện sau khi giao dịch hoàn tất.

| Ca kiểm thử | Dấu hiệu đạt |
| --- | --- |
| Cùng khóa, cùng nội dung | Cùng kết quả ban đầu, chỉ có một đơn. |
| Cùng khóa, khác nội dung | Báo xung đột và giữ đơn cũ. |
| Xác nhận với phiên bản đã cũ | Từ chối ghi và không thêm sự kiện. |
| Lỗi khi chuẩn bị outbox | Trạng thái và danh sách sự kiện giữ nguyên. |

### Tự kiểm lý thuyết

**Câu hỏi.** Sau khi giả lập lỗi outbox ở lần xác nhận, lần thử lại với phiên bản 0 còn hợp lệ không?

**Đáp án.** Có, nếu chưa có lượt thay đổi khác. Lần lỗi giữ đơn ở `DRAFT` và phiên bản 0, chưa tạo sự kiện.

## Tình huống thực tế

Lúc cao điểm, kết nối chập chờn làm khách gửi lại yêu cầu và hai tiến trình cùng xác nhận. Đơn cần được tạo một lần và sự kiện phải khớp với trạng thái đã lưu.

## Thực hành

Chạy [bài tổng hợp Java](../../05-du-an-dat-hang/README.md), sau đó thiết kế adapter SQL với transaction và viết tiêu chí cho replay, khởi động lại và xử lý lỗi. [Bài tham khảo 100](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)

## Lời giải Java từng bước

1. Chạy ví dụ tổng hợp với kho bộ nhớ, khóa yêu cầu và phiên bản đơn.
2. Ghi trạng thái xác nhận cùng bản ghi outbox, giữ cả hai nguyên vẹn nếu ghi thất bại.
3. Thử gửi lặp, ghi cạnh tranh và rollback, rồi đối chiếu tiêu chí SQL để mở rộng.

[Mã Java](vi-du-java/Lesson100.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson100.java` từ thư mục gốc.

## Lỗi thường gặp

Xem khóa yêu cầu, khóa lạc quan và outbox như cùng một cơ chế sẽ bỏ sót lỗi riêng của mỗi bước. Kiểm từng tình huống. Dùng kho bền vững và giao dịch để kiểm khả năng phục hồi sau khởi động lại.

---

[Bài trước · 99. Kiểm thử miền, adapter và luồng](99-kiem-thu-mien-adapter-va-luong.md)
