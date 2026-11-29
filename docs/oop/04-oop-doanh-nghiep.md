# OOP trong ứng dụng doanh nghiệp

Bắt đầu từ ngôn ngữ nghiệp vụ và các bất biến cần giữ khi nhiều người cùng thao tác. Sau đó chọn cách lưu, cách đọc và cách trao đổi giữa ranh giới. Đọc [DDD Reference của Eric Evans](../materials/04-eric-evans-ddd-reference.pdf), [danh mục mẫu doanh nghiệp của Fowler](https://martinfowler.com/eaaCatalog/index.html) và [ví dụ Java của jMolecules](../materials/04-jmolecules-examples.zip).

Một hệ đặt hàng có thể bắt đầu bằng ứng dụng đơn khối theo module. Cùng một transaction có thể giữ thay đổi của một aggregate và bản ghi outbox. Khi đi qua ranh giới hệ thống, phải định nghĩa dữ liệu nào có thể đến trễ, đến lại hoặc xuất hiện sai thứ tự.

## Mô hình miền và lưu thay đổi

### 81. Ubiquitous Language

Tên hành động, trạng thái và báo cáo phải mang cùng nghĩa giữa người dùng nghiệp vụ, mã nguồn và test. Số thứ tự enum không diễn tả quy tắc doanh thu.

**Thực hành.** Viết quy tắc doanh thu bằng tên trạng thái và kiểm tra đơn đã hủy không được cộng. [Bài tham khảo 81](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/81-ubiquitous-language)

**Lời giải Java từng bước.**

1. Nêu rõ doanh thu trong ví dụ gồm tiền của đơn đã thanh toán hoặc đã giao.
2. Viết `countsAsRevenue` theo tên trạng thái nghiệp vụ.
3. Tính tổng có cả đơn đã hủy và xác nhận đơn đó không được cộng.

[Mã Java](examples/solutions/Lesson081.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson081.java` từ thư mục gốc.

### 82. Entity và value object theo ngữ cảnh

Danh tính tùy câu hỏi nghiệp vụ. Một địa chỉ dùng để giao có thể là snapshot, còn điểm nhận hàng có định danh và vòng đời riêng.

**Thực hành.** Vẽ hai mô hình cho hai ngữ cảnh và quyết định khi nào hai địa chỉ hoặc hai điểm nhận được coi là giống nhau. [Bài tham khảo 82](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/82-entity-value-object)

**Lời giải Java từng bước.**

1. Dùng `AddressLabel` như một giá trị được in trên đơn.
2. Cho `PickupSite` có mã định danh riêng, giữ nguyên dù địa chỉ thay đổi.
3. So hai địa chỉ giống nhau và hai điểm trùng địa chỉ nhưng khác mã.

[Mã Java](examples/solutions/Lesson082.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson082.java` từ thư mục gốc.

### 83. Ranh giới aggregate

Chọn cụm vừa đủ để bảo vệ các quy tắc cần cập nhật nhất quán. Tham chiếu bằng mã có thể tránh kéo theo aggregate khác.

**Thực hành.** Đặt hạn mức tổng cho đơn. So sánh thêm vào hai đơn riêng và thêm đồng thời vào cùng một đơn. [Bài tham khảo 83](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/83-aggregate-boundary)

**Lời giải Java từng bước.**

1. Đặt bất biến hạn mức trên từng aggregate `Order`.
2. Dồn việc kiểm và tăng tổng trong cùng vùng khóa của mỗi đơn.
3. Gửi hai yêu cầu cùng lúc cho một đơn rồi thử cùng số tiền trên hai đơn độc lập.

[Mã Java](examples/solutions/Lesson083.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson083.java` từ thư mục gốc.

### 84. Domain event và outbox

Sự kiện mô tả điều đã xảy ra. Khi cần phát đáng tin cậy, lưu outbox cùng transaction với thay đổi trạng thái, rồi gửi qua worker.

**Thực hành.** Mô phỏng rollback và kiểm tra không có bản ghi để gửi. Mô phỏng gửi lặp để kiểm tra phía nhận. [Bài tham khảo 84](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/84-domain-event)

**Lời giải Java từng bước.**

1. Tạo `OrderConfirmed` với mã sự kiện ổn định.
2. Chuẩn bị đơn và outbox trong một snapshot, rồi công bố cả hai cùng lúc nếu commit thành công.
3. Mô phỏng rollback và giao trùng, kiểm tra phía nhận chỉ ghi nhận một lần.

[Mã Java](examples/solutions/Lesson084.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson084.java` từ thư mục gốc.

### 85. Repository và Unit of Work

Repository định nghĩa cách đọc và ghi theo nhu cầu miền. Unit of Work phối hợp commit hoặc rollback các thay đổi của một thao tác.

**Thực hành.** Lưu đơn và bản ghi outbox trong cùng transaction. Ép lỗi ở bước lưu thứ hai và kiểm tra cả hai được rollback. [Bài tham khảo 85](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/85-repository-unit-of-work)

**Lời giải Java từng bước.**

1. Cho mỗi `UnitOfWork` giữ bản thay đổi chưa công bố.
2. Ghi cả đơn lẫn mục outbox rồi commit một snapshot bất biến.
3. Ép lỗi khi ghi sự kiện; sau rollback chỉ thấy các thay đổi của lần thành công.

[Mã Java](examples/solutions/Lesson085.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson085.java` từ thư mục gốc.

## Mô hình hóa quy tắc

### 86. Domain service

Quy tắc liên quan nhiều đối tượng, không thuộc tự nhiên về một entity, có thể là dịch vụ miền. Application service điều phối lưu trữ và giao tiếp.

**Thực hành.** Viết hàm định giá đầu vào là dòng hàng và chính sách. Test hàm không cần database. [Bài tham khảo 86](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/86-domain-service)

**Lời giải Java từng bước.**

1. Đặt quy tắc tính giá thuần trong `Pricing` với dòng hàng và policy làm đầu vào.
2. Để tầng ứng dụng gọi quy tắc rồi chuyển kết quả vào cổng lưu.
3. Kiểm tra hàm miền riêng và xác nhận tầng ứng dụng lưu đúng kết quả.

[Mã Java](examples/solutions/Lesson086.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson086.java` từ thư mục gốc.

### 87. Specification

Dùng điều kiện có tên để kết hợp và giải thích kết quả. Nếu có phiên bản truy vấn, cần kiểm tra nhất quán với quy tắc miền.

**Thực hành.** Xây điều kiện đủ mức và đúng vùng. Trả danh sách điều kiện trượt rồi so với bộ lọc dữ liệu. [Bài tham khảo 87](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/87-specification)

**Lời giải Java từng bước.**

1. Biểu diễn mỗi điều kiện bằng predicate có mã.
2. Dùng `violations()` để giải thích và dựng predicate tổng hợp cho bộ lọc.
3. So kết quả lọc với kết quả kiểm từng đối tượng.

[Mã Java](examples/solutions/Lesson087.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson087.java` từ thư mục gốc.

### 88. Policy object

Một chính sách đóng gói quyết định có thể đổi theo ngữ cảnh. Đầu vào và đầu ra cần có đơn vị và quy tắc làm tròn.

**Thực hành.** Tạo chính sách phí theo hai vùng. Thêm vùng mới qua cấu hình hoặc triển khai và giữ nguyên test cũ. [Bài tham khảo 88](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/88-policy-object)

**Lời giải Java từng bước.**

1. Bọc cấu hình phí theo vùng và chọn đơn vị VND trong kiểu kết quả.
2. Tính phí từ cấu hình và làm tròn nửa lên ở mức đồng.
3. Thêm vùng trong cấu hình mới và kiểm tra kết quả cũ vẫn giữ nguyên.

[Mã Java](examples/solutions/Lesson088.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson088.java` từ thư mục gốc.

### 89. State Pattern

Mỗi trạng thái có thể sở hữu nhóm hành vi riêng khi máy trạng thái phức tạp. Enum cùng bảng chuyển hợp lệ đủ dùng cho hành vi nhỏ.

**Thực hành.** Vẽ bảng lệnh cho nháp, đã xác nhận và đã giao. Kiểm tra mỗi trạng thái từ chối các lệnh ngoài bảng. [Bài tham khảo 89](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/89-state-pattern)

**Lời giải Java từng bước.**

1. Đặt thao tác chuyển trạng thái vào triển khai riêng của mỗi state.
2. Cho hợp đồng mặc định từ chối lệnh mà state không hỗ trợ.
3. Chạy mọi lệnh bị cấm ở các mốc và kiểm tra đường đúng nháp–xác nhận–giao.

[Mã Java](examples/solutions/Lesson089.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson089.java` từ thư mục gốc.

### 90. Money và currency

Đơn vị tiền là một phần của giá trị. Dùng minor units hoặc BigDecimal với scale và rounding đã thống nhất.

**Thực hành.** Kiểm tra cộng cùng đơn vị, từ chối cộng khác đơn vị và làm tròn nhất quán tại ngưỡng giảm giá. [Bài tham khảo 90](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/90-money-currency)

**Lời giải Java từng bước.**

1. Giữ số tiền nguyên theo đơn vị nhỏ nhất cùng mã tiền tệ.
2. Từ chối cộng khác đơn vị và dùng phép cộng kiểm tràn.
3. Làm tròn giảm giá khi đổi từ `BigDecimal` về đơn vị nhỏ nhất.

[Mã Java](examples/solutions/Lesson090.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson090.java` từ thư mục gốc.

## Nhất quán và tích hợp

### 91. Idempotency

Một khóa đại diện cho một ý định trong phạm vi đã xác định. Khóa trùng cùng payload trả kết quả cũ, khác payload báo xung đột.

**Thực hành.** Gửi cùng lệnh hai lần và chỉ tạo một đơn. Sau đó đổi số lượng với cùng khóa và kiểm tra bị từ chối. [Bài tham khảo 91](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/91-idempotency)

**Lời giải Java từng bước.**

1. Dùng phạm vi khách hàng cùng khóa để tra lần đặt trước.
2. Nếu payload giống, trả kết quả ban đầu; nếu khác, báo xung đột.
3. Kiểm tra hai lần gửi chỉ tạo một đơn và khóa của khách khác vẫn độc lập.

[Mã Java](examples/solutions/Lesson091.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson091.java` từ thư mục gốc.

### 92. Optimistic concurrency

Ghi kèm phiên bản đã đọc. Nếu bản ghi không còn đúng phiên bản, ứng dụng xử lý xung đột hoặc đọc lại và kiểm tra lại bất biến.

**Thực hành.** Cho hai client đọc phiên bản 1, sau đó ghi lần lượt. Lần ghi sau báo xung đột và không ghi đè lần trước. [Bài tham khảo 92](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/92-optimistic-concurrency)

**Lời giải Java từng bước.**

1. Cho hai client lấy snapshot có cùng phiên bản ban đầu.
2. Chỉ ghi khi phiên bản dự kiến khớp với phiên bản hiện tại, rồi tăng phiên bản.
3. Ghi theo hai snapshot cũ và kiểm tra lần sau báo xung đột.

[Mã Java](examples/solutions/Lesson092.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson092.java` từ thư mục gốc.

### 93. Bounded Context

Mỗi ngữ cảnh có thuật ngữ và mô hình riêng. Đặt hàng và tồn kho có thể dùng chung SKU nhưng sở hữu các quy tắc khác nhau.

**Thực hành.** Vẽ hai module, mô tả ý nghĩa SKU và ký kết dữ liệu tối thiểu qua biên. [Bài tham khảo 93](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/93-bounded-context)

**Lời giải Java từng bước.**

1. Đặt mô hình đặt hàng và tồn kho trong hai phạm vi riêng.
2. Đặt hàng giữ dòng và giá; thông điệp qua biên chỉ gửi mã đơn, SKU và số lượng cần giữ.
3. Tồn kho áp dụng quy tắc tồn khả dụng và thử hai lần giữ vượt và vừa đủ.

[Mã Java](examples/solutions/Lesson093.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson093.java` từ thư mục gốc.

### 94. Anti-corruption Layer

Một adapter dịch mã và nghĩa của hệ thống ngoài thành ngôn ngữ nội bộ. Giá trị chưa biết cần chính sách xử lý rõ.

**Thực hành.** Dịch hai mã vận chuyển đã biết, gửi mã lạ và kiểm tra lỗi có cấu trúc. [Bài tham khảo 94](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/94-anti-corruption-layer)

**Lời giải Java từng bước.**

1. Đặt mã vận chuyển bên ngoài ở adapter ánh xạ.
2. Chuyển mã đã biết về enum nội bộ và biểu diễn lỗi chưa biết với dữ liệu kèm theo.
3. Thử hai ánh xạ thành công và một mã lạ.

[Mã Java](examples/solutions/Lesson094.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson094.java` từ thư mục gốc.

### 95. CQRS ở mức đơn giản

Tách mô hình cập nhật khỏi mô hình đọc khi truy vấn cần dữ liệu và hình dạng khác. Cùng một database vẫn có thể phục vụ cả hai.

**Thực hành.** Đọc một trang đơn với một lượt truy vấn. Nếu dùng projection bất đồng bộ, kiểm tra hành vi khi dữ liệu còn trễ. [Bài tham khảo 95](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/95-cqrs-lite)

**Lời giải Java từng bước.**

1. Tách lệnh tạo đơn khỏi truy vấn trả một trang dòng hiển thị.
2. Mô phỏng projection được cập nhật riêng sau lệnh.
3. Kiểm tra độ trễ trước khi đồng bộ và mỗi trang chỉ đọc một lần từ cổng truy vấn.

[Mã Java](examples/solutions/Lesson095.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson095.java` từ thư mục gốc.

### 96. Event sourcing

Event sourcing dùng chuỗi sự kiện làm nguồn trạng thái có thẩm quyền. Ghi version, hỗ trợ replay và định nghĩa tương thích dữ liệu sự kiện.

**Thực hành.** Replay các sự kiện để dựng lại đơn, thử phát lại hai lần với projection và kiểm tra quy tắc chống ghi trùng. [Bài tham khảo 96](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/96-event-sourcing)

**Lời giải Java từng bước.**

1. Dùng event có số thứ tự và chỉ chấp nhận replay liên tục để dựng trạng thái.
2. Áp dụng phép thay đổi của từng event lên snapshot mới.
3. Dùng mã event để projection bỏ lượt đọc trùng và thử một luồng thiếu sự kiện.

[Mã Java](examples/solutions/Lesson096.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson096.java` từ thư mục gốc.

### 97. Saga và bù trừ

Saga điều phối nhiều bước, mỗi bước commit cục bộ. Bù trừ là hành động nghiệp vụ mới, nên cần theo dõi và thử lại được.

**Thực hành.** Sau khi giữ hàng, mô phỏng thanh toán thất bại. Kiểm tra tồn kho được trả đúng một lần kể cả khi nhận lại sự kiện. [Bài tham khảo 97](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/97-saga)

**Lời giải Java từng bước.**

1. Giữ lượng tồn được đặt trước theo mã đơn.
2. Khi thanh toán thất bại, bù trừ bằng cách trả lại phần đặt trước và bỏ giữ chỗ.
3. Giao hai lần cùng thông báo thất bại để kiểm tồn chỉ tăng lại một lần.

[Mã Java](examples/solutions/Lesson097.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson097.java` từ thư mục gốc.

## Kiến trúc, kiểm thử và bài tổng hợp

### 98. Hexagonal Architecture

Lõi định nghĩa use case và cổng cần dùng. Adapter chuyển dữ liệu từ HTTP, DB hoặc bộ nhớ mà không kéo framework vào miền.

**Thực hành.** Chạy use case qua adapter bộ nhớ, rồi lập thiết kế adapter HTTP sử dụng cùng hợp đồng. [Bài tham khảo 98](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/98-hexagonal)

**Lời giải Java từng bước.**

1. Định nghĩa cổng vào `PlaceOrder`, use case và cổng ra `Orders`.
2. Gắn adapter bộ nhớ với cổng ra và adapter request mỏng với cổng vào.
3. Gọi use case qua hai đường và xác nhận cả hai áp dụng cùng luật số lượng.

[Mã Java](examples/solutions/Lesson098.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson098.java` từ thư mục gốc.

### 99. Kiểm thử miền, adapter và luồng

Test miền kiểm hành vi thuần. Contract test kiểm cổng, test tích hợp kiểm transaction và lệnh cạnh tranh, E2E kiểm đường đi người dùng.

**Thực hành.** Kiểm tra đơn rỗng bằng test miền, cập nhật tranh chấp bằng test persistence, và luồng đặt thành công tại biên. [Bài tham khảo 99](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/99-testing-the-domain)

**Lời giải Java từng bước.**

1. Kiểm trực tiếp bất biến đơn rỗng ở tầng miền.
2. Chạy hợp đồng adapter cho lưu và xung đột phiên bản trên kho bộ nhớ.
3. Kiểm luồng qua biên request để xác nhận việc chuyển dữ liệu và lưu đơn.

[Mã Java](examples/solutions/Lesson099.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson099.java` từ thư mục gốc.

### 100. Thiết kế hệ đặt hàng

Ghép các quyết định dựa trên yêu cầu vận hành. Outbox, khóa phiên bản và idempotency giải quyết ba tình huống lỗi khác nhau.

**Thực hành.** Chạy [bài tổng hợp Java](05-du-an-dat-hang.md), sau đó thiết kế adapter SQL với transaction và viết tiêu chí cho replay, khởi động lại và xử lý lỗi. [Bài tham khảo 100](https://github.com/taovietducofficial/OOP-Competitive/tree/42b19c6f19c6a9c98ab373f6a640cd403fd8e6cf/100-capstone-order-system)

**Lời giải Java từng bước.**

1. Chạy ví dụ tổng hợp với kho bộ nhớ, khóa yêu cầu và phiên bản đơn.
2. Ghi trạng thái xác nhận cùng bản ghi outbox, giữ cả hai nguyên vẹn nếu ghi thất bại.
3. Thử gửi lặp, ghi cạnh tranh và rollback, rồi đối chiếu tiêu chí SQL để mở rộng.

[Mã Java](examples/solutions/Lesson100.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson100.java` từ thư mục gốc.
