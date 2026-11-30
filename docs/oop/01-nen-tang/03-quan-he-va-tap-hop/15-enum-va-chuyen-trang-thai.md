# 15. Enum và chuyển trạng thái

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đơn hàng đã bị hủy. Một yêu cầu xác nhận đến muộn.

## Ví dụ từng bước

1. **Bắt đầu.** Đơn ban đầu là nháp. Khách gọi hủy, đơn chuyển sang CANCELLED.
2. **Xử lý.** Yêu cầu confirm() kiểm trạng thái hiện tại. Nó chỉ nhận đơn còn DRAFT.
3. **Kết quả.** Xác nhận bị từ chối. Đơn tiếp tục ở trạng thái hủy.

**Hiểu theo cách này.** Enum liệt kê các trạng thái có thể tồn tại. Quy tắc chuyển trạng thái cho biết lệnh nào được dùng tại mỗi trạng thái.

## Sơ đồ minh họa

```mermaid
flowchart TD
    D["Bắt đầu: DRAFT"]
    D -->|confirm| F["CONFIRMED"]
    D -->|cancel| C["CANCELLED"]
    F ~~~ C
    C -->|Thử confirm| E["Bị từ chối, vẫn CANCELLED"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Mô tả đường chuyển hợp lệ bằng enum và kiểm tra lệnh bị từ chối giữ trạng thái ban đầu.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một đơn có thể còn nháp, đã xác nhận hoặc đã hủy. **Enum** khai báo những tên trạng thái được dùng. **Chuyển trạng thái** là hành động đưa đơn từ một tên trạng thái sang tên khác, với điều kiện phù hợp.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo mũi tên trên hình, đơn mới bắt đầu ở DRAFT. Từ đó bạn có thể `confirm()` hoặc `cancel()`. Khi đang ở CANCELLED, thử xác nhận đi tới ô từ chối và đơn vẫn ở trạng thái đã hủy.

### Khi áp dụng

Điều kiện cần kiểm là trạng thái hiện tại, trước khi đổi. Nếu đưa cho caller một setter chọn bất kỳ trạng thái, caller vẫn có thể gán một giá trị enum hợp lệ nhưng đi sai quy trình.

Để thử hành vi, kiểm cả đường hợp lệ và trường hợp bị chặn rồi đọc lại trạng thái. Với hệ thống nhận lệnh qua mạng, còn cần quy định nếu cùng lệnh xác nhận gửi lại thì báo lỗi hay trả lại kết quả đã có.

| Trạng thái hiện tại | `confirm()` | `cancel()` |
| --- | --- | --- |
| `DRAFT` | Đổi sang `CONFIRMED` | Đổi sang `CANCELLED` |
| `CONFIRMED` | Từ chối | Từ chối |
| `CANCELLED` | Từ chối | Từ chối |

### Tự kiểm lý thuyết

**Câu hỏi.** CANCELLED là một enum hợp lệ. Vậy có thể đổi nó sang CONFIRMED chỉ vì tên đích cũng hợp lệ không?

**Đáp án.** Không. Enum kiểm tên trạng thái. Quy tắc chuyển mới quyết định được phép đi từ đâu tới đâu.

## Tình huống thực tế

Nhân viên gọi xác nhận sau khi khách đã hủy đơn. Hệ thống phải giữ trạng thái hủy và dừng việc chuẩn bị hàng.

## Thực hành

Xác nhận đơn nháp thành công. Xác nhận đơn đã hủy bị từ chối và vẫn giữ trạng thái cũ. [Bài tham khảo 15](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/15-order-status)

## Lời giải Java từng bước

1. Khai báo enum chứa ba trạng thái của ví dụ.
2. Buộc xác nhận và hủy đi qua `requireDraft()` trước khi cập nhật.
3. Thử xác nhận đơn đã hủy và kiểm tra trạng thái vẫn là `CANCELLED`.

[Mã Java](vi-du-java/Lesson015.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson015.java` từ thư mục gốc.

## Lỗi thường gặp

Cung cấp setStatus cho mọi caller sẽ cho phép nhảy thẳng từ hủy sang xác nhận. Đặt điều kiện nguồn trong từng hành động nghiệp vụ.

---

[Bài trước · 14. Tổng hợp đối tượng con](14-tong-hop-doi-tuong-con.md) · [Bài tiếp · 16. Biểu diễn chuẩn](16-bieu-dien-chuan.md)
