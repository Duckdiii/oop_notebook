# 96. Event sourcing

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn muốn dựng lại số lượng mà không đọc một con số cuối đã lưu riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Dòng sự kiện có lần đầu tăng 2, lần sau tăng 3.
2. **Xử lý.** Đọc theo sequence. Cộng 2 rồi 3 để dựng trạng thái; phần đọc riêng nhớ mã đã xử lý để tránh cộng lặp.
3. **Kết quả.** Snapshot có số lượng 5 ở phiên bản 2. Phát lại vào projection không làm tổng lên 10.

**Hiểu theo cách này.** Event sourcing coi chuỗi sự kiện là nguồn dữ liệu gốc. Trạng thái hiện tại được dựng lại bằng cách áp dụng chuỗi đó.

## Sơ đồ minh họa

Cùng chuỗi sự kiện phục vụ hai mục tiêu. `replay` áp dụng theo `sequence` để dựng snapshot. Projection có quy tắc riêng là bỏ qua event ID đã thấy khi nhận giao lặp.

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
    E["Dòng sự kiện: cộng 2 rồi cộng 3"]
    E --> R["replay kiểm số thứ tự"]
    R --> S["Hợp lệ: phiên bản 2, số lượng 5<br/>Lệch thứ tự: từ chối"]
    E --> P["Projection kiểm mã sự kiện"]
    P --> U["Mã mới: cộng và nhớ<br/>Mã lặp: bỏ qua, tổng vẫn 5"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    S ~~~ MobileSpace
    U ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Replay chuỗi sự kiện theo version để dựng snapshot và kiểm projection gặp sự kiện lặp chỉ áp dụng một lần.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Event sourcing lưu chuỗi sự kiện làm nguồn dữ liệu chính. Ví dụ trạng thái số lượng được dựng từ `e1` cộng 2 rồi `e2` cộng 3. Đọc chuỗi theo thứ tự cho số lượng 5. Replay là việc chạy lại các sự kiện để dựng kết quả.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, hai sự kiện đi vào bước dựng trạng thái, cho ảnh chụp ở phiên bản 2 với số lượng 5. Nhánh projection nhận sự kiện lặp thì nhận diện qua ID để tránh cộng lại phần đã xử lý.

### Khi áp dụng

Snapshot ghi nhớ kết quả tại một phiên bản để lần sau chỉ chạy các sự kiện sau mốc đó. Chuỗi sự kiện vẫn dùng được để tái dựng. Giữ thứ tự theo dòng sự kiện của từng đối tượng, và kiểm soát phiên bản lúc ghi thêm.

Hợp đồng sự kiện tồn tại lâu hơn mã đang chạy. Khi đổi cấu trúc, cần cách đọc dữ liệu cũ và bài thử chạy lại sự kiện của các phiên bản đã có.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu tạo lại từ `e1` và `e2`, trạng thái phải có gì?

**Đáp án.** Số lượng 5 ở phiên bản 2. Snapshot cho cùng kết quả và chỉ rút ngắn thời gian tái dựng.

Đọc thêm. [Event sourcing trên Azure Architecture Center](https://learn.microsoft.com/azure/architecture/patterns/event-sourcing)

## Tình huống thực tế

Một nhóm cần dựng lại số lượng đặt tại một version để đối soát. Projection có thể đọc lại một đoạn sau khi khởi động lại.

## Thực hành

Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

## Lời giải Java từng bước

1. Dùng event có số thứ tự và chỉ chấp nhận replay liên tục để dựng trạng thái.
2. Áp dụng phép thay đổi của từng event lên snapshot mới.
3. Dùng mã event để projection bỏ lượt đọc trùng và thử một luồng thiếu sự kiện.

[Mã Java](vi-du-java/Lesson096.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson096.java` từ thư mục gốc.

## Lỗi thường gặp

Lấy timestamp thay cho sequence có thể làm đảo thứ tự khi mốc trùng. Kiểm phiên bản liên tục khi replay và lưu định danh event đã áp dụng cho projection lâu bền.

---

[Bài trước · 95. CQRS ở mức đơn giản](95-cqrs-o-muc-don-gian.md) · [Bài tiếp · 97. Saga và bù trừ](97-saga-va-bu-tru.md)
