# 07. Đối tượng bất biến

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn kéo một chấm trên màn hình, nhưng vẫn cần nhớ vị trí cũ để hoàn tác.

## Ví dụ từng bước

1. **Bắt đầu.** Chấm gốc ở tọa độ (2, 3).
2. **Xử lý.** Dịch sang trái 1 và lên 4 bằng translate(-1, 4).
3. **Kết quả.** Nhận điểm mới (1, 7). Điểm gốc vẫn ở (2, 3).

**Hiểu theo cách này.** Bất biến trong bài này nói về đối tượng không đổi sau khi tạo. Khi cần giá trị khác, ta tạo đối tượng mới.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Điểm gốc 2,3"] --> B["Dịch trái 1, lên 4"]
    B --> C["Điểm mới 1,7"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Trả một điểm mới từ phép dịch chuyển và kiểm tra điểm gốc không bị sửa.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Bạn kéo điểm từ (2, 3) sang chỗ mới nhưng cần nhớ chỗ cũ. **Đối tượng bất biến** là đối tượng có dữ liệu giữ nguyên sau khi tạo. Muốn đổi tọa độ, ta nhận một điểm khác thay vì sửa điểm hiện có.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ đi từ (2, 3) qua độ dịch (−1, +4) tới (1, 7). Ô cuối là kết quả trả về. Nếu chỉ gọi `point.translate(-1, 4)` mà bỏ qua giá trị trả về, biến `point` vẫn chỉ điểm ở ô đầu.

### Khi áp dụng

Record của bài giữ hai tọa độ nguyên, nên không có danh sách hay đối tượng con để vô tình sửa. Nếu một record chứa danh sách mutable, vẫn cần sao hoặc dùng dữ liệu con bất biến để giữ cam kết này.

Khi muốn thêm constructor tạo gốc tọa độ, có thể chuyển về cùng đường tạo bằng `this(0, 0)`. Nhiều tên hoặc chữ ký tạo khác nhau vẫn có thể dùng một nơi kiểm dữ liệu, tránh việc mỗi đường có một bộ quy tắc.

### Tự kiểm lý thuyết

**Câu hỏi.** Bạn lưu điểm cũ vào biến `before` rồi tạo điểm dịch chuyển. Vì sao hoàn tác chỉ cần dùng lại `before`?

**Đáp án.** Vì phép dịch trả điểm mới. Điểm mà `before` chỉ tới chưa bị sửa.

Xem liên hệ. [bài 17](../03-quan-he-va-tap-hop/17-snapshot-danh-sach.md).

## Tình huống thực tế

Trình vẽ có thể giữ điểm gốc để hoàn tác thao tác kéo thả, trong khi hiển thị một điểm mới trên canvas.

## Thực hành

Dịch (2, 3) thêm (−1, 4). Điểm gốc giữ nguyên, điểm mới là (1, 7). [Bài tham khảo 07](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/07-point)

## Lời giải Java từng bước

1. Giữ tọa độ trong một `record` bất biến.
2. Tạo điểm mới từ tọa độ cũ và độ dịch.
3. Kiểm tra đồng thời điểm gốc và điểm mới.

[Mã Java](vi-du-java/Lesson007.java) · Chạy `java --source 17 docs/oop/01-nen-tang/02-bat-bien-va-gia-tri/vi-du-java/Lesson007.java` từ thư mục gốc.

## Lỗi thường gặp

Sửa tọa độ chung rồi trả lại this sẽ làm chức năng undo thấy cả hai bản giống nhau. Dùng giá trị bất biến và tạo kết quả mới.

---

[Bài trước · 06. Hành động bảo vệ số dư](06-hanh-dong-bao-ve-so-du.md) · [Bài tiếp · 08. Mã và dữ liệu mô tả](08-ma-va-du-lieu-mo-ta.md)
