# 04. Đóng gói trạng thái

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hai cửa ra vào cần hai bộ đếm khách riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo bộ đếm A và B, mỗi bộ bắt đầu ở 0.
2. **Xử lý.** Một khách đi qua cửa A, nên chỉ gọi increment() trên bộ A.
3. **Kết quả.** A lên 1, B giữ 0. Reset A đưa số đếm A về 0.

**Hiểu theo cách này.** Đóng gói nghĩa là thao tác tăng và đặt lại do bộ đếm quản lý. Bên ngoài gọi phương thức để yêu cầu thay đổi.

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
    Z["Hai bộ đếm bắt đầu ở 0"]
    Z -->|Gọi increment trên A| A["A: 0 → 1"]
    Z -->|Không gọi trên B| B["B: vẫn là 0"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    A ~~~ MobileSpace
    B ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Thay đổi giá trị bộ đếm qua phương thức công khai và chứng minh reset một bộ đếm không ảnh hưởng bộ đếm khác.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai cửa có hai bộ đếm cùng bắt đầu ở 0. Con số mỗi bộ đang giữ là **trạng thái** của bộ đó. **Đóng gói** nghĩa là giữ quyền đổi con số trong lớp Counter, rồi cho bên ngoài yêu cầu tăng hoặc đặt lại qua phương thức.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ tách A và B sau khi chỉ gọi `increment()` trên A. A lên 1, B vẫn ở 0. Nếu sau đó gọi `reset()` trên A, chỉ A về 0. Dùng hai lần `new` để tự thấy mỗi bộ có trạng thái riêng.

### Khi áp dụng

`private` ngăn caller gán trực tiếp trường `value`. Phép tăng dùng `Math.incrementExact` để báo lỗi khi kết quả vượt kiểu int. Khi phép tính bên phải báo lỗi, phép gán chưa diễn ra nên số cũ vẫn được giữ.

Nếu viết `Counter b = a` thì hai biến chỉ chung một bộ. Nếu nhiều luồng dùng chung bộ đếm, cần phối hợp việc đọc, tăng và ghi. Khả năng che trường bằng private không đảm bảo các luồng tăng an toàn.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu A và B cùng chỉ một Counter, sau khi tăng qua A thì B đọc được gì?

**Đáp án.** B đọc số mới. Hai tên biến đang nhìn cùng một bộ đếm.

## Tình huống thực tế

Bảng đếm khách có một bộ đếm cho mỗi cửa. Khi đổi ca, nhân viên có thể đặt lại riêng cửa của mình.

## Thực hành

Viết bộ đếm có tăng và reset. Hai bộ đếm hoạt động độc lập và reset đưa số đếm về 0. [Bài tham khảo 04](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/04-counter)

## Lời giải Java từng bước

1. Giữ `value` riêng tư và công bố `increment`, `reset`, `value`.
2. Tạo hai instance để kiểm tra trạng thái riêng của mỗi bộ đếm.
3. Đặt lại bộ đếm đã tăng và kiểm tra về 0.

[Mã Java](vi-du-java/Lesson004.java) · Chạy `java --source 17 docs/oop/01-nen-tang/01-lop-va-doi-tuong/vi-du-java/Lesson004.java` từ thư mục gốc.

## Lỗi thường gặp

Cho bên ngoài gán trực tiếp value khiến bất kỳ màn hình nào cũng sửa được số đếm. Giữ trường private và đặt thao tác tăng, đặt lại trong lớp.

---

[Bài trước · 03. Giá trị tính từ dữ liệu gốc](03-gia-tri-tinh-tu-du-lieu-goc.md) · [Bài tiếp · 05. Phương thức và dữ liệu của instance](05-phuong-thuc-va-du-lieu-cua-instance.md)
