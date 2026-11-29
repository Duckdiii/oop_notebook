# 82. Entity và value object theo ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Danh tính tùy câu hỏi nghiệp vụ. Một địa chỉ dùng để giao có thể là snapshot, còn điểm nhận hàng có định danh và vòng đời riêng.

## Mục tiêu học

Giải thích vì sao địa chỉ trên đơn được so theo giá trị, còn điểm nhận hàng được nhận diện theo mã xuyên suốt vòng đời.

## Lý thuyết

Trong DDD, entity được nhận diện qua định danh và vòng đời. Value object được nhận diện theo giá trị phù hợp với ngữ cảnh. Định danh của một thực thể có thể giữ nguyên trong khi các thuộc tính thay đổi.

`AddressLabel` ghi nơi giao hàng trên một bản chụp. `PickupSite` có mã riêng vì cần theo dõi cả lúc địa chỉ thay đổi. Hai điểm khác nhau có thể trùng địa chỉ mà vẫn có trạng thái vận hành độc lập.

Chọn loại từ các câu hỏi nghiệp vụ như cần truy vết thay đổi của cái gì, có cần một mã qua nhiều lần sửa không, và khi nào hai giá trị thay thế cho nhau. `record` là kỹ thuật Java và có thể dùng để biểu diễn snapshot của cả hai loại.

### Cơ chế và hợp đồng

Có hai phép thử khi chọn kiểu. Nếu cập nhật toàn bộ thuộc tính nhưng nghiệp vụ vẫn xem là cùng vật, cần identity bền. Nếu hai bản có giá trị giống nhau và thay thế được trong mọi thao tác đang xét, mô hình theo value phù hợp hơn. Kiểu Java record chỉ là phương tiện lưu dữ liệu.

### Đối chiếu thiết kế

Địa chỉ in nhãn là snapshot. Điểm nhận có lịch mở, trạng thái hoạt động và mã qua nhiều lần chuyển địa chỉ. Giá trị snapshot có thể bằng nhau theo thành phần. Entity dùng định danh rõ, còn snapshot của entity có thể so toàn dữ liệu để phục vụ test hoặc đối soát.

### Tự kiểm lý thuyết

**Câu hỏi.** Một địa chỉ giao có cần ID chỉ vì database cấp khóa cho bảng địa chỉ không?

**Đáp án.** Không nhất thiết. Khóa kỹ thuật của storage không quyết định vai trò miền. Xem nghiệp vụ có theo dõi vòng đời chính địa chỉ đó hay chỉ cần nội dung tại một thời điểm.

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
