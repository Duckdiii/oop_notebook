# 73. Bất biến và with-method

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kho muốn thử địa chỉ B để tính cước, nhưng vẫn cần giữ nguyên phương án A.

## Ví dụ từng bước

1. **Bắt đầu.** Shipment gốc có địa chỉ A và một danh sách hàng.
2. **Xử lý.** Gọi withAddress để tạo một Shipment khác có địa chỉ B.
3. **Kết quả.** Bản A vẫn ở địa chỉ A, bản B ở địa chỉ B. Hàng hóa giữ cùng giá trị.

**Hiểu theo cách này.** With-method là cách nói “tạo bản giống bản này nhưng đổi một thuộc tính”.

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
    A["Shipment gốc: địa chỉ A, hàng book"]
    A -->|Đọc lại bản gốc| B["Địa chỉ A, hàng book"]
    A -->|withAddress với B| C["Bản mới: địa chỉ B, hàng book"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    B ~~~ MobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Dùng withAddress tạo bản mới, giữ các trường còn lại và kiểm hai snapshot không bị thay đổi từ bên ngoài.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Một phương thức with, chẳng hạn đổi địa chỉ trong `Shipment`, tạo đối tượng mới với một phần dữ liệu được thay. Lô hàng gốc đi đến A với mặt hàng `book`. Bản mới đi đến B và vẫn mang `book`.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo nhánh tạo bản mới, địa chỉ B đi vào ảnh chụp mới, còn dữ liệu mặt hàng được giữ. Nhánh đọc bản cũ vẫn cho A. Người đang giữ tham chiếu cũ quan sát đúng trạng thái họ đã nhận ban đầu.

### Khi áp dụng

Phương thức with thường dùng constructor để áp dụng lại quy tắc dữ liệu. Nếu dùng chung một danh sách có thể sửa, hai ảnh chụp có thể đổi theo cùng một thao tác. Dùng bản sao phù hợp hoặc cấu trúc bất biến để tránh phụ thuộc đó.

Tạo bản mới phù hợp khi cần giữ lịch sử hoặc truyền một trạng thái ổn định. Kiểm tra riêng dữ liệu thay, dữ liệu giữ lại và dữ liệu gốc.

### Tự kiểm lý thuyết

**Câu hỏi.** Sau khi tạo bản giao đến B, đọc địa chỉ từ đối tượng ban đầu ra gì?

**Đáp án.** Vẫn là A. Phương thức with trả một đối tượng khác.

## Tình huống thực tế

Kho tạo phương án giao sang địa chỉ khác để báo phí, trong khi vẫn cần xem cấu hình giao hiện tại.

## Thực hành

Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

## Lời giải Java từng bước

1. Sao chép danh sách con tại constructor để giữ bất biến.
2. Tạo phiên bản mới qua `withAddress` và giữ các giá trị còn lại.
3. Thay danh sách gốc và kiểm bản cũ, bản mới cùng giữ snapshot.

[Mã Java](vi-du-java/Lesson073.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/04-vong-doi-va-ranh-gioi/vi-du-java/Lesson073.java` từ thư mục gốc.

## Lỗi thường gặp

Tưởng final làm bất biến cả danh sách bên trong sẽ để người giữ danh sách gốc sửa hai phiên bản. Sao chép cấu trúc và chỉ chia sẻ phần tử bất biến.

---

[Bài trước · 72. Builder cho cấu hình phức tạp](72-builder-cho-cau-hinh-phuc-tap.md) · [Bài tiếp · 74. Vòng đời tài nguyên](74-vong-doi-tai-nguyen.md)
