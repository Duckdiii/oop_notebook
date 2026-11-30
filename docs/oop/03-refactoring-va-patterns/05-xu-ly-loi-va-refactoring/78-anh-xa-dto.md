# 78. Ánh xạ DTO

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Đối tác cũ gửi 15/02/2026. Đối tác mới gửi 2026-02-15.

## Ví dụ từng bước

1. **Bắt đầu.** Đọc phiên bản từ PartnerDto.
2. **Xử lý.** Dùng bộ phân tích ngày tương ứng và chuyển sang LocalDate.
3. **Kết quả.** Cả hai đầu vào đúng thành cùng ngày. 30/02 bị từ chối ngay khi chuyển.

**Hiểu theo cách này.** DTO là hình dạng dữ liệu khi trao đổi. Mapper chuyển dữ liệu từ hình dạng của đối tác sang kiểu nghiệp vụ.

## Sơ đồ minh họa

Hai phiên bản DTO đi qua parser khác nhau rồi cùng tạo `Reservation` chứa `LocalDate`. Lỗi phiên bản hoặc lỗi parse dừng ở biên.

```mermaid
flowchart TD
    A["Adapter đọc phiên bản PartnerDto"]
    A --> B["v1: đọc dd/MM/uuuu<br/>v2: đọc ISO<br/>Phiên bản lạ: báo lỗi"]
    B --> C["Ngày hợp lệ → LocalDate → Reservation"]
    B --> E["Ngày sai, ví dụ 30/02: báo lỗi"]
    C ~~~ E

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    E ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Ánh xạ hai phiên bản DTO sang cùng LocalDate và dùng parser nghiêm ngặt để từ chối ngày không tồn tại.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Mapper chuyển dữ liệu giữa định dạng bên ngoài và kiểu dùng bên trong. Cùng một ngày có thể đến dưới dạng `dd/MM/uuuu` ở hợp đồng cũ hoặc ISO ở hợp đồng mới. Nghiệp vụ xử lý cả hai qua cùng kiểu `LocalDate`.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, chọn định dạng đọc dựa trên phiên bản rồi chuyển thành ngày Java. Dữ liệu `30/02` đi vào đường lỗi vì lịch không có ngày đó. Phần nghiệp vụ phía sau chỉ nhận ngày hợp lệ.

### Khi áp dụng

Dùng chế độ đọc nghiêm ngặt để tránh parser tự sửa ngày sai. `uuuu` biểu diễn năm theo lịch, phù hợp với việc phân giải ngày ở chế độ nghiêm ngặt trong ví dụ.

Giữ lựa chọn phiên bản ở lớp chuyển đổi. Khi thêm định dạng mới, thử ngày hợp lệ, ngày không tồn tại và trường hợp định dạng cũ cần được hỗ trợ.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu ngày cũ và ngày ISO biểu diễn cùng ngày, nghiệp vụ thấy gì?

**Đáp án.** Cả hai được chuẩn hóa thành cùng giá trị `LocalDate` sau khi mapper kiểm tra đầu vào.

## Tình huống thực tế

Đối tác gửi ngày hẹn dạng ngày/tháng/năm trên phiên bản cũ và ISO trên phiên bản mới. Miền vẫn thao tác trên cùng kiểu ngày.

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
