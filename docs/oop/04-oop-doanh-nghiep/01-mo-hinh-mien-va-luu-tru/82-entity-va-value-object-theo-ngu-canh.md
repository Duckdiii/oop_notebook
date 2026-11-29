# 82. Entity và value object theo ngữ cảnh

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Danh tính tùy câu hỏi nghiệp vụ. Một địa chỉ dùng để giao có thể là snapshot, còn điểm nhận hàng có định danh và vòng đời riêng.

## Mục tiêu học

Giải thích vì sao địa chỉ trên đơn được so theo giá trị, còn điểm nhận hàng được nhận diện theo mã xuyên suốt vòng đời.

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
