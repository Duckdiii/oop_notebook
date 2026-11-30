# 48. Lớp trừu tượng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Gói cơ bản và gói nâng cao hết hạn theo cùng cách nhưng có giá khác.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo Basic và Premium với cùng ngày hết hạn.
2. **Xử lý.** Cả hai dùng activeOn() của Plan. Phép tính giá do mỗi loại cung cấp.
3. **Kết quả.** Cả hai còn hiệu lực ngày trước hạn và hết hiệu lực đúng mốc.

**Hiểu theo cách này.** Lớp trừu tượng giữ phần dùng chung và yêu cầu lớp cụ thể điền phần còn thiếu.

## Sơ đồ minh họa

```mermaid
flowchart TD
    P["Plan có activeOn(date) dùng chung"]
    P --> B["Basic kế thừa Plan, cài monthlyPrice()"]
    P --> R["Premium kế thừa Plan, cài monthlyPrice()"]
    B ~~~ R

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Chia sẻ phép kiểm tra hạn trong Plan và chứng minh hai subtype tính giá khác nhau trên cùng ngày.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Gói Basic và Premium cùng có hạn. Chúng khác cách tính giá. **Lớp trừu tượng** giữ phần làm chung nhưng để lại phần lớp cụ thể phải điền. Ta dùng biến kiểu Plan được, còn khi tạo cần một gói cụ thể.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ cho thấy Basic và Premium dùng phần chung của Plan. Phương thức `activeOn` ở Plan dùng chung quy tắc ngày. `monthlyPrice` ở hai nhánh cho giá khác. Tại đúng mốc hết hạn, cả hai dừng hiệu lực.

### Khi áp dụng

Constructor của Plan vẫn chạy khi tạo gói con và có thể giữ dữ liệu chung. Nếu mọi loại phải tính hạn giống nhau, có thể giữ activeOn final. Chọn một điểm mở rộng phù hợp cho giá mà không trao quyền đổi quy tắc ngày.

Nếu một kiểu khác chỉ có khả năng báo giá nhưng không dùng chung ngày hết hạn, dùng interface hoặc một đối tượng tính giá riêng phù hợp hơn ép nó làm con của Plan.

### Tự kiểm lý thuyết

**Câu hỏi.** `Plan p = new Basic(...)` có hợp lệ không?

**Đáp án.** Có. Biến dùng kiểu chung. Đối tượng thực tế được tạo từ Basic, lớp có đủ cài đặt.

Đọc thêm. [Đặc tả Java 17 về lớp](https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html)

## Tình huống thực tế

Nền tảng đăng ký có gói cơ bản và nâng cao cùng hết hạn tại một mốc nhưng có mức phí tháng khác nhau.

## Thực hành

Viết hai gói dịch vụ cùng kiểm tra thời hạn, nhưng tính giá khác nhau. [Bài tham khảo 48](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/48-abstract-class)

## Lời giải Java từng bước

1. Đưa kiểm tra hạn gói vào lớp trừu tượng `Plan`.
2. Mỗi lớp con cài đặt `monthlyPrice()` theo mức giá của mình.
3. Cùng một ngày hết hạn được đánh giá giống nhau ở cả hai gói.

[Mã Java](vi-du-java/Lesson048.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson048.java` từ thư mục gốc.

## Lỗi thường gặp

Cho lớp con override luôn activeOn có thể làm cách tính ngày hết hạn bị lệch. Giữ hợp đồng thời hạn ở lớp cơ sở và mở điểm thay đổi cho giá.

---

[Bài trước · 47. Đa hình trong kiểm tra dữ liệu](../03-da-hinh-va-hop-dong/47-da-hinh-trong-kiem-tra-du-lieu.md) · [Bài tiếp · 49. Chọn interface hoặc abstract class](49-chon-interface-hoac-abstract-class.md)
