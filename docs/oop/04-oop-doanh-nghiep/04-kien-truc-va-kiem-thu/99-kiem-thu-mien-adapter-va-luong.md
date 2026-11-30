# 99. Kiểm thử miền, adapter và luồng

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Test miền kiểm hành vi thuần. Contract test kiểm cổng, test tích hợp kiểm transaction và lệnh cạnh tranh, E2E kiểm đường đi người dùng.

## Mục tiêu học

Phân biệt kiểm thử miền, hợp đồng lưu và luồng qua cổng vào bằng ba kịch bản có kết quả kiểm được.

## Lý thuyết

Kiểm thử miền xác nhận quy tắc bằng đối tượng và dữ liệu thuần. Contract test dùng cùng kịch bản cho các cài đặt của một cổng. Kiểm thử tích hợp xác nhận adapter thật và các cam kết như transaction, ghi có điều kiện hoặc ánh xạ dữ liệu.

Ví dụ kiểm đơn rỗng tại constructor, xung đột phiên bản qua `Orders` và đường tạo đơn qua adapter request. Các lớp kiểm này giúp chỉ ra lỗi thuộc quy tắc, lưu trữ hay xử lý đầu vào.

Kho bộ nhớ có thể kiểm cam kết đã mô phỏng. Nó không chứng minh cách database khóa hoặc rollback. Khi có adapter SQL, chạy test giao dịch trên nó, dùng hai kết nối cho cạnh tranh và giữ một số ít test qua đường người dùng.

### Cơ chế và hợp đồng

Mỗi lớp kiểm trả lời câu hỏi khác. Test miền kiểm hợp lệ và chuyển trạng thái. Contract test kiểm nghĩa cổng trên mỗi adapter. Integration test chạy adapter thật để kiểm SQL, isolation hay giao dịch. End-to-end kiểm một số đường quan trọng qua biên vận hành, kể cả ánh xạ đầu vào và đầu ra.

### Đối chiếu thiết kế

Ví dụ bộ nhớ minh họa stale version và endpoint nhỏ. Để chứng minh production, dùng hai kết nối đọc cùng version, ghi cạnh tranh và kiểm 1 tác dụng. Thêm test rollback khi outbox lỗi nếu lệnh cam kết atomicity. Test đầu ra quan sát được giúp refactor cài đặt mà không sửa mọi test mock.

### Tự kiểm lý thuyết

**Câu hỏi.** Test fake qua hết có chứng minh ràng buộc UNIQUE hoặc transaction thật hoạt động không?

**Đáp án.** Không. Fake kiểm hợp đồng đã mô phỏng. Chạy contract test và kịch bản rollback hoặc cạnh tranh trên adapter thật.

## Tình huống thực tế

Nhóm phát triển cần tìm nhanh lỗi đơn trống, lỗi ghi đè phiên bản và lỗi ánh xạ request để sửa đúng tầng.

## Sơ đồ minh họa

Ba đường kiểm tra quan sát ba ranh giới. Trong ví dụ, cổng lưu chạy bằng `MemoryOrders` và biên nhận yêu cầu là `Endpoint`. Kiểm thử SQL hoặc giao dịch thật cần adapter thật.

```mermaid
flowchart LR
    A["Kiểm miền"] --> B["Order từ chối danh sách rỗng"]
    C["Kiểm hợp đồng lưu"] --> D["Orders từ chối ghi phiên bản cũ"]
    E["Kiểm luồng qua biên"] --> F["Endpoint.post"]
    F --> G["Đơn đọc lại được qua Orders"]
```

## Thực hành

Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

## Lời giải Java từng bước

1. Kiểm trực tiếp bất biến đơn rỗng ở tầng miền.
2. Chạy hợp đồng adapter cho lưu và xung đột phiên bản trên kho bộ nhớ.
3. Kiểm luồng qua biên request để xác nhận việc chuyển dữ liệu và lưu đơn.

[Mã Java](vi-du-java/Lesson099.java) · Chạy `java --source 17 docs/oop/04-oop-doanh-nghiep/04-kien-truc-va-kiem-thu/vi-du-java/Lesson099.java` từ thư mục gốc.

## Lỗi thường gặp

Chỉ có test qua HTTP làm lỗi khó định vị, còn chỉ dùng fake không chứng minh giao dịch SQL. Dùng test nhỏ cho miền và thêm test tích hợp thật khi có adapter thật.

---

[Bài trước · 98. Hexagonal Architecture](98-hexagonal-architecture.md) · [Bài tiếp · 100. Thiết kế hệ đặt hàng](100-thiet-ke-he-dat-hang.md)
