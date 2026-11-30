# 62. Handler registry

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Người dùng yêu cầu xuất báo cáo theo mã TAG. Hệ thống cần tìm đúng bộ xuất.

## Ví dụ từng bước

1. **Bắt đầu.** Đăng ký mỗi ReportHandler dưới một mã.
2. **Xử lý.** Khi nhận TAG, chương trình tìm handler trong map rồi chuyển dữ liệu A cho nó.
3. **Kết quả.** Kết quả là [A]. Mã không có hoặc hai handler trùng mã đều báo lỗi.

**Hiểu theo cách này.** Registry là bảng tra từ mã tới cách xử lý tương ứng.

## Sơ đồ minh họa

Lỗi cấu hình được phát hiện khi dựng map. Lỗi tra cứu xuất hiện sau đó nếu caller yêu cầu mã chưa được đăng ký. Khi tìm được handler, registry chuyển phần render cho handler.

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
    H["Đăng ký ReportHandler"]
    H --> V["Kiểm mã trùng: trùng thì báo lỗi"]
    V -->|Mã không trùng| Q["Tra handler theo mã"]
    Q --> E["Kiểm kết quả: mã lạ thì báo lỗi"]
    E -->|Tìm thấy TAG| R["render chuyển A thành [A]"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Đăng ký handler theo khóa, chọn handler theo yêu cầu và phát hiện khóa trùng, khóa không tồn tại.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Registry là bảng tra cứu theo khóa. Ví dụ, kiểu `TAG` trỏ tới bộ định dạng biến `A` thành `[A]`. Khi mọi bộ định dạng cùng hợp đồng, phần điều phối có thể tìm phần xử lý bằng khóa rồi gọi nó như những lựa chọn khác.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo đường từ mã kiểu đến registry: tra khóa `TAG`, lấy bộ định dạng, chuyển `A` vào và nhận `[A]`. Nhánh không tìm thấy khóa dừng với lỗi để người gọi biết kiểu đó chưa được cấu hình.

### Khi áp dụng

Muốn đăng ký thêm định dạng, chọn khóa rõ nghĩa và đăng ký tại nơi lắp ghép. Từ chối khóa bị trùng ngay khi đăng ký giúp phát hiện hai nơi cùng nhận một nhiệm vụ.

Một bảng tra cứu phù hợp khi lựa chọn mang mã rõ ràng và mở rộng thường xuyên. Với vài nhánh cố định, đọc một `switch` có thể dễ hơn. Chốt cách xử lý khóa lạ thay vì để giá trị `null` đi sâu vào luồng.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu hai bộ định dạng cùng đăng ký `TAG`, cần xử lý ra sao?

**Đáp án.** Báo lỗi đăng ký trùng để người cấu hình xác định bộ nào thực sự phục vụ `TAG`.

## Tình huống thực tế

Trang quản trị cho phép xuất báo cáo với các định dạng đăng ký qua cấu hình triển khai.

## Thực hành

Đăng ký một loại báo cáo mới. Thử mã lạ và hai handler trùng mã. [Bài tham khảo 62](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/62-handler-registry)

## Lời giải Java từng bước

1. Dựng registry từ khóa handler và phát hiện trùng khi đăng ký.
2. Tra theo khóa khi xử lý và báo lỗi rõ nếu khóa lạ.
3. Đăng ký hai loại báo cáo rồi thử lỗi trùng và lỗi thiếu.

[Mã Java](vi-du-java/Lesson062.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/02-mau-thiet-ke-mo-rong/vi-du-java/Lesson062.java` từ thư mục gốc.

## Lỗi thường gặp

Dùng put khiến handler cấu hình sau âm thầm ghi đè handler trước. Dùng putIfAbsent lúc lắp ghép và báo lỗi khi mã không có.

---

[Bài trước · 61. Open–Closed Principle](61-openclosed-principle.md) · [Bài tiếp · 63. Decorator](63-decorator.md)
