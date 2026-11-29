# OOP trong ứng dụng doanh nghiệp

Bắt đầu từ ngôn ngữ nghiệp vụ và các bất biến cần giữ khi nhiều người cùng thao tác. Sau đó chọn cách lưu, cách đọc và cách trao đổi giữa ranh giới. Đọc [DDD Reference của Eric Evans](../materials/04-eric-evans-ddd-reference.pdf), [danh mục mẫu doanh nghiệp của Fowler](https://martinfowler.com/eaaCatalog/index.html) và [ví dụ Java của jMolecules](../materials/04-jmolecules-examples.zip).

Một hệ đặt hàng có thể bắt đầu bằng ứng dụng đơn khối theo module. Cùng một transaction có thể giữ thay đổi của một aggregate và bản ghi outbox. Khi đi qua ranh giới hệ thống, phải định nghĩa dữ liệu nào có thể đến trễ, đến lại hoặc xuất hiện sai thứ tự.

## Mô hình miền và lưu thay đổi

### 81. Ubiquitous Language

Tên hành động, trạng thái và báo cáo phải mang cùng nghĩa giữa người dùng nghiệp vụ, mã nguồn và test. Số thứ tự enum không diễn tả quy tắc doanh thu.

**Thực hành.** Viết quy tắc doanh thu bằng tên trạng thái và kiểm tra đơn đã hủy không được cộng. [Bài tham khảo 81](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/81-ubiquitous-language)

### 82. Entity và value object theo ngữ cảnh

Danh tính tùy câu hỏi nghiệp vụ. Một địa chỉ dùng để giao có thể là snapshot, còn điểm nhận hàng có định danh và vòng đời riêng.

**Thực hành.** Vẽ hai mô hình cho hai ngữ cảnh và quyết định khi nào hai địa chỉ hoặc hai điểm nhận được coi là giống nhau. [Bài tham khảo 82](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/82-entity-value-object)

### 83. Ranh giới aggregate

Chọn cụm vừa đủ để bảo vệ các quy tắc cần cập nhật nhất quán. Tham chiếu bằng mã có thể tránh kéo theo aggregate khác.

**Thực hành.** Đặt hạn mức tổng cho đơn. So sánh thêm vào hai đơn riêng và thêm đồng thời vào cùng một đơn. [Bài tham khảo 83](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/83-aggregate-boundary)

### 84. Domain event và outbox

Sự kiện mô tả điều đã xảy ra. Khi cần phát đáng tin cậy, lưu outbox cùng transaction với thay đổi trạng thái, rồi gửi qua worker.

**Thực hành.** Mô phỏng rollback và kiểm tra không có bản ghi để gửi. Mô phỏng gửi lặp để kiểm tra phía nhận. [Bài tham khảo 84](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/84-domain-event)

### 85. Repository và Unit of Work

Repository định nghĩa cách đọc và ghi theo nhu cầu miền. Unit of Work phối hợp commit hoặc rollback các thay đổi của một thao tác.

**Thực hành.** Lưu đơn và bản ghi outbox trong cùng transaction. Ép lỗi ở bước lưu thứ hai và kiểm tra cả hai được rollback. [Bài tham khảo 85](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/85-repository-unit-of-work)

## Mô hình hóa quy tắc

### 86. Domain service

Quy tắc liên quan nhiều đối tượng, không thuộc tự nhiên về một entity, có thể là dịch vụ miền. Application service điều phối lưu trữ và giao tiếp.

**Thực hành.** Viết hàm định giá đầu vào là dòng hàng và chính sách. Test hàm không cần database. [Bài tham khảo 86](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/86-domain-service)

### 87. Specification

Dùng điều kiện có tên để kết hợp và giải thích kết quả. Nếu có phiên bản truy vấn, cần kiểm tra nhất quán với quy tắc miền.

**Thực hành.** Xây điều kiện đủ mức và đúng vùng. Trả danh sách điều kiện trượt rồi so với bộ lọc dữ liệu. [Bài tham khảo 87](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/87-specification)

### 88. Policy object

Một chính sách đóng gói quyết định có thể đổi theo ngữ cảnh. Đầu vào và đầu ra cần có đơn vị và quy tắc làm tròn.

**Thực hành.** Tạo chính sách phí theo hai vùng. Thêm vùng mới qua cấu hình hoặc triển khai và giữ nguyên test cũ. [Bài tham khảo 88](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/88-policy-object)

### 89. State Pattern

Mỗi trạng thái có thể sở hữu nhóm hành vi riêng khi máy trạng thái phức tạp. Enum cùng bảng chuyển hợp lệ đủ dùng cho hành vi nhỏ.

**Thực hành.** Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

### 90. Money và currency

Đơn vị tiền là một phần của giá trị. Dùng minor units hoặc BigDecimal với scale và rounding đã thống nhất.

**Thực hành.** Kiểm tra cộng cùng đơn vị, từ chối cộng khác đơn vị và làm tròn nhất quán tại ngưỡng giảm giá. [Bài tham khảo 90](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/90-money-currency)

## Nhất quán và tích hợp

### 91. Idempotency

Một khóa đại diện cho một ý định trong phạm vi đã xác định. Khóa trùng cùng payload trả kết quả cũ, khác payload báo xung đột.

**Thực hành.** Gửi cùng lệnh hai lần và chỉ tạo một đơn. Sau đó đổi số lượng với cùng khóa và kiểm tra bị từ chối. [Bài tham khảo 91](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/91-idempotency)

### 92. Optimistic concurrency

Ghi kèm phiên bản đã đọc. Nếu bản ghi không còn đúng phiên bản, ứng dụng xử lý xung đột hoặc đọc lại và kiểm tra lại bất biến.

**Thực hành.** Cho hai client đọc phiên bản 1, sau đó ghi lần lượt. Lần ghi sau báo xung đột và không ghi đè lần trước. [Bài tham khảo 92](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/92-optimistic-concurrency)

### 93. Bounded Context

Mỗi ngữ cảnh có thuật ngữ và mô hình riêng. Đặt hàng và tồn kho có thể dùng chung SKU nhưng sở hữu các quy tắc khác nhau.

**Thực hành.** Vẽ hai module, mô tả ý nghĩa SKU và ký kết dữ liệu tối thiểu qua biên. [Bài tham khảo 93](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/93-bounded-context)

### 94. Anti-corruption Layer

Một adapter dịch mã và nghĩa của hệ thống ngoài thành ngôn ngữ nội bộ. Giá trị chưa biết cần chính sách xử lý rõ.

**Thực hành.** Dịch hai mã vận chuyển đã biết, gửi mã lạ và kiểm tra lỗi có cấu trúc. [Bài tham khảo 94](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/94-anti-corruption-layer)

### 95. CQRS ở mức đơn giản

Tách mô hình cập nhật khỏi mô hình đọc khi truy vấn cần dữ liệu và hình dạng khác. Cùng một database vẫn có thể phục vụ cả hai.

**Thực hành.** Đọc một trang đơn với một lượt truy vấn. Nếu dùng projection bất đồng bộ, kiểm tra hành vi khi dữ liệu còn trễ. [Bài tham khảo 95](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/95-cqrs-lite)

### 96. Event sourcing

Event sourcing dùng chuỗi sự kiện làm nguồn trạng thái có thẩm quyền. Ghi version, hỗ trợ replay và định nghĩa tương thích dữ liệu sự kiện.

**Thực hành.** Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

### 97. Saga và bù trừ

Saga điều phối nhiều bước, mỗi bước commit cục bộ. Bù trừ là hành động nghiệp vụ mới, nên cần theo dõi và thử lại được.

**Thực hành.** Sau khi giữ hàng, mô phỏng thanh toán thất bại. Kiểm tra tồn kho được trả đúng một lần kể cả khi nhận lại sự kiện. [Bài tham khảo 97](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/97-saga)

## Kiến trúc, kiểm thử và bài tổng hợp

### 98. Hexagonal Architecture

Lõi định nghĩa use case và cổng cần dùng. Adapter chuyển dữ liệu từ HTTP, DB hoặc bộ nhớ mà không kéo framework vào miền.

**Thực hành.** Chạy use case qua adapter bộ nhớ, rồi lập thiết kế adapter HTTP sử dụng cùng hợp đồng. [Bài tham khảo 98](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/98-hexagonal)

### 99. Kiểm thử miền, adapter và luồng

Test miền kiểm hành vi thuần. Contract test kiểm cổng, test tích hợp kiểm transaction và lệnh cạnh tranh, E2E kiểm đường đi người dùng.

**Thực hành.** Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

### 100. Thiết kế hệ đặt hàng

Ghép các quyết định dựa trên yêu cầu vận hành. Outbox, khóa phiên bản và idempotency giải quyết ba tình huống lỗi khác nhau.

**Thực hành.** Chạy [bài tổng hợp Java](05-du-an-dat-hang.md), sau đó thiết kế adapter SQL với transaction và viết tiêu chí cho replay, khởi động lại và xử lý lỗi. [Bài tham khảo 100](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)
