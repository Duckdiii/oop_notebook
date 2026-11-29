# 68. In-memory fake

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Fake thực thi một phiên bản nhỏ của hợp đồng, giúp test hành vi. Contract test chung phát hiện sai khác với adapter thật.

## Mục tiêu học

Chạy cùng kịch bản tạo, đọc, cập nhật và chống ghi trùng trên fake bộ nhớ và adapter tệp.

## Lý thuyết

Fake là bản cài đặt chạy được của hợp đồng với cách lưu đơn giản. Mục tiêu là tái hiện những hành vi caller dựa vào, như tạo trùng bị từ chối, cập nhật bản ghi thiếu trả false và tìm mã lạ trả rỗng.

Dùng cùng contract test cho map và adapter tệp. Nếu fake dùng `put` cho cả create lẫn update, nó có thể che khác biệt với cách lưu thật. Thử tạo trùng và đọc lại bắt được sai khác này.

Bài kiểm cả reopen tệp để chứng minh lưu thành công qua một instance mới. Adapter tệp minh họa một writer và dữ liệu nhỏ. Các đảm bảo ghi nguyên tử, nhiều tiến trình và giao dịch cần test với adapter production.

### Cơ chế và hợp đồng

Stub trả dữ liệu được dựng sẵn, mock thường kiểm tương tác đã kỳ vọng, còn fake chạy một mô hình nhỏ của hợp đồng. Với kho, fake cần đúng tạo trùng, cập nhật thiếu và đọc snapshot. Không cần ép thứ tự từng dòng gọi nếu caller chỉ quan tâm kết quả.

### Đối chiếu thiết kế

Contract test chạy trên fake và adapter tệp trong bài. Nếu adapter thật còn unique constraint, isolation hoặc rollback, thêm test trên nó. Kiểm hợp đồng qua lượt đọc sau cập nhật và sau khi mở lại kho, thay vì chỉ kiểm `save` đã được gọi một lần.

### Tự kiểm lý thuyết

**Câu hỏi.** Nếu fake kiểm create trùng còn adapter tệp ghi đè, test nghiệp vụ dùng fake có thể bỏ sót vấn đề gì?

**Đáp án.** Nó qua ở bộ nhớ nhưng mất giá trị cũ khi tích hợp. Chạy cùng contract test cho cả hai adapter.

## Tình huống thực tế

Đội dự án muốn test nghiệp vụ nhanh bằng bộ nhớ và có một phép thử hợp đồng chứng minh cách lưu thật xử lý cùng quy tắc tạo mới.

## Thực hành

Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

## Lời giải Java từng bước

1. Định nghĩa hành vi tạo, sửa và đọc chung cho repository.
2. Cài fake bằng map và một adapter file đơn giản cho cùng hợp đồng.
3. Chạy cùng một contract test trên cả hai và kiểm tra dữ liệu vẫn đọc được khi mở lại file.

[Mã Java](vi-du-java/Lesson068.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/03-phu-thuoc-va-kiem-thu/vi-du-java/Lesson068.java` từ thư mục gốc.

## Lỗi thường gặp

Fake chỉ dùng put cho mọi thao tác có thể che lỗi cập nhật bản ghi thiếu hoặc tạo trùng. Chạy chung contract test và kiểm khả năng mở lại adapter tệp.

---

[Bài trước · 67. Clock injection](67-clock-injection.md) · [Bài tiếp · 69. Temporal coupling](69-temporal-coupling.md)
