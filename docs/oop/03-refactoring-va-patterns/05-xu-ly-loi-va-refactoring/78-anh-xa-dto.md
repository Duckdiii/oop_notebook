# 78. Ánh xạ DTO

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Adapter dịch dữ liệu của đối tác sang kiểu của miền. Miền có thể dùng mã lỗi và kiểu ngày độc lập.

## Mục tiêu học

Ánh xạ hai phiên bản DTO sang cùng LocalDate và dùng parser nghiêm ngặt để từ chối ngày không tồn tại.

## Lý thuyết

DTO mang hình dạng dữ liệu ở biên, chẳng hạn phiên bản và chuỗi ngày từ đối tác. Miền giữ kiểu phù hợp với quy tắc, ở đây là `LocalDate`. Mapper chuyển và xác thực trước khi tạo giá trị miền.

Bản ngày/tháng/năm dùng mẫu `dd/MM/uuuu` với xử lý nghiêm ngặt. Bản ISO dùng parser riêng. Hai đầu vào hợp lệ có thể ánh xạ thành cùng ngày. Một ngày như 30/02 bị từ chối ở biên.

Chọn parser theo phiên bản công bố, tránh đoán dựa trên mơ hồ của chuỗi như 05/06. Nếu dữ liệu biểu diễn thời điểm thực với múi giờ, dùng kiểu có thông tin thích hợp thay vì làm mất mốc thời gian khi đổi sang LocalDate.

### Cơ chế và hợp đồng

DTO phục vụ một giao thức cụ thể. Mapper đổi cấu trúc và ngữ nghĩa sang kiểu miền, xử lý kiểu, null, mặc định, đơn vị và phiên bản tại biên. Dùng DTO đối tác trực tiếp trong miền biến thay đổi họ thành thay đổi nội bộ.

### Đối chiếu thiết kế

Ví dụ hai phiên bản ngày về cùng `LocalDate`. Dùng parse nghiêm để từ chối ngày không có thật. Nếu nguồn gửi thời điểm có offset, quyết định muốn giữ instant hay ngày nghiệp vụ trước khi đổi kiểu. Bổ sung fixture cho input mơ hồ và phiên bản không hỗ trợ.

### Tự kiểm lý thuyết

**Câu hỏi.** Hai chuỗi `15/02/2026` và `2026-02-15` khác nhau. Có cần hai kiểu Reservation trong miền không?

**Đáp án.** Không. Adapter biết phiên bản và có thể chuyển cả hai thành cùng ngày miền hợp lệ.

## Tình huống thực tế

Đối tác gửi ngày hẹn dạng ngày/tháng/năm trên phiên bản cũ và ISO trên phiên bản mới. Miền vẫn thao tác trên cùng kiểu ngày.

## Sơ đồ minh họa

Hai phiên bản DTO đi qua parser khác nhau rồi cùng tạo `Reservation` chứa `LocalDate`. Lỗi phiên bản hoặc lỗi parse dừng ở biên.

```mermaid
flowchart LR
    A["PartnerDto"] --> V{"Phiên bản?"}
    V -->|v1| P1["Parser dd/MM/uuuu nghiêm ngặt"]
    V -->|v2| P2["Parser ISO"]
    V -->|Khác| E["Báo lỗi tại adapter"]
    P1 --> D["LocalDate"]
    P2 --> D
    P1 -->|Ngày không hợp lệ| E
    P2 -->|Ngày không hợp lệ| E
    D --> R["Reservation"]
```

## Thực hành

Ánh xạ hai phiên bản định dạng ngày. Cùng dữ liệu hợp lệ tạo cùng giá trị miền. [Bài tham khảo 78](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/78-dto-mapping)

## Lời giải Java từng bước

1. Đặt tên kiểu DTO theo đối tác và giữ `LocalDate` trong miền.
2. Chọn parser theo phiên bản trước khi tạo giá trị miền.
3. Dùng hai biểu diễn cho cùng ngày và thử một ngày không tồn tại.

[Mã Java](vi-du-java/Lesson078.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/05-xu-ly-loi-va-refactoring/vi-du-java/Lesson078.java` từ thư mục gốc.

## Lỗi thường gặp

Để miền dùng chuỗi theo từng đối tác làm quy tắc ngày phân tán. Chọn parser theo phiên bản ở adapter và giữ LocalDate trong miền.

---

[Bài trước · 77. Result và exception](77-result-va-exception.md) · [Bài tiếp · 79. Tiến hóa hợp đồng](79-tien-hoa-hop-dong.md)
