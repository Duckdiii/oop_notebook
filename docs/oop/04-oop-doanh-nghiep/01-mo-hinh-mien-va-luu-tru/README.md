# Mô hình miền và lưu thay đổi

[Lộ trình](../../README.md) / [OOP trong doanh nghiệp](../README.md) · Bài 81–85

## 81. Ubiquitous Language

Tên hành động, trạng thái và báo cáo phải mang cùng nghĩa giữa người dùng nghiệp vụ, mã nguồn và test. Số thứ tự enum không diễn tả quy tắc doanh thu.

**Thực hành.** Viết quy tắc doanh thu bằng tên trạng thái và kiểm tra đơn đã hủy không được cộng. [Bài tham khảo 81](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/81-ubiquitous-language)

**Lời giải Java từng bước.**

1. Nêu rõ doanh thu trong ví dụ gồm tiền của đơn đã thanh toán hoặc đã giao.
2. Viết `countsAsRevenue` theo tên trạng thái nghiệp vụ.
3. Tính tổng có cả đơn đã hủy và xác nhận đơn đó không được cộng.

[Mã Java](vi-du-java/Lesson081.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson081.java` từ thư mục gốc.

## 82. Entity và value object theo ngữ cảnh

Danh tính tùy câu hỏi nghiệp vụ. Một địa chỉ dùng để giao có thể là snapshot, còn điểm nhận hàng có định danh và vòng đời riêng.

**Thực hành.** Vẽ hai mô hình cho hai ngữ cảnh và quyết định khi nào hai địa chỉ hoặc hai điểm nhận được coi là giống nhau. [Bài tham khảo 82](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/82-entity-value-object)

**Lời giải Java từng bước.**

1. Dùng `AddressLabel` như một giá trị được in trên đơn.
2. Cho `PickupSite` có mã định danh riêng, giữ nguyên dù địa chỉ thay đổi.
3. So hai địa chỉ giống nhau và hai điểm trùng địa chỉ nhưng khác mã.

[Mã Java](vi-du-java/Lesson082.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson082.java` từ thư mục gốc.

## 83. Ranh giới aggregate

Chọn cụm vừa đủ để bảo vệ các quy tắc cần cập nhật nhất quán. Tham chiếu bằng mã có thể tránh kéo theo aggregate khác.

**Thực hành.** Đặt hạn mức tổng cho đơn. So sánh thêm vào hai đơn riêng và thêm đồng thời vào cùng một đơn. [Bài tham khảo 83](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/83-aggregate-boundary)

**Lời giải Java từng bước.**

1. Đặt bất biến hạn mức trên từng aggregate `Order`.
2. Dồn việc kiểm và tăng tổng trong cùng vùng khóa của mỗi đơn.
3. Gửi hai yêu cầu cùng lúc cho một đơn rồi thử cùng số tiền trên hai đơn độc lập.

[Mã Java](vi-du-java/Lesson083.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson083.java` từ thư mục gốc.

## 84. Domain event và outbox

Sự kiện mô tả điều đã xảy ra. Khi cần phát đáng tin cậy, lưu outbox cùng transaction với thay đổi trạng thái, rồi gửi qua worker.

**Thực hành.** Mô phỏng rollback và kiểm tra không có bản ghi để gửi. Mô phỏng gửi lặp để kiểm tra phía nhận. [Bài tham khảo 84](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/84-domain-event)

**Lời giải Java từng bước.**

1. Tạo `OrderConfirmed` với mã sự kiện ổn định.
2. Chuẩn bị đơn và outbox trong một snapshot, rồi công bố cả hai cùng lúc nếu commit thành công.
3. Mô phỏng rollback và giao trùng, kiểm tra phía nhận chỉ ghi nhận một lần.

[Mã Java](vi-du-java/Lesson084.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson084.java` từ thư mục gốc.

## 85. Repository và Unit of Work

Repository định nghĩa cách đọc và ghi theo nhu cầu miền. Unit of Work phối hợp commit hoặc rollback các thay đổi của một thao tác.

**Thực hành.** Lưu đơn và bản ghi outbox trong cùng transaction. Ép lỗi ở bước lưu thứ hai và kiểm tra cả hai được rollback. [Bài tham khảo 85](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/85-repository-unit-of-work)

**Lời giải Java từng bước.**

1. Cho mỗi `UnitOfWork` giữ bản thay đổi chưa công bố.
2. Ghi cả đơn lẫn mục outbox rồi commit một snapshot bất biến.
3. Ép lỗi khi ghi sự kiện; sau rollback chỉ thấy các thay đổi của lần thành công.

[Mã Java](vi-du-java/Lesson085.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/01-mo-hinh-mien-va-luu-tru/vi-du-java/Lesson085.java` từ thư mục gốc.
