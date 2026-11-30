# 82. Entity và value object theo ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một điểm nhận chuyển địa chỉ nhưng hệ thống vẫn phải biết đó là điểm cũ.

## Ví dụ từng bước

1. **Bắt đầu.** Tạo hai điểm A và B có cùng địa chỉ.
2. **Xử lý.** So điểm nhận theo mã. Khi A chuyển từ Pine sang Oak, giữ mã A.
3. **Kết quả.** A và B vẫn là hai điểm khác nhau. A sau khi chuyển vẫn là điểm A.

**Hiểu theo cách này.** Định danh giúp theo dõi một thực thể qua thay đổi. Giá trị địa chỉ thì có thể so theo nội dung.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["A và B cùng địa chỉ"] --> B["So mã điểm nhận"]
    B --> C["Hai điểm, dù địa chỉ giống"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Giải thích vì sao địa chỉ trên đơn được so theo giá trị, còn điểm nhận hàng được nhận diện theo mã xuyên suốt vòng đời.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Entity, hay thực thể, có danh tính theo suốt vòng đời. `PickupSite` mang mã `A`, nên khi đổi địa chỉ, hệ thống vẫn theo dõi cùng điểm nhận. Value object, hay đối tượng giá trị, được nhận diện bằng nội dung, ví dụ hai địa chỉ có cùng các thành phần được quy định là bằng nhau.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, `A` và `B` có thể cùng đặt tại một địa chỉ mà vẫn là hai điểm nhận. Khi mũi tên cập nhật chuyển `A` sang địa chỉ mới, địa chỉ đổi và mã nhận diện `A` được giữ.

### Khi áp dụng

Chọn thành phần đem so sánh dựa trên câu hỏi nghiệp vụ. Với địa chỉ, định nghĩa cách chuẩn hóa trước khi so. Với điểm nhận, mã cần ổn định để lịch sử và các đơn liên quan vẫn tìm đúng điểm.

Ưu tiên giá trị bất biến để có thể thay cả địa chỉ và giữ được bản cũ nếu cần. Thực thể có thể thay dữ liệu qua các thao tác hợp lệ nhưng giữ danh tính đã chọn.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai điểm nhận cùng địa chỉ có trở thành cùng một entity không?

**Đáp án.** Không. Các địa chỉ có thể bằng nhau theo giá trị, còn hai điểm mang định danh A và B.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Một điểm nhận chuyển sang địa chỉ mới và vẫn giữ mã để theo dõi lịch sử. Hai điểm khác nhau có thể dùng chung một địa chỉ tòa nhà.

## Thực hành

Vẽ hai mô hình cho hai ngữ cảnh và quyết định khi nào hai địa chỉ hoặc hai điểm nhận được coi là giống nhau. [Bài tham khảo 82](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/82-entity-value-object)

## Lời giải Java từng bước

1. Dùng `AddressLabel` như một giá trị được in trên đơn.
2. Cho `PickupSite` có mã định danh riêng, giữ nguyên dù địa chỉ thay đổi.
3. So hai địa chỉ giống nhau và hai điểm trùng địa chỉ nhưng khác mã.

[Mã Java](vi-du-java/Lesson082.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson082.java` từ thư mục gốc.

## Lỗi thường gặp

Chọn identity theo cấu trúc trường giống nhau giữa hai ngữ cảnh gây gộp nhầm. Xác định nơi cần theo dõi vòng đời và nơi chỉ cần snapshot.

---

[Bài trước · 81. Ubiquitous Language](81-ubiquitous-language.md) · [Bài tiếp · 83. Ranh giới aggregate](83-ranh-gioi-aggregate.md)
