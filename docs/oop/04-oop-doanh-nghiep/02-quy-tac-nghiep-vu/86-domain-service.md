# 86. Domain service

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Quy tắc liên quan nhiều đối tượng, không thuộc tự nhiên về một entity, có thể là dịch vụ miền. Application service điều phối lưu trữ và giao tiếp.

## Mục tiêu học

Tách phép định giá thuần thành domain service và kiểm tầng ứng dụng chuyển kết quả sang cổng lưu.

## Lý thuyết

Domain service là nơi đặt một hành vi nghiệp vụ có ý nghĩa nhưng không thuộc tự nhiên về riêng một entity hay value object. Application service bắt đầu use case, lấy dữ liệu và điều phối cộng tác viên. Hai loại service có lý do thay đổi khác nhau.

`Pricing.quote` nhận dòng hàng và policy, tự tính bằng dữ liệu đã có. `Checkout.place` điều phối phép tính và gọi cổng lưu. Test giá chỉ cần dữ liệu đầu vào và chính sách, còn test checkout cần quan sát tương tác lưu.

Tránh chuyển mọi quy tắc ra service chỉ vì entity có nhiều phương thức. Nếu quy tắc bảo vệ trạng thái của một đơn, đặt vào đơn có thể phù hợp hơn. Service miền hữu ích khi phép định giá phối hợp nhiều giá trị độc lập hoặc chính sách riêng.

### Cơ chế và hợp đồng

Đặt hành vi ở entity nếu nó sở hữu trạng thái và bất biến cần sửa, ví dụ `Account.withdraw` bảo vệ số dư. Domain service phù hợp khi một quy tắc thuần phối hợp nhiều giá trị mà không thuộc một thực thể riêng, như định giá cả giỏ theo chính sách áp dụng.

### Đối chiếu thiết kế

Application service lấy dữ liệu và gọi quy tắc theo trình tự của use case. Để domain service nhận dữ liệu đã có và trả kết quả giúp kiểm định giá không cần database. Nếu service liên tục chỉnh field riêng của entity qua setter, xem lại nơi bảo vệ bất biến. Nếu domain service cần tra dữ liệu, chọn cổng rõ theo nhu cầu miền hoặc truyền snapshot đã đọc.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên đưa tất cả phương thức của Order vào OrderService vì dễ lắp qua framework không?

**Đáp án.** Không. Giữ chuyển trạng thái và bất biến với Order nếu Order sở hữu chúng. Service phối hợp việc đọc, gọi hành động và lưu.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Bộ phận kinh doanh cần tính báo giá theo nhiều dòng và một chính sách giảm. Hai lối vào web và đặt tại quầy phải dùng cùng quy tắc.

## Sơ đồ minh họa

`Pricing` chỉ tính giá từ các dòng và policy, nên có thể kiểm bằng một lời gọi thuần. `Checkout` quyết định thời điểm chuyển kết quả sang cổng lưu.

```mermaid
flowchart LR
    C["Checkout.place"] --> P["Pricing.quote"]
    L["Dòng hàng"] --> P
    R["Policy tính giá"] --> P
    P -->|Kết quả định giá| C
    C --> S["Cổng lưu LongConsumer"]
```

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
