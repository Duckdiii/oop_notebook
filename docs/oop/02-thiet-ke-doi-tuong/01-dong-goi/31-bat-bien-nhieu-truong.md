# 31. Bất biến nhiều trường

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Phòng họp được đặt 9–10 giờ. Bạn muốn đặt tiếp 10–11 giờ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo hai khoảng [9, 10) và [10, 11).
2. **Xử lý.** Hai khoảng dùng quy ước không tính mốc kết thúc, nên giờ 10 không thuộc ca thứ nhất.
3. **Kết quả.** Hai ca không trùng. Một khoảng có giờ bắt đầu bằng giờ kết thúc bị từ chối.

**Hiểu theo cách này.** Bất biến nhiều trường kiểm các giá trị trong quan hệ với nhau. Mỗi giờ riêng có thể hợp lệ nhưng cặp giờ mới quyết định.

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
    A["Ca A: từ 09:00 đến trước 10:00"]
    A --> B["Ca B: từ 10:00 đến trước 11:00"]
    B --> C["10:00 chỉ thuộc ca B"]
    C --> D["Hai ca không trùng"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo khoảng thời gian hợp lệ và xác định chính xác giao nhau theo quy ước đầu phải mở.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai giờ 9 và 10 đều là số hợp lệ, nhưng khoảng 10–9 không hợp lệ. **Bất biến nhiều trường** là quy tắc cần nhìn các giá trị cùng nhau, ở đây giờ đầu phải nhỏ hơn giờ cuối.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ lấy ca 09:00 đến trước 10:00 và ca 10:00 đến trước 11:00. Điểm 10:00 chỉ thuộc ca sau. Cách ghi `[9, 10)` nghĩa là tính đầu 9 và loại cuối 10.

### Khi áp dụng

Hai khoảng A, B trùng nếu đầu A nhỏ hơn cuối B và đầu B nhỏ hơn cuối A. Phép so chặt giúp hai ca chạm biên không trùng. Constructor chặn khoảng có hai đầu bằng nhau trước khi dùng quy tắc này.

Nếu muốn dời [9,10) sang [11,12), cập nhật từng đầu có thể tạo trạng thái trung gian sai. Dùng thao tác nhận cả cặp giờ mới. Với thời gian thật, thống nhất múi giờ và quy ước cuối mở trước khi so.

### Tự kiểm lý thuyết

**Câu hỏi.** [9,10) và [10,11) có giành nhau mốc 10 không?

**Đáp án.** Không. 10 chỉ tính ở ca 10–11, nên hai phòng đặt liền nhau được.

## Tình huống thực tế

Lịch mượn phòng cho phép một ca 9:00–10:00 và ca sau bắt đầu đúng 10:00 mà không báo trùng.

## Thực hành

Tạo hai khoảng chạm biên và quy ước [start, end). Kiểm tra chúng không chồng lấn. [Bài tham khảo 31](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/31-time-slot)

## Lời giải Java từng bước

1. Kiểm tra `start < end` cùng lúc khi tạo khoảng.
2. Quy ước đầu phải mở và so start của mỗi khoảng với end của khoảng kia.
3. Kiểm tra chạm biên, chồng lấn và khoảng rỗng.

[Mã Java](vi-du-java/Lesson031.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/01-dong-goi/vi-du-java/Lesson031.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng <= khi dò giao nhau làm hai khoảng chạm biên bị coi là trùng. Dùng so sánh nghiêm ngặt và từ chối start >= end khi tạo.

---

[Bài trước · 30. Bảo vệ dữ liệu nhạy cảm](30-bao-ve-du-lieu-nhay-cam.md) · [Bài tiếp · 32. Máy trạng thái của đơn](32-may-trang-thai-cua-don.md)
