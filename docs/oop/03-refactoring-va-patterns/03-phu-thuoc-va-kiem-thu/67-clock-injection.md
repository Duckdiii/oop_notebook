# 67. Clock injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn cần kiểm vé hết hạn và đo mất bao lâu để xử lý. Đó là hai câu hỏi về thời gian khác nhau.

## Ví dụ từng bước

1. **Bắt đầu.** Cố định đồng hồ lúc trước hạn một giây hoặc đúng hạn.
2. **Xử lý.** Dùng Clock để so giờ vé. Dùng nguồn số đếm đơn điệu riêng để đo khoảng thời gian.
3. **Kết quả.** Trước hạn vé hợp lệ, đúng hạn thì hết hạn. Bộ đếm tăng 25 cho kết quả đo 25.

**Hiểu theo cách này.** Đồng hồ lịch nói “lúc nào?”. Nguồn đơn điệu giúp trả lời “đã qua bao lâu?”.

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
    A["Cần biết gì về thời gian?"]
    A -->|Kiểm hạn vé| B["Clock: trước hạn còn hiệu lực, đúng hạn thì hết"]
    A -->|Đo thời lượng| C["Nguồn tick: lấy hiệu, được 25"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chọn Clock cho thời điểm lịch và nguồn tick đơn điệu cho thời lượng, rồi kiểm thử hai loại thời gian bằng nguồn giả.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Đồng hồ thời điểm trả lời câu hỏi bây giờ là lúc nào, ví dụ vé đã đến hạn chưa. Đồng hồ đơn điệu trả lời từ lúc bắt đầu đã trôi qua bao lâu. Hai câu hỏi khác nhau vì đồng hồ hệ thống có thể được chỉnh trong lúc đang đo.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Lần theo hai nhánh của sơ đồ. Nhánh thời điểm so thời gian hiện tại với hạn. Trước hạn còn hiệu lực, ngay tại hạn hết hiệu lực theo quy tắc bài. Nhánh đo độ trễ lấy tick sau trừ tick trước, thu được 25 đơn vị tick.

### Khi áp dụng

Truyền `Clock` vào mã cần biết thời điểm giúp bài kiểm tra đứng tại một thời khắc cố định và thử chính xác mốc hết hạn. Giữ rõ đơn vị cho phép đo thời lượng.

Dùng nguồn tick đơn điệu như `System.nanoTime()` để tính độ chênh trong cùng tiến trình. Giá trị tuyệt đối của tick không phải dấu thời gian để hiển thị hoặc lưu thành ngày giờ.

### Tự kiểm lý thuyết

**Câu hỏi.** Muốn thử đúng khoảnh khắc vé hết hạn, dùng nguồn nào?

**Đáp án.** Dùng `Clock` được cố định ở thời điểm bằng hạn. Tick dùng để đo khoảng thời gian.

Đọc thêm. [Tài liệu Clock của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Clock.html) · [Tài liệu System.nanoTime của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/System.html#nanoTime%28%29)

## Tình huống thực tế

Một vé hết hạn theo mốc lịch, còn báo cáo hiệu năng đo thời gian xử lý yêu cầu qua chênh lệch giữa hai lần đọc.

## Thực hành

Test ngày hết hạn bằng Clock.fixed. Đo thời lượng bằng hiệu hai lần gọi nanoTime. [Bài tham khảo 67](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/67-clock-injection)

## Lời giải Java từng bước

1. Dùng `Clock` cho hạn hiệu lực theo lịch.
2. Dùng nguồn số tick riêng cho đo khoảng thời gian và lấy hiệu hai lần đọc.
3. Tiêm `Clock.fixed` và tick giả để khẳng định chính xác hai kết quả.

[Mã Java](vi-du-java/Lesson067.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson067.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng giờ hệ thống để đo elapsed có thể sai khi máy chỉnh đồng hồ. Dùng nguồn đơn điệu cho khoảng thời gian và Clock.fixed cho test mốc lịch.

---

[Bài trước · 66. Dependency Inversion](66-dependency-inversion.md) · [Bài tiếp · 68. In-memory fake](68-in-memory-fake.md)
