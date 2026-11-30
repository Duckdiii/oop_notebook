# 57. Extract Collaborator

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dịch vụ đặt chỗ cần cấp mã vé, nhưng cách phát mã có thể được thay sau này.

## Ví dụ từng bước

1. **Bắt đầu.** Booking nhận một TicketIds rồi đặt 2 ghế.
2. **Xử lý.** Sau khi kiểm số ghế, Booking mới nhờ TicketIds cấp mã. Yêu cầu 0 ghế bị chặn trước bước đó.
3. **Kết quả.** Lần hợp lệ đầu có T-1. Lần hợp lệ kế tiếp có T-2, không mất mã vì lần lỗi.

**Hiểu theo cách này.** Tách cộng tác viên nghĩa là giao một phần việc rõ ràng, ở đây là cấp mã, cho đối tượng riêng.

## Sơ đồ minh họa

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
    A["Booking nhận yêu cầu"] --> B{"Số ghế dương?"}
    B -->|0 ghế| C["Từ chối trước khi cấp mã"]
    B -->|2 ghế hoặc 1 ghế| D["TicketIds cấp mã tiếp theo"]
    D --> E["Hai lượt hợp lệ nhận T-1 rồi T-2"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tách TicketIds ra khỏi Booking, giữ chữ ký reserve và kiểm tra đầu ra cũ với chuỗi mã tất định.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Khi đặt hai ghế, `Booking` cần cấp một mã vé. Việc ghế có hợp lệ thuộc về đặt chỗ, còn việc chọn mã kế tiếp thuộc về `TicketIds`. Tách trách nhiệm giúp đọc ra ngay điều kiện quan trọng: chỉ cấp mã sau khi số ghế hợp lệ.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo nhánh đặt hợp lệ từ `Booking` sang nơi cấp mã. Lần đặt 2 ghế nhận `T-1`. Nhánh đặt 0 ghế dừng trước chỗ lấy mã, vì vậy lần đặt 1 ghế tiếp theo nhận `T-2`.

### Khi áp dụng

Trong ví dụ, bộ cấp mã quản lý bộ đếm. Có thể truyền cùng một bộ cấp mã cho nhiều lần đặt trong phạm vi cần dùng chung dãy số.

Nếu hệ thống thật phải cấp mã duy nhất qua nhiều tiến trình hoặc sau khi khởi động lại, cần cơ chế lưu hoặc cấp mã phù hợp. Bộ đếm Java trong một chương trình chỉ minh họa thứ tự gọi.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao đặt 0 ghế phải được kiểm tra trước khi gọi `TicketIds`?

**Đáp án.** Để lần đặt bị từ chối không làm dãy mã hợp lệ nhảy từ `T-1` sang `T-3`.

Đọc thêm. [Refactoring của Martin Fowler](https://martinfowler.com/books/refactoring.html)

## Tình huống thực tế

Hệ thống bán vé thay cách cấp mã khi phát hành ở nhiều kênh nhưng ứng dụng quét vé vẫn cần đúng định dạng phản hồi.

## Thực hành

Tách bộ tạo mã khỏi dịch vụ đặt vé. Snapshot kết quả trả về phải giữ nguyên. [Bài tham khảo 57](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/57-extract-collaborator)

## Lời giải Java từng bước

1. Giữ nguyên API `reserve(seats)` và định dạng kết quả.
2. Tách trách nhiệm cấp mã vào `TicketIds` rồi truyền cho dịch vụ.
3. Dùng cùng kỳ vọng đầu ra với các mã được cung cấp tất định.

[Mã Java](vi-du-java/Lesson057.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson057.java` từ thư mục gốc.

## Lỗi thường gặp

Vừa tách cộng tác viên vừa đổi định dạng trả về khiến khó xác định nguyên nhân lỗi. Ghi lại hành vi hiện tại và chỉ chuyển phần cấp mã.

---

[Bài trước · 56. Single Responsibility](56-single-responsibility.md) · [Bài tiếp · 58. Cohesion](58-cohesion.md)
