# 94. Anti-corruption Layer

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Hãng giao hàng trả DROP_OK. Ứng dụng của bạn gọi trạng thái đó là DELIVERED.

## Ví dụ từng bước

1. **Bắt đầu.** Nhận một mã từ hãng ở biên tích hợp.
2. **Xử lý.** fromCourier tra quy tắc chuyển đổi. Nó nhận DROP_OK, còn mã WHAT chưa có ánh xạ.
3. **Kết quả.** DROP_OK thành DELIVERED. WHAT trở thành UnknownCode để xử lý rõ.

**Hiểu theo cách này.** Lớp chống nhiễm dịch tiếng nói của bên ngoài sang tiếng nói trong ứng dụng.

## Sơ đồ minh họa

`fromCourier` chuyển mã đối tác tại ranh giới tích hợp. Chỉ hai mã đã biết chuyển thành trạng thái nội bộ. Mã mới được giữ trong `UnknownCode` để bên tích hợp quyết định cách xử lý.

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
    A["Mã hãng giao vào fromCourier"]
    A --> B["ON_ROUTE thành IN_TRANSIT<br/>DROP_OK thành DELIVERED"]
    B --> C["Mã khác: UnknownCode giữ mã gốc và tên hãng"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Ánh xạ hai trạng thái hãng giao sang kiểu nội bộ và trả lỗi có nhà cung cấp, mã gốc khi gặp giá trị lạ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Anti-corruption layer, viết tắt ACL, là lớp chuyển ý nghĩa giữa hệ thống bên ngoài và mô hình của mình. Nhà vận chuyển gửi mã `ON_ROUTE` hoặc `DROP_OK`. Quy tắc của ứng dụng dùng trạng thái nội bộ sau khi lớp chuyển đổi hiểu mã đó.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, mã từ nhà cung cấp đi qua adapter dịch nghĩa rồi mới tới mô hình vận chuyển. Mã biết trước được chuyển sang enum tương ứng. Mã chưa biết đi vào đường lỗi có giữ mã gốc để điều tra.

### Khi áp dụng

DTO chỉ mang dữ liệu qua ranh giới. ACL còn quyết định mã đó tương ứng với khái niệm nào và cách xử lý khi không chuyển được. Nếu nhiều nhà cung cấp dùng tên khác nhau, có thể giữ bảng chuyển đổi ở adapter của từng bên.

Cần thử cả mã đúng lẫn mã mới chưa biết. Gán bừa mã lạ thành đã giao có thể khiến hệ thống gửi xác nhận sai. Giữ mã gốc hỗ trợ bổ sung quy tắc khi đã xác minh ý nghĩa.

### Tự kiểm lý thuyết

**Câu hỏi.** Nhà vận chuyển thêm mã mới mà ứng dụng chưa hiểu, đường nào chạy?

**Đáp án.** Adapter báo trường hợp chưa ánh xạ và giữ mã gốc. Nghiệp vụ chưa nhận trạng thái đã suy đoán.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Một hãng vận chuyển dùng DROP_OK cho giao thành công, trong khi hệ thống đơn hàng dùng DELIVERED. Hãng có thể bổ sung mã mới.

## Thực hành

Dịch hai mã vận chuyển đã biết, gửi mã lạ và kiểm tra lỗi có cấu trúc. [Bài tham khảo 94](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/94-anti-corruption-layer)

## Lời giải Java từng bước

1. Đặt mã vận chuyển bên ngoài ở adapter ánh xạ.
2. Chuyển mã đã biết về enum nội bộ và biểu diễn lỗi chưa biết với dữ liệu kèm theo.
3. Thử hai ánh xạ thành công và một mã lạ.

[Mã Java](vi-du-java/Lesson094.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/03-nhat-quan-va-tich-hop/vi-du-java/Lesson094.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa nguyên mã đối tác vào máy trạng thái nội bộ khiến đổi phía ngoài phá lõi. Dịch ở adapter và đưa giá trị chưa hỗ trợ vào đường lỗi theo dõi được.

---

[Bài trước · 93. Bounded Context](93-bounded-context.md) · [Bài tiếp · 95. CQRS ở mức đơn giản](95-cqrs-o-muc-don-gian.md)
