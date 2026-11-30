# 92. Optimistic concurrency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Ghi kèm phiên bản đã đọc. Nếu bản ghi không còn đúng phiên bản, ứng dụng xử lý xung đột hoặc đọc lại và kiểm tra lại bất biến.

## Mục tiêu học

Cho hai client đọc cùng version rồi kiểm lần ghi với version cũ bị từ chối và dữ liệu mới nhất còn nguyên.

## Lý thuyết

Optimistic concurrency cho nhiều caller đọc cùng lúc và phát hiện xung đột ở bước ghi. Caller gửi phiên bản đã quan sát. Kho chỉ ghi khi phiên bản đang lưu còn khớp, rồi tăng phiên bản của kết quả.

Hai client đọc phiên bản 1. Lần ghi đầu thành công lên phiên bản 2, lần sau với dự kiến 1 bị từ chối. Trong SQL, điều kiện mã bản ghi và version cũ nằm trong cùng UPDATE. Số dòng cập nhật bằng 0 báo cần xử lý xung đột hoặc bản ghi đã mất.

Đọc lại rồi ghi thẳng sẽ ghi đè thay đổi của người khác. Nếu thử lại, đọc dữ liệu mới và đánh giá lại tiền điều kiện nghiệp vụ. Với thao tác cần người dùng chọn cách hòa nhập, trả xung đột thay vì tự ghi.

### Cơ chế và hợp đồng

Khóa lạc quan phát hiện xung đột ở điều kiện ghi. Câu `UPDATE orders SET version = version + 1 WHERE id = ? AND version = ?` minh họa kiểm version cùng lúc ghi. Kho thực tế vẫn có thể dùng khóa nội bộ. Điểm của mẫu là ứng dụng không giữ khóa trong suốt thời gian người dùng chỉnh.

### Đối chiếu thiết kế

Hai phiên cùng đọc số 1, A commit thành 2, B gửi expected 1 và cập nhật 0 dòng. Dựa vào hợp đồng để phân biệt bản ghi đã bị xóa với tranh chấp nếu cần. Retry tự động phải tải lại trạng thái và áp lại quy tắc hiện thời, thay vì dán dữ liệu cũ lên bản mới.

| Bước | Phiên bản trong kho | Kết quả |
| --- | ---: | --- |
| A và B cùng đọc | 1 | Cả hai giữ phiên bản dự kiến 1. |
| A ghi với phiên bản dự kiến 1 | 2 | Cập nhật một hàng. |
| B ghi với phiên bản dự kiến 1 | 2 | Cập nhật 0 hàng. Dữ liệu của A vẫn còn. |

### Tự kiểm lý thuyết

**Câu hỏi.** Sau conflict có nên lấy version mới và gửi lại nguyên dữ liệu đã chỉnh từ bản cũ không?

**Đáp án.** Chỉ khi nghiệp vụ xác định đó là merge hợp lệ. Nếu không, cần đọc lại, kiểm luật và cho phép người dùng giải quyết chồng lấn.

Đọc thêm. [Cơ chế xung đột phiên bản trên Microsoft Learn](https://learn.microsoft.com/en-us/ef/core/saving/concurrency)

## Tình huống thực tế

Nhân viên tổng đài và khách đều mở một đơn. Nếu khách cập nhật trước, lần lưu từ bản cũ của nhân viên cần phát hiện xung đột.

## Sơ đồ minh họa

Hai caller đều đọc được phiên bản 1. Sau khi A ghi thành công, kho là phiên bản 2. Điều kiện phiên bản trong `save()` chặn việc B ghi đè dựa trên bản đọc cũ.

```mermaid
sequenceDiagram
    participant A as Client A
    participant B as Client B
    participant S as VersionedStore
    A->>S: read()
    S-->>A: version 1
    B->>S: read()
    S-->>B: version 1
    A->>S: save(1, 100)
    S-->>A: true, version 2
    B->>S: save(1, 200)
    S-->>B: false, giữ giá trị 100
```

## Thực hành

Cho hai client đọc phiên bản 1, sau đó ghi lần lượt. Lần ghi sau báo xung đột và không ghi đè lần trước. [Bài tham khảo 92](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/92-optimistic-concurrency)

## Lời giải Java từng bước

1. Cho hai client lấy snapshot có cùng phiên bản ban đầu.
2. Chỉ ghi khi phiên bản dự kiến khớp với phiên bản hiện tại, rồi tăng phiên bản.
3. Ghi theo hai snapshot cũ và kiểm tra lần sau báo xung đột.

[Mã Java](vi-du-java/Lesson092.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson092.java` từ thư mục gốc.

## Lỗi thường gặp

Đọc lại phiên bản ngay trước lưu rồi tự ghi đè sẽ làm mất ý nghĩa kiểm tra. Dùng phiên bản người gọi đã đọc trong điều kiện ghi và xử lý xung đột rõ ràng.

---

[Bài trước · 91. Idempotency](91-idempotency.md) · [Bài tiếp · 93. Bounded Context](93-bounded-context.md)
