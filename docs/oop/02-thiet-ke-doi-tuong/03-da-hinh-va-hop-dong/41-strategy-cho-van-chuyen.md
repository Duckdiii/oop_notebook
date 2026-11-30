# 41. Strategy cho vận chuyển

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Chiến lược biểu diễn thuật toán có thể thay tại lúc cấu hình hoặc chạy.

## Mục tiêu học

Lắp hai ShippingPolicy vào cùng phép báo giá và kiểm được hai mức phí từ cùng khối lượng.

## Lý thuyết

Strategy đóng gói một thuật toán sau hợp đồng thống nhất. Giao thường và giao nhanh cùng nhận khối lượng nhưng tính phí khác nhau. Nơi gọi chọn policy và truyền vào, nên một đối tượng đơn có thể đổi lựa chọn trước khi chốt.

Phương thức báo giá xác thực khối lượng theo đơn vị chung, rồi gọi strategy. Mỗi triển khai biết công thức của mình. Khi mọi policy cùng giữ tiền điều kiện và đơn vị kết quả, chúng có thể thay thế tại chỗ gọi.

Thêm phí giao hỏa tốc chỉ cần thêm strategy và cấu hình cách chọn. Nếu lựa chọn chỉ có một điều kiện nhỏ, một hàm hoặc lambda đã đủ. Tách thêm lớp khi công thức hoặc trạng thái của từng chính sách cần đứng riêng.

### Cơ chế và hợp đồng

Strategy cho phép chọn thuật toán theo yêu cầu. Khi người dùng đổi từ giao thường sang giao nhanh, giữ dữ liệu đơn và truyền policy khác vào phép báo giá. So với một nhánh kế thừa cho mỗi loại đơn, cách này cho các lựa chọn thay đổi độc lập với kiểu đối tượng.

### Đối chiếu thiết kế

Hợp đồng cần đơn vị đầu vào, tiền điều kiện và loại tiền của đầu ra. Với phí chuẩn 10.000 + 2 × số gam, 1.000 g cho 12.000. Nếu nhận 1 kg nhưng caller truyền 1 thay vì 1.000 thì đa hình vẫn biên dịch và kết quả sai. Dùng kiểu trọng lượng rõ đơn vị khi rủi ro cao.

### Tự kiểm lý thuyết

**Câu hỏi.** Strategy khác handler registry ở điểm nào?

**Đáp án.** Strategy là thuật toán thay thế được. Registry có thể là cách tra strategy theo khóa. Bạn có thể truyền strategy trực tiếp mà không có registry.

## Tình huống thực tế

Đơn vị vận chuyển có gói giao thường và giao nhanh. Người dùng đổi gói trước khi xác nhận mà không cần tạo lớp đơn hàng mới.

## Sơ đồ minh họa

Cả hai lựa chọn đều đi qua `quote`. Khi khối lượng hợp lệ, hàm chuyển dữ liệu sang `ShippingPolicy` đã chọn. Công thức thường và nhanh nằm ở hai strategy khác nhau.

```mermaid
flowchart TD
    C["Bên gọi truyền khối lượng và policy"] --> Q["quote"]
    Q --> V{"Khối lượng dương?"}
    V -->|Không| E["Từ chối đầu vào"]
    V -->|Có| P["Gọi policy.fee"]
    P -->|Policy giao thường| S["Tính phí thường"]
    P -->|Policy giao nhanh| F["Tính phí nhanh"]
```

## Thực hành

Chọn giao nhanh và giao thường cho cùng khối lượng. Chỉ thay đối tượng chính sách. [Bài tham khảo 41](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/41-shipping-cost)

## Lời giải Java từng bước

1. Định nghĩa hợp đồng `ShippingPolicy` theo gam.
2. Lắp chính sách thường hoặc nhanh vào `quote`.
3. Dùng cùng khối lượng và xác nhận hai kết quả đúng.

[Mã Java](vi-du-java/Lesson041.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson041.java` từ thư mục gốc.

## Lỗi thường gặp

Đưa công thức vào lớp con của đơn hoặc trộn bảng phí vào lệnh đặt đơn làm việc đổi gói khó kiểm thử. Nhận policy riêng qua hợp đồng theo gam.

---

[Bài trước · 40. Interface cho thanh toán](40-interface-cho-thanh-toan.md) · [Bài tiếp · 42. Adapter cho xuất báo cáo](42-adapter-cho-xuat-bao-cao.md)
