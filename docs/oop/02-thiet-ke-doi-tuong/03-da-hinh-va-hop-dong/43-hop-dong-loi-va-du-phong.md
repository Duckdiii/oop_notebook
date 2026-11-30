# 43. Hợp đồng lỗi và dự phòng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Kết quả cần giúp caller phân biệt lỗi tạm thời với dữ liệu sai. Gửi dự phòng chỉ khi chính sách cho phép.

## Mục tiêu học

Phân biệt timeout với địa chỉ sai và xác minh chỉ timeout mới gọi kênh dự phòng.

## Lý thuyết

Hợp đồng trả lỗi nên diễn tả kết quả mà caller dùng để quyết định. Trong bài, gửi thành công, timeout và địa chỉ sai là ba trạng thái. Logic dự phòng chỉ gọi kênh phụ khi kết quả nằm trong loại được cấu hình thử lại.

Địa chỉ sai thường cần sửa dữ liệu thay vì gửi lặp. Timeout chỉ cho biết caller chưa nhận được phản hồi đúng hạn. Nhà cung cấp chính vẫn có thể đã gửi, nên hệ thật cần chính sách chống trùng theo mã thông báo.

Dùng kênh giả đếm lời gọi để chứng minh lúc nào đường dự phòng chạy. Khi số nhà cung cấp tăng, giữ phân loại lỗi trong adapter và quyết định thử lại ở nơi điều phối theo hợp đồng chung.

### Cơ chế và hợp đồng

Thất bại nghiệp vụ vĩnh viễn và thất bại kỹ thuật tạm thời dẫn đến hành động khác. Sai địa chỉ yêu cầu sửa dữ liệu. Network timeout có thể là chưa có xác nhận. Lỗi tạm thời có thể được thử lại với giới hạn hoặc chuyển sang kênh dự phòng theo hợp đồng.

### Đối chiếu thiết kế

Nếu thông báo đã gửi nhưng phản hồi bị mất, fallback có thể gửi lần nữa. Xác định mã thông báo, cách nhận diện lần gửi lặp và cơ chế đối soát với nhà cung cấp. Chỉ thử lại khi tác dụng phụ chịu được việc lặp hoặc có cơ chế giảm trùng.

### Tự kiểm lý thuyết

**Câu hỏi.** Khi nào fallback nên chạy trong ví dụ, và điều gì cần bổ sung cho production?

**Đáp án.** Chỉ khi trạng thái trả về là TIMEOUT. Hệ thật còn cần chính sách xác định gửi trùng và cách xử lý nếu lần gửi chính thực ra đã hoàn tất.

## Tình huống thực tế

Dịch vụ nhắc lịch chuyển sang kênh phụ khi nhà cung cấp chính không phản hồi. Địa chỉ sai cần sửa dữ liệu khách hàng.

## Sơ đồ minh họa

Kênh phụ chỉ được gọi ở nhánh `TIMEOUT` của ví dụ. Nếu kênh chính trả `BAD_ADDRESS`, caller nhận kết quả đó để sửa dữ liệu. Hệ thống thật còn cần xét trường hợp kênh chính đã gửi nhưng phản hồi đến muộn.

```mermaid
sequenceDiagram
    participant C as Bên gọi
    participant S as Hàm send
    participant P as Kênh chính
    participant F as Kênh dự phòng
    C->>S: send(address, primary, fallback)
    S->>P: send(address)
    P-->>S: Delivery
    alt TIMEOUT
        S->>F: send(address)
        F-->>S: Kết quả của kênh phụ
    else SENT hoặc BAD_ADDRESS
        Note over S: Giữ kết quả của kênh chính
    end
    S-->>C: Kết quả gửi
```

## Thực hành

Mô phỏng timeout và địa chỉ không hợp lệ. Chỉ timeout kích hoạt kênh dự phòng. [Bài tham khảo 43](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/43-notification-channel)

## Lời giải Java từng bước

1. Biểu diễn gửi thành công, timeout và địa chỉ sai bằng enum.
2. Chỉ gọi kênh dự phòng khi kênh chính trả timeout.
3. Dùng bộ đếm để xác nhận địa chỉ sai không gọi kênh dự phòng.

[Mã Java](vi-du-java/Lesson043.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/03-da-hinh-va-hop-dong/vi-du-java/Lesson043.java` từ thư mục gốc.

## Lỗi thường gặp

Bắt mọi lỗi rồi gửi lại qua kênh khác có thể làm phát sinh gửi trùng hoặc che mất dữ liệu sai. Trả trạng thái lỗi có nghĩa và xác định điều kiện dự phòng.

---

[Bài trước · 42. Adapter cho xuất báo cáo](42-adapter-cho-xuat-bao-cao.md) · [Bài tiếp · 44. Liskov Substitution](44-liskov-substitution.md)
