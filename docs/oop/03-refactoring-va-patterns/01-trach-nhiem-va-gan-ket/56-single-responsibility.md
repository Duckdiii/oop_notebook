# 56. Single Responsibility

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kế toán muốn đổi cách tính tiền. Nhóm giao diện chỉ muốn đổi tên nhãn hiển thị.

## Ví dụ từng bước

1. **Bắt đầu.** Hóa đơn có các dòng tổng cộng 70.
2. **Xử lý.** Để Invoice tính tổng, còn render chọn nhãn Amount để in cùng số đó.
3. **Kết quả.** Văn bản đổi thành Amount: 70. Tổng tiền vẫn là 70.

**Hiểu theo cách này.** Single Responsibility là gom phần việc có cùng lý do thay đổi. Tính tiền và trình bày có thể đổi độc lập.

## Sơ đồ minh họa

`Invoice.total()` quyết định phép tính. `render(invoice, label)` dùng tổng để tạo văn bản. Đổi nhãn chỉ ảnh hưởng bước trình bày.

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
    L["Danh sách dòng hàng"]
    L --> I["Invoice.total tính ra 70"]
    I --> R["render dùng tổng 70 và nhãn Amount"]
    R --> T["Văn bản: Amount: 70"]
```

## Mục tiêu học

Chạy cùng kiểm thử tổng tiền trước và sau khi tách định dạng hóa đơn, rồi đổi nhãn mà không ảnh hưởng phép tính.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hóa đơn có hai việc dễ lẫn vào nhau. Tính tổng 70 là áp dụng quy tắc tiền. In chữ `Amount` là chọn cách trình bày. SRP, nguyên tắc một trách nhiệm, yêu cầu đặt những phần có cùng lý do thay đổi gần nhau. Người sửa mẫu in và người sửa cách tính thuế có thể làm việc độc lập.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, đọc phần tính tổng trước rồi nhìn nơi kết quả được chuyển sang bộ trình bày. Đổi nhãn hiển thị thì luồng tính vẫn cho 70. Nếu sửa trình bày mà tổng đổi theo, hãy tìm chỗ hai việc đang dùng chung một đoạn xử lý.

### Khi áp dụng

Với `Invoice`, giữ phép cộng và quy tắc về tiền ở mô hình tính toán. Bộ trình bày lấy kết quả đã tính để tạo chuỗi, nên có thể thử riêng hai đầu ra: số và văn bản.

Xác định trách nhiệm bằng yêu cầu thay đổi. Một lớp có nhiều phương thức vẫn có thể cùng chịu trách nhiệm về cách tính hóa đơn. Tách theo từng phương thức sẽ khiến một quy tắc bị rải ở nhiều nơi.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi đổi chữ hiển thị thành `Amount`, kiểm tra gì?

**Đáp án.** Tổng vẫn là 70 và chuỗi mới có nhãn mong muốn.

## Tình huống thực tế

Bộ phận kế toán đổi quy tắc thuế, còn nhóm giao diện đổi câu hiển thị trên hóa đơn. Hai thay đổi cần được triển khai độc lập.

## Thực hành

Tách cách trình bày khỏi tính tiền. Dùng cùng test tổng trước và sau thay đổi. [Bài tham khảo 56](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/56-single-responsibility)

## Lời giải Java từng bước

1. Giữ quy tắc tính tiền trong `Invoice`.
2. Tách trình bày sang `render` để định dạng thay đổi độc lập.
3. Kiểm tra đầu ra cũ và xác nhận đổi nhãn không đổi tổng.

[Mã Java](vi-du-java/Lesson056.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson056.java` từ thư mục gốc.

## Lỗi thường gặp

Tách lớp theo số dòng thường để lại quy tắc đổi cùng nhau ở nhiều nơi. Tìm lý do thay đổi và giữ phép tính, trình bày ở đúng nơi.

---

[Bài trước · 55. Thực hành tổng hợp hệ đặt hàng](../../02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/55-thuc-hanh-tong-hop-he-dat-hang.md) · [Bài tiếp · 57. Extract Collaborator](57-extract-collaborator.md)
