# 94. Anti-corruption Layer

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Một adapter dịch mã và nghĩa của hệ thống ngoài thành ngôn ngữ nội bộ. Giá trị chưa biết cần chính sách xử lý rõ.

## Mục tiêu học

Ánh xạ hai trạng thái hãng giao sang kiểu nội bộ và trả lỗi có nhà cung cấp, mã gốc khi gặp giá trị lạ.

## Lý thuyết

Anti-corruption Layer bảo vệ mô hình nội bộ khỏi việc phải sử dụng trực tiếp các kiểu và khái niệm của hệ thống khác. Nó có thể gồm mapper, adapter hoặc dịch vụ nhỏ, tùy độ phức tạp của việc dịch.

Ví dụ dịch mã của hãng giao sang `ShippingStatus`. Mã chưa biết trả `UnknownCode` có tên nhà cung cấp và mã gốc. Nhờ vậy, miền giữ tập trạng thái có nghĩa, còn nhóm tích hợp có đủ dữ liệu để chẩn đoán.

Dịch đúng có thể cần tập hợp nhiều trường hoặc xử lý cả lỗi, giờ và đơn vị. Đặt test hợp đồng tại biên với các ví dụ đã biết và phiên bản mới. Quy định rõ mã lạ bị từ chối, chờ xử lý hay ánh xạ thành trạng thái riêng.

### Cơ chế và hợp đồng

Lớp chống nhiễm chuyển đổi cả ngữ nghĩa lẫn hình dạng. Mã `DROP_OK` có thể là giao thành công. Mã `ON_ROUTE` là đang giao. Cần quy định mã lạ, đơn vị, múi giờ, ID ngoài và lý do lỗi tại một ranh giới để lõi không suy đoán mã đối tác.

### Đối chiếu thiết kế

Khi đối tác thêm mã, kiểm xem có thể ánh xạ đúng vào enum miền hay cần luồng xử lý thủ công. Tránh ép mã không biết thành trạng thái thành công. Contract test dùng fixture cả phiên bản cũ, mã chưa biết và dữ liệu thiếu. Log có thể giữ mã gốc để chẩn đoán mà không biến thành luật miền.

### Tự kiểm lý thuyết

**Câu hỏi.** Có nên dùng phép so thứ tự các mã ngoài để tự đoán trạng thái mới không?

**Đáp án.** Không nếu hợp đồng của đối tác không công bố thứ tự. Dùng bảng ánh xạ đã xác nhận và đường xử lý mã lạ rõ ràng.

Đọc thêm. [DDD Reference của Eric Evans](https://www.domainlanguage.com/ddd/reference/)

## Tình huống thực tế

Một hãng vận chuyển dùng DROP_OK cho giao thành công, trong khi hệ thống đơn hàng dùng DELIVERED. Hãng có thể bổ sung mã mới.

## Sơ đồ minh họa

`fromCourier` chuyển mã đối tác tại ranh giới tích hợp. Chỉ hai mã đã biết chuyển thành trạng thái nội bộ. Mã mới được giữ trong `UnknownCode` để bên tích hợp quyết định cách xử lý.

```mermaid
flowchart LR
    S["Mã trạng thái của hãng giao"] --> M["fromCourier"]
    M -->|ON_ROUTE| T["Mapped: IN_TRANSIT"]
    M -->|DROP_OK| D["Mapped: DELIVERED"]
    M -->|Mã khác| U["UnknownCode: nhà cung cấp và mã gốc"]
```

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
