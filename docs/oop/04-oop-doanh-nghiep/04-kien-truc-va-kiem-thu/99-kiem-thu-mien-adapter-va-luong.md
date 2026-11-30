# 99. Kiểm thử miền, adapter và luồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn muốn biết lỗi nằm trong luật đơn hàng, cách lưu hay khâu nhận yêu cầu. Mỗi chỗ cần một phép thử riêng.

## Ví dụ từng bước

1. **Bắt đầu.** Thử tạo đơn rỗng, ghi với phiên bản cũ và gửi một yêu cầu hợp lệ.
2. **Xử lý.** Kiểm đơn rỗng ở lớp miền. Kiểm ghi cũ ở kho. Kiểm yêu cầu qua Endpoint.
3. **Kết quả.** Lỗi ở bước nào cho biết nên nhìn vào luật, cách lưu hay biên xử lý yêu cầu.

**Hiểu theo cách này.** Kiểm miền, kiểm hợp đồng lưu và kiểm luồng qua biên bổ sung cho nhau. Kho bộ nhớ chưa chứng minh giao dịch SQL thật.

## Sơ đồ minh họa

Ba đường kiểm tra quan sát ba ranh giới. Trong ví dụ, cổng lưu chạy bằng `MemoryOrders` và biên nhận yêu cầu là `Endpoint`. Kiểm thử SQL hoặc giao dịch thật cần adapter thật.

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
    A["Kiểm miền: Order từ chối danh sách rỗng"]
    A ~~~ B["Kiểm hợp đồng lưu: Orders chặn phiên bản cũ"]
    B ~~~ C["Kiểm qua biên: Endpoint.post với B và BOOK"]
    C --> D["Đọc lại đơn B qua Orders"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    D ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Phân biệt kiểm thử miền, hợp đồng lưu và luồng qua cổng vào bằng ba kịch bản có kết quả kiểm được.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Kiểm thử theo ranh giới nghĩa là mỗi bài thử quan sát một hợp đồng cụ thể. Ở mô hình, đơn rỗng phải bị từ chối. Ở repository, cập nhật bằng phiên bản cũ phải bị chặn. Ở endpoint, dữ liệu dòng `B` và `BOOK` phải đi qua đường nhận yêu cầu đúng cách.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Đọc sơ đồ từ lớp lõi ra đến lớp giao tiếp. Kiểm thử domain gọi thẳng `Order`. Kiểm thử hợp đồng gọi `MemoryOrders`. Kiểm thử endpoint đi qua bước chuyển đổi đầu vào. Từng lớp phát hiện một nhóm lỗi và cho biết chỗ cần xem khi lỗi xảy ra.

### Khi áp dụng

Dùng fake khi cần chạy nhanh qua hợp đồng và kiểm soát trạng thái. Một bản lưu thật cần cùng kiểm thử hợp đồng và bổ sung các trường hợp mà bộ nhớ không mô phỏng được, chẳng hạn tranh chấp phiên bản trong cơ sở dữ liệu.

Chọn ít trường hợp xuyên nhiều lớp để xác nhận chúng lắp đúng với nhau. Dùng kiểm thử nhỏ cho nhiều biên của quy tắc vì thất bại ở đó dễ tìm nguyên nhân hơn.

### Tự kiểm lý thuyết

**Câu hỏi.** Kiểm thử `MemoryOrders` từ chối phiên bản cũ đã chứng minh adapter SQL làm được chưa?

**Đáp án.** Bài thử xác nhận hành vi của bản bộ nhớ. Cần chạy hợp đồng và kiểm thử đồng thời trên adapter SQL để xác nhận bản đó.

## Tình huống thực tế

Nhóm phát triển cần tìm nhanh lỗi đơn trống, lỗi ghi đè phiên bản và lỗi ánh xạ request để sửa đúng tầng.

## Thực hành

Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

## Lời giải Java từng bước

1. Kiểm trực tiếp bất biến đơn rỗng ở tầng miền.
2. Chạy hợp đồng adapter cho lưu và xung đột phiên bản trên kho bộ nhớ.
3. Kiểm luồng qua biên request để xác nhận việc chuyển dữ liệu và lưu đơn.

[Mã Java](vi-du-java/Lesson099.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson099.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ có test qua HTTP làm lỗi khó định vị, còn chỉ dùng fake không chứng minh giao dịch SQL. Dùng test nhỏ cho miền và thêm test tích hợp thật khi có adapter thật.

---

[Bài trước · 98. Hexagonal Architecture](98-hexagonal-architecture.md) · [Bài tiếp · 100. Thiết kế hệ đặt hàng](100-thiet-ke-he-dat-hang.md)
