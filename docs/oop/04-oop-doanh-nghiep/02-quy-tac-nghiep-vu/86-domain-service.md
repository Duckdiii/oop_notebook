# 86. Domain service

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cửa hàng muốn thử giá một giỏ hàng trước khi cần lưu đơn.

## Ví dụ từng bước

1. **Bắt đầu.** Gửi danh sách dòng và chính sách giảm cho Pricing.
2. **Xử lý.** Pricing tính 90 mà không mở kho. Checkout nhận kết quả đó rồi gọi cổng lưu.
3. **Kết quả.** Có thể kiểm riêng giá, hoặc kiểm cả luồng lưu đúng 90.

**Hiểu theo cách này.** Domain service xử lý quy tắc nghiệp vụ không thuộc riêng một đối tượng. Application service điều phối các bước của yêu cầu.

## Sơ đồ minh họa

`Pricing` chỉ tính giá từ các dòng và policy, nên có thể kiểm bằng một lời gọi thuần. `Checkout` quyết định thời điểm chuyển kết quả sang cổng lưu.

```mermaid
flowchart TD
    A["Pricing nhận dòng hàng và policy"]
    A --> B["Pricing.quote tính 90"]
    B --> C["Chỉ báo giá: trả 90<br/>Checkout: chuyển 90 qua cổng lưu"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tách phép định giá thuần thành domain service và kiểm tầng ứng dụng chuyển kết quả sang cổng lưu.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Domain service chứa một quy tắc nghiệp vụ khó gắn tự nhiên vào một thực thể. Bộ định giá lấy các điều kiện để cho báo giá 90. Application service, hay dịch vụ điều phối ca sử dụng, gọi bộ định giá rồi tổ chức bước lưu kết quả khi khách đặt.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Quan sát hai đường trên sơ đồ. Đường xin báo giá dừng sau khi tính được 90. Đường checkout dùng bộ định giá rồi chuyển kết quả đến nơi lưu. Như vậy cùng phép tính có thể được dùng với hai mục đích.

### Khi áp dụng

Một thực thể vẫn nên giữ quy tắc gắn với trạng thái của chính nó, chẳng hạn đơn chỉ được xác nhận khi hợp lệ. Tách dịch vụ nghiệp vụ khi quy tắc cần phối hợp nhiều thông tin và tên của nó thuộc ngôn ngữ nghiệp vụ.

Dịch vụ điều phối thiết lập thứ tự đọc, gọi quy tắc và ghi. Đặt công thức ở một nơi để thay cách lưu hoặc cách gọi báo giá mà không nhân bản cách tính.

### Tự kiểm lý thuyết

**Câu hỏi.** Vì sao chạy báo giá có thể cho 90 mà kho chưa có bản ghi mới?

**Đáp án.** Báo giá gọi quy tắc tính. Luồng checkout mới chịu trách nhiệm tổ chức việc lưu.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Bộ phận kinh doanh cần tính báo giá theo nhiều dòng và một chính sách giảm. Hai lối vào web và đặt tại quầy phải dùng cùng quy tắc.

## Thực hành

Viết hàm định giá đầu vào là dòng hàng và chính sách. Test hàm không cần database. [Bài tham khảo 86](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/86-domain-service)

## Lời giải Java từng bước

1. Đặt quy tắc tính giá thuần trong `Pricing` với dòng hàng và policy làm đầu vào.
2. Để tầng ứng dụng gọi quy tắc rồi chuyển kết quả vào cổng lưu.
3. Kiểm tra hàm miền riêng và xác nhận tầng ứng dụng lưu đúng kết quả.

[Mã Java](vi-du-java/Lesson086.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/02-quy-tac-nghiep-vu/vi-du-java/Lesson086.java` từ thư mục gốc.

## Lỗi thường gặp

Nhét truy vấn database hoặc gửi thông báo vào Pricing khiến test quy tắc giá cần hạ tầng. Giữ dữ liệu cần thiết ở đầu vào và để application service điều phối I/O.

---

[Bài trước · 85. Repository và Unit of Work](../01-mo-hinh-mien-va-luu-tru/85-repository-va-unit-of-work.md) · [Bài tiếp · 87. Specification](87-specification.md)
