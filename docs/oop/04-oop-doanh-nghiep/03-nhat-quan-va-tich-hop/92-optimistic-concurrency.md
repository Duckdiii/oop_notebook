# 92. Optimistic concurrency

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

A và B cùng mở một đơn. A lưu trước trong khi B vẫn đang sửa bản cũ.

## Ví dụ từng bước

1. **Bắt đầu.** Cả hai đọc phiên bản 1.
2. **Xử lý.** A lưu giá trị 100 với điều kiện vẫn là phiên bản 1. Kho ghi thành công và chuyển sang phiên bản 2.
3. **Kết quả.** B gửi 200 kèm phiên bản 1 thì bị từ chối. Kho giữ 100 ở phiên bản 2.

**Hiểu theo cách này.** Khóa lạc quan cho phép đọc đồng thời, sau đó dùng phiên bản đã đọc để phát hiện ghi từ bản cũ.

## Sơ đồ minh họa

Hai caller đều đọc được phiên bản 1. Sau khi A ghi thành công, kho là phiên bản 2. Điều kiện phiên bản trong `save()` chặn việc B ghi đè dựa trên bản đọc cũ.

```mermaid
---
config:
  sequence:
    width: 68
    actorMargin: 16
    diagramMarginX: 8
    diagramMarginY: 12
    noteMargin: 4
    boxMargin: 4
    boxTextMargin: 3
    mirrorActors: false
    bottomMarginAdj: 100
    wrap: true
---
sequenceDiagram
    participant A
    participant B
    participant S as Kho
    A->>S: read()
    S-->>A: Phiên bản 1
    B->>S: read()
    S-->>B: Phiên bản 1
    A->>S: save(1, 100)
    S-->>A: true, lên 2
    B->>S: save(1, 200)
    S-->>B: false, giữ 100
```

## Mục tiêu học

Cho hai client đọc cùng version rồi kiểm lần ghi với version cũ bị từ chối và dữ liệu mới nhất còn nguyên.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Optimistic concurrency, hay kiểm soát đồng thời lạc quan, cho phép nhiều phiên đọc cùng lúc nhưng kiểm tra lại phiên bản lúc ghi. Khi A và B cùng đọc đơn ở phiên bản 1, cả hai có thể tính thay đổi trên dữ liệu đó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ tuần tự, A lưu giá trị 100 với kỳ vọng phiên bản 1 và nhận phiên bản 2. B muốn lưu 200 nhưng vẫn gửi kỳ vọng 1. Kho hiện ở phiên bản 2 nên từ chối, giữ thay đổi của A.

### Khi áp dụng

Ở cơ sở dữ liệu, câu lệnh cập nhật cần lọc theo ID và phiên bản mong đợi, rồi tăng phiên bản trong cùng câu lệnh. Số dòng cập nhật bằng 0 báo thao tác thiếu bản ghi phù hợp hoặc đã cũ.

Bên gọi có thể tải hiện trạng mới để quyết định lại hoặc báo xung đột cho người dùng. Tự thử lại hợp lý khi phép thay đổi có thể tính lại từ trạng thái mới và tác động bên ngoài được kiểm soát.

| Bước | Phiên bản trong kho | Kết quả |
| --- | ---: | --- |
| A và B cùng đọc | 1 | Cả hai giữ phiên bản dự kiến 1. |
| A ghi với phiên bản dự kiến 1 | 2 | Cập nhật một hàng. |
| B ghi với phiên bản dự kiến 1 | 2 | Cập nhật 0 hàng. Dữ liệu của A vẫn còn. |

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao B không ghi đè được thay đổi của A?

**Đáp án.** Điều kiện ghi của B yêu cầu phiên bản 1, trong khi phiên bản hiện tại đã là 2.

Đọc thêm. [Cơ chế xung đột phiên bản trên Microsoft Learn](https://learn.microsoft.com/en-us/ef/core/saving/concurrency)

## Tình huống thực tế

Nhân viên tổng đài và khách đều mở một đơn. Nếu khách cập nhật trước, lần lưu từ bản cũ của nhân viên cần phát hiện xung đột.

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
