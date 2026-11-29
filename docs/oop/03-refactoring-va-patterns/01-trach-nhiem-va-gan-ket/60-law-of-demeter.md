# 60. Law of Demeter

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Tránh phụ thuộc vào cấu trúc sâu của object khác. Đặt câu hỏi theo nghiệp vụ ở nơi biết dữ liệu phù hợp.

## Mục tiêu học

Đặt câu hỏi về vùng giao qua một hợp đồng cấp nghiệp vụ và chứng minh hai cách lưu vùng cho cùng mức phí.

## Lý thuyết

Law of Demeter hướng sự phụ thuộc về các cộng tác viên trực tiếp. Chuỗi truy cập qua nhiều đối tượng có thể buộc caller biết chi tiết mạng quan hệ của chúng. Mục tiêu là giảm kiến thức phải cập nhật khi cấu trúc bên trong đổi.

Bộ tính phí hỏi `deliveryZone()` qua `DeliveryOrder`. Một đơn lấy vùng từ địa chỉ, đơn khác giữ vùng trực tiếp. Hai kiểu có thể đổi cách lưu mà vẫn trả cùng thông tin cần tính phí.

Số dấu chấm chỉ là dấu hiệu. Chuỗi builder hoặc phép xử lý dữ liệu có thể hợp lý trong khi một chuỗi ngắn vẫn lộ cấu trúc miền. Nên đặt câu hỏi theo khái niệm nghiệp vụ mà đối tượng có thể trả lời tự nhiên.

### Cơ chế và hợp đồng

Một caller đi qua `order.customer().address().district()` phụ thuộc đường dẫn qua ba đối tượng. Nếu chuyển vùng giao sang kho hoặc thông tin nhận tại quầy, nó phải thay code dù nghiệp vụ chỉ hỏi vùng. Đưa khả năng `deliveryZone()` vào cổng diễn tả nhu cầu thật.

### Đối chiếu thiết kế

Định luật xét cộng tác viên và kiến thức về cấu trúc. Đếm dấu chấm thô sẽ nhầm với phép nối thao tác trên API dữ liệu, ví dụ pipeline xử lý chuỗi. Tuy nhiên cũng tránh thêm getter chuyển tiếp cho mọi trường. Ưu tiên phương thức mang mục đích như `quoteDelivery` hoặc `deliveryZone`.

### Tự kiểm lý thuyết

**Câu hỏi.** Một chuỗi `text.strip().toLowerCase(...)` có đồng nghĩa vi phạm Demeter không?

**Đáp án.** Không. Nó thao tác lên các giá trị của hợp đồng chuỗi và không đi qua mạng nội bộ các đối tượng miền.

## Tình huống thực tế

Đơn giao tận nhà lưu địa chỉ đầy đủ, còn đơn nhận tại điểm hẹn lưu vùng trực tiếp. Công cụ báo phí xử lý cả hai mà không cần biết cấu trúc lưu.

## Thực hành

Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

## Lời giải Java từng bước

1. Đưa câu hỏi về vùng giao vào đối tượng đơn hàng.
2. Để bộ tính phí chỉ gọi `deliveryZone()` thay vì duyệt hồ sơ và địa chỉ.
3. Kiểm tra adapter giữ vùng dưới hai biểu diễn cho cùng phí.

[Mã Java](vi-du-java/Lesson060.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson060.java` từ thư mục gốc.

## Lỗi thường gặp

Truy cập chuỗi thuộc tính sâu khiến caller phải đổi khi cấu trúc địa chỉ đổi. Yêu cầu đối tượng cung cấp thông tin vùng ở mức nghiệp vụ.

---

[Bài trước · 59. Command–Query Separation](59-commandquery-separation.md) · [Bài tiếp · 61. Open–Closed Principle](../02-mau-thiet-ke-mo-rong/61-openclosed-principle.md)
