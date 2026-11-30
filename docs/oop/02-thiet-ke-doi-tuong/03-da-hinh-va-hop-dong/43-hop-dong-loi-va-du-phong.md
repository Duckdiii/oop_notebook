# 43. Hợp đồng lỗi và dự phòng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dịch vụ gửi thông báo bị timeout. Trường hợp này khác với việc người dùng nhập sai địa chỉ.

## Ví dụ từng bước

1. **Bắt đầu.** Thử một lần kênh chính trả TIMEOUT và một lần trả BAD_ADDRESS.
2. **Xử lý.** Chỉ với TIMEOUT, hàm send mới gọi kênh dự phòng.
3. **Kết quả.** Bộ đếm kênh phụ tăng đúng một lần. Địa chỉ sai được trả về để sửa.

**Hiểu theo cách này.** Hợp đồng lỗi cho bên gọi đủ thông tin để quyết định chờ, thử lại, chuyển kênh hay sửa dữ liệu.

## Sơ đồ minh họa

Kênh phụ chỉ được gọi ở nhánh `TIMEOUT` của ví dụ. Nếu kênh chính trả `BAD_ADDRESS`, caller nhận kết quả đó để sửa dữ liệu. Hệ thống thật còn cần xét trường hợp kênh chính đã gửi nhưng phản hồi đến muộn.

```mermaid
---
config:
  flowchart:
    nodeSpacing: 16
    rankSpacing: 32
    wrappingWidth: 90
    padding: 7
---
flowchart TD
    C["send gọi kênh chính"]
    C --> Q{"Kết quả là TIMEOUT?"}
    Q -->|Có| F["Gọi kênh dự phòng"]
    Q -->|Không| R["Giữ SENT hoặc BAD_ADDRESS"]
    F --> X["Trả kết quả"]
    R --> X

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    X ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Phân biệt timeout với địa chỉ sai và xác minh chỉ timeout mới gọi kênh dự phòng.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Kênh chính có thể trả địa chỉ sai hoặc không phản hồi đúng hạn. **Timeout** nghĩa là chưa nhận phản hồi kịp. **Fallback** là đường dự phòng dùng khi kết quả thuộc loại cho phép thử phương án khác.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Theo sơ đồ, gửi qua kênh chính trước. Khi nhận TIMEOUT, gọi kênh phụ. Với BAD_ADDRESS, trả lỗi địa chỉ để caller sửa dữ liệu. Kịch bản của bài chạy cả hai và đếm đúng một lượt gọi kênh phụ.

### Khi áp dụng

Timeout không chứng minh thông báo chưa gửi. Nhà cung cấp có thể hoàn tất nhưng phản hồi bị mất. Hệ thật cần cách xác định một thông báo qua mã hoặc đối soát, để chuyển kênh không vô tình gửi lại cùng tin.

Hợp đồng nên phân loại thành công, lỗi cần sửa và lỗi có thể thử tiếp. Thử lại nên có giới hạn và có cách theo dõi tác dụng phụ. Phân loại trong adapter giúp phần điều phối áp luật thống nhất.

### Tự kiểm lý thuyết

**Câu hỏi.** BAD_ADDRESS có nên gọi kênh dự phòng chỉ vì gửi chính chưa thành công không?

**Đáp án.** Không theo bài này. Cần thông tin đúng trước. Chỉ TIMEOUT được lắp đường dự phòng.

## Tình huống thực tế

Dịch vụ nhắc lịch chuyển sang kênh phụ khi nhà cung cấp chính không phản hồi. Địa chỉ sai cần sửa dữ liệu khách hàng.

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
