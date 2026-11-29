# Refactoring, SOLID và mẫu thiết kế

Giữ nguyên hành vi quan sát được bằng test mô tả hệ thống hiện tại. Chọn một lý do thay đổi cụ thể, như thêm kênh gửi, rồi đo số nơi phải sửa hoặc số lần test phải gọi I/O. [Danh mục của Fowler](https://refactoring.com/catalog/), [bài giảng MIT](../materials/02-mit-design-patterns.pdf) và [mã nguồn các pattern Java](../materials/03-java-design-patterns-examples.zip) có ví dụ đọc kèm.

SOLID gồm Single Responsibility (một nhóm lý do thay đổi), Open/Closed (mở rộng tại điểm biến thiên đã biết), Liskov Substitution (giữ hợp đồng của kiểu cha), Interface Segregation (giao diện sát nhu cầu caller) và Dependency Inversion (quy tắc cấp cao phụ thuộc hợp đồng do nó cần). Composition phù hợp khi các vai trò thay đổi độc lập. Những lựa chọn này nên được kiểm bằng thay đổi cụ thể.

## Trách nhiệm, gắn kết và hành vi

### 56. Single Responsibility

Xác định ai yêu cầu thay đổi và dữ liệu nào đổi cùng nhau. Thuế, định dạng và gửi hóa đơn thường có lịch thay đổi riêng.

**Thực hành.** Tách cách trình bày khỏi tính tiền. Dùng cùng test tổng trước và sau thay đổi. [Bài tham khảo 56](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/56-single-responsibility)

**Lời giải Java từng bước.**

1. Giữ quy tắc tính tiền trong `Invoice`.
2. Tách trình bày sang `render` để định dạng thay đổi độc lập.
3. Kiểm tra đầu ra cũ và xác nhận đổi nhãn không đổi tổng.

[Mã Java](examples/solutions/Lesson056.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson056.java` từ thư mục gốc.

### 57. Extract Collaborator

Giữ chữ ký cũ, chuyển một phần việc có tên miền rõ sang cộng tác viên. Lớp cũ có thể làm điểm chuyển tiếp trong lúc di chuyển caller.

**Thực hành.** Tách bộ tạo mã khỏi dịch vụ đặt vé. Snapshot kết quả trả về phải giữ nguyên. [Bài tham khảo 57](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/57-extract-collaborator)

**Lời giải Java từng bước.**

1. Giữ nguyên API `reserve(seats)` và định dạng kết quả.
2. Tách trách nhiệm cấp mã vào `TicketIds` rồi truyền cho dịch vụ.
3. Dùng cùng kỳ vọng đầu ra với các mã được cung cấp tất định.

[Mã Java](examples/solutions/Lesson057.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson057.java` từ thư mục gốc.

### 58. Cohesion

Dùng bảng phương thức và trường để phát hiện cụm công việc. Cụm dùng chung dữ liệu có thể cần ở cùng nhau vì cùng bảo vệ bất biến.

**Thực hành.** Vẽ nhóm thao tác tính giá và gửi thông báo. Giải thích một trường dùng chung thật sự có lý do gì. [Bài tham khảo 58](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/58-cohesion)

**Lời giải Java từng bước.**

1. Lập bảng trường mà mỗi phương thức sử dụng.
2. Nối phương thức nếu chúng chia sẻ một trường, kể cả nối bắc cầu.
3. Kiểm tra tính giá và gửi thông báo tách thành hai cụm.

[Mã Java](examples/solutions/Lesson058.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson058.java` từ thư mục gốc.

### 59. Command–Query Separation

Query đọc dữ liệu, command thay đổi dữ liệu. Một command có thể trả kết quả của chính thao tác nếu hợp đồng cần.

**Thực hành.** Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

**Lời giải Java từng bước.**

1. Dùng `recordSale` làm command và `total` làm query.
2. Query trả giá trị hiện có mà không ghi thêm giao dịch.
3. Đọc hai lần trước và sau một command để kiểm sự thay đổi đúng lúc.

[Mã Java](examples/solutions/Lesson059.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson059.java` từ thư mục gốc.

### 60. Law of Demeter

Tránh phụ thuộc vào cấu trúc sâu của object khác. Đặt câu hỏi theo nghiệp vụ ở nơi biết dữ liệu phù hợp.

**Thực hành.** Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

**Lời giải Java từng bước.**

1. Đưa câu hỏi về vùng giao vào đối tượng đơn hàng.
2. Để bộ tính phí chỉ gọi `deliveryZone()` thay vì duyệt hồ sơ và địa chỉ.
3. Kiểm tra adapter giữ vùng dưới hai biểu diễn cho cùng phí.

[Mã Java](examples/solutions/Lesson060.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson060.java` từ thư mục gốc.

## Các điểm mở rộng có kiểm soát

### 61. Open–Closed Principle

Tách điểm biến thiên lặp lại thành một hợp đồng. Nếu thay đổi chạm chính sách chung, chính hợp đồng vẫn có thể cần đổi.

**Thực hành.** Thêm loại phí thứ ba và đếm tệp cần sửa. Kiểm tra hai loại cũ giữ kết quả. [Bài tham khảo 61](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/61-open-closed)

**Lời giải Java từng bước.**

1. Đặt công thức phí sau `FeePolicy`.
2. Để `quote` kiểm tra đầu vào và chuyển việc tính sang policy.
3. Thêm loại miễn phí chỉ bằng policy mới và thử lại hai loại cũ.

[Mã Java](examples/solutions/Lesson061.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson061.java` từ thư mục gốc.

### 62. Handler registry

Map khóa tới handler giúp nơi chọn hành vi không biết toàn bộ cài đặt. Lúc lắp ghép cần phát hiện khóa trùng và thiếu.

**Thực hành.** Đăng ký một loại báo cáo mới. Thử mã lạ và hai handler trùng mã. [Bài tham khảo 62](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/62-handler-registry)

**Lời giải Java từng bước.**

1. Dựng registry từ khóa handler và phát hiện trùng khi đăng ký.
2. Tra theo khóa khi xử lý và báo lỗi rõ nếu khóa lạ.
3. Đăng ký hai loại báo cáo rồi thử lỗi trùng và lỗi thiếu.

[Mã Java](examples/solutions/Lesson062.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson062.java` từ thư mục gốc.

### 63. Decorator

Decorator chuyển tiếp hợp đồng rồi bổ sung hành vi. Thứ tự ghép có thể đổi kết quả vì hai lớp thực hiện việc khác nhau.

**Thực hành.** Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

**Lời giải Java từng bước.**

1. Cài hai decorator tuân cùng hợp đồng: cache và đo số lượt gọi.
2. Lắp bộ đo ngoài cache rồi đảo thứ tự lắp.
3. Gọi cùng khóa hai lần và kiểm tra bộ đo lần lượt thấy hai lượt và một lượt.

[Mã Java](examples/solutions/Lesson063.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson063.java` từ thư mục gốc.

### 64. Null Object

Một triển khai trung tính hữu ích khi hành vi trống là hợp lệ. Dữ liệu bắt buộc bị thiếu cần được báo rõ.

**Thực hành.** Dùng logger trống trong test. Vẫn báo lỗi nếu thiếu phương thức giao hàng bắt buộc. [Bài tham khảo 64](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/64-null-object)

**Lời giải Java từng bước.**

1. Cho logger có triển khai trung tính để caller vẫn gọi được một cách thống nhất.
2. Giữ phương thức giao hàng là dữ liệu bắt buộc trong constructor.
3. Thử logger trống và kiểm tra constructor vẫn báo khi thiếu phương thức giao.

[Mã Java](examples/solutions/Lesson064.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson064.java` từ thư mục gốc.

### 65. Factory Method

Trong mẫu GoF, lớp cha giao việc chọn kiểu sản phẩm cho hook mà subtype có thể cài đặt. Static factory có tên là một kỹ thuật khởi tạo riêng.

**Thực hành.** Viết một quy trình dùng cùng hợp đồng Document. Lớp con chọn trình đọc JSON hoặc CSV. [Bài tham khảo 65](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/65-factory-method)

**Lời giải Java từng bước.**

1. Để `Importer` giữ luồng gọi `createReader()` rồi đọc dữ liệu.
2. Mỗi subclass override factory method để chọn loại reader.
3. Chạy cùng thao tác import trên dạng CSV đơn giản và dòng văn bản.

[Mã Java](examples/solutions/Lesson065.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson065.java` từ thư mục gốc.

## Phụ thuộc và kiểm thử

### 66. Dependency Inversion

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

**Thực hành.** Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

**Lời giải Java từng bước.**

1. Để lõi khai báo `NotificationPort` theo điều nó cần.
2. Cho adapter triển khai cổng và tiêm cổng lúc lắp ghép.
3. Kiểm tra tính phí riêng và xác nhận chỉ phụ thuộc hợp đồng gửi.

[Mã Java](examples/solutions/Lesson066.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson066.java` từ thư mục gốc.

### 67. Clock injection

Clock cung cấp thời điểm theo lịch. Đo khoảng chạy cần một nguồn thời gian đơn điệu như System.nanoTime.

**Thực hành.** Test ngày hết hạn bằng Clock.fixed. Đo thời lượng bằng hiệu hai lần gọi nanoTime. [Bài tham khảo 67](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/67-clock-injection)

**Lời giải Java từng bước.**

1. Dùng `Clock` cho hạn hiệu lực theo lịch.
2. Dùng nguồn số tick riêng cho đo khoảng thời gian và lấy hiệu hai lần đọc.
3. Tiêm `Clock.fixed` và tick giả để khẳng định chính xác hai kết quả.

[Mã Java](examples/solutions/Lesson067.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson067.java` từ thư mục gốc.

### 68. In-memory fake

Fake thực thi một phiên bản nhỏ của hợp đồng, giúp test hành vi. Contract test chung phát hiện sai khác với adapter thật.

**Thực hành.** Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

**Lời giải Java từng bước.**

1. Định nghĩa hành vi tạo, sửa và đọc chung cho repository.
2. Cài fake bằng map và một adapter file đơn giản cho cùng hợp đồng.
3. Chạy cùng một contract test trên cả hai và kiểm tra dữ liệu vẫn đọc được khi mở lại file.

[Mã Java](examples/solutions/Lesson068.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson068.java` từ thư mục gốc.

### 69. Temporal coupling

Các lời gọi bắt buộc theo thứ tự nên được làm rõ trong API. Constructor hoặc factory có thể trả đối tượng đã sẵn sàng.

**Thực hành.** Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

**Lời giải Java từng bước.**

1. Chuyển dữ liệu bắt buộc sang constructor để đối tượng có thể sử dụng ngay.
2. Kiểm tra cấu hình trước khi cho phép tạo instance.
3. Gọi formatter ngay sau khi tạo và thử tiền tố thiếu.

[Mã Java](examples/solutions/Lesson069.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson069.java` từ thư mục gốc.

### 70. Test seam

Chỗ nối kiểm thử cho phép thay thế I/O với thay đổi nhỏ. Characterization test lưu lại hành vi đang có trước khi refactor.

**Thực hành.** Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

**Lời giải Java từng bước.**

1. Chốt chuỗi đầu ra bằng test hành vi của bản cũ.
2. Tạo seam `Output` để viết vào đích thay thế rồi tách phần xuất.
3. Thu đầu ra sau khi tách và dùng lại cùng kỳ vọng.

[Mã Java](examples/solutions/Lesson070.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson070.java` từ thư mục gốc.

## Vòng đời và ranh giới

### 71. Aggregate Root

Root quản lý thay đổi các đối tượng con và giữ bất biến của cả cụm. Snapshot giúp bên ngoài đọc mà vẫn giữ quyền kiểm soát tại root.

**Thực hành.** Thử thêm dòng vượt hạn mức. Danh sách và tổng tiền phải giữ nguyên. [Bài tham khảo 71](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/71-aggregate-root)

**Lời giải Java từng bước.**

1. Cho root quản lý danh sách dòng và tổng.
2. Tính tổng dự kiến và kiểm hạn mức trước khi sửa.
3. Thử thêm dòng vượt hạn mức rồi kiểm tra cả danh sách và tổng cũ.

[Mã Java](examples/solutions/Lesson071.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson071.java` từ thư mục gốc.

### 72. Builder cho cấu hình phức tạp

Builder phù hợp khi nhiều tùy chọn làm lời gọi constructor khó đọc. Phải kiểm tra các tổ hợp ở điểm tạo cuối.

**Thực hành.** Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

**Lời giải Java từng bước.**

1. Để builder giữ ngày kết thúc và lịch nhắc tùy chọn.
2. Buộc xác thực tổ hợp ngày ở constructor của giá trị cuối.
3. Tạo gói hợp lệ và thử lịch nhắc sau ngày kết thúc.

[Mã Java](examples/solutions/Lesson072.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson072.java` từ thư mục gốc.

### 73. Bất biến và with-method

final cố định tham chiếu. Giá trị thực sự bất biến còn cần dữ liệu con bất biến hoặc sao chép khi đi qua biên.

**Thực hành.** Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

**Lời giải Java từng bước.**

1. Sao chép danh sách con tại constructor để giữ bất biến.
2. Tạo phiên bản mới qua `withAddress` và giữ các giá trị còn lại.
3. Thay danh sách gốc và kiểm bản cũ, bản mới cùng giữ snapshot.

[Mã Java](examples/solutions/Lesson073.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson073.java` từ thư mục gốc.

### 74. Vòng đời tài nguyên

Đóng tài nguyên cả khi thao tác chính ném lỗi. try-with-resources gắn trách nhiệm đóng với phạm vi sử dụng.

**Thực hành.** Dùng AutoCloseable giả ném lỗi trong quá trình xử lý. Kiểm tra close được gọi đúng một lần. [Bài tham khảo 74](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/74-resource-lifecycle)

**Lời giải Java từng bước.**

1. Dùng `AutoCloseable` cho tài nguyên và `try`-with-resources trong thao tác.
2. Cho thao tác ném lỗi sau khi mở tài nguyên.
3. Kiểm tra lỗi vẫn được báo và `close()` được gọi đúng một lần.

[Mã Java](examples/solutions/Lesson074.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson074.java` từ thư mục gốc.

### 75. Khóa băm và giá trị thay đổi

Thay đổi trường dùng cho hashCode khi object đã ở trong HashMap có thể làm lookup thất bại.

**Thực hành.** Tái hiện với khóa mutable rồi chuyển sang khóa bất biến. Kiểm tra lookup và remove hoạt động. [Bài tham khảo 75](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/75-hash-key-mutation)

**Lời giải Java từng bước.**

1. Tạo khóa mutable có hash thay đổi và dùng nó trong `HashMap`.
2. Sửa khóa sau khi chèn để quan sát việc tìm kiếm thất bại.
3. Thay bằng `record` bất biến và kiểm tra đọc, xóa bằng khóa tương đương.

[Mã Java](examples/solutions/Lesson075.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson075.java` từ thư mục gốc.

## Lỗi ở biên và refactor ứng dụng

### 76. Fail fast và đầu vào tương thích

Từ chối sớm khi thiếu dữ liệu bắt buộc. Với hợp đồng phiên bản có mở rộng, client có thể bỏ qua trường tùy chọn chưa biết.

**Thực hành.** Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

**Lời giải Java từng bước.**

1. Đọc đúng trường bắt buộc và kiểm cả kiểu lẫn giá trị.
2. Bỏ qua trường mới khi màn hình chưa sử dụng nó.
3. Thử DTO có trường mở rộng, thiếu ID và ID sai kiểu.

[Mã Java](examples/solutions/Lesson076.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson076.java` từ thư mục gốc.

### 77. Result và exception

Result có kiểu phù hợp với kết quả nghiệp vụ thường gặp. Exception truyền lỗi kỹ thuật bất thường tới tầng có cách phục hồi.

**Thực hành.** Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

**Lời giải Java từng bước.**

1. Diễn tả hết chỗ bằng kết quả nghiệp vụ mà người gọi có thể dự đoán.
2. Để lỗi đọc từ hạ tầng truyền tới tầng có thể khôi phục.
3. Chạy tình huống còn chỗ, hết chỗ và adapter bị lỗi.

[Mã Java](examples/solutions/Lesson077.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson077.java` từ thư mục gốc.

### 78. Ánh xạ DTO

Adapter dịch dữ liệu của đối tác sang kiểu của miền. Miền có thể dùng mã lỗi và kiểu ngày độc lập.

**Thực hành.** Ánh xạ hai phiên bản định dạng ngày. Cùng dữ liệu hợp lệ tạo cùng giá trị miền. [Bài tham khảo 78](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/78-dto-mapping)

**Lời giải Java từng bước.**

1. Đặt tên kiểu DTO theo đối tác và giữ `LocalDate` trong miền.
2. Chọn parser theo phiên bản trước khi tạo giá trị miền.
3. Dùng hai biểu diễn cho cùng ngày và thử một ngày không tồn tại.

[Mã Java](examples/solutions/Lesson078.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson078.java` từ thư mục gốc.

### 79. Tiến hóa hợp đồng

Đổi mặc định, nullability hoặc quy tắc trạng thái có thể phá client dù mã vẫn biên dịch.

**Thực hành.** Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

**Lời giải Java từng bước.**

1. Chốt fixture request cũ chứa ID và cách phản hồi cũ.
2. Đọc thêm trường tùy chọn với mặc định tương thích.
3. Kiểm tra request cũ, request mới có mặc định và request chủ động thay đổi tùy chọn.

[Mã Java](examples/solutions/Lesson079.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson079.java` từ thư mục gốc.

### 80. Refactor một lớp ôm nhiều việc

Chốt hành vi trước, tách từng nhóm công việc, rồi đo lại bằng cùng phép đo.

**Thực hành.** Dùng [dự án đặt hàng](05-du-an-dat-hang.md) để thử thêm adapter hoặc policy. Ghi trước và sau số phép gọi I/O cần cho test tính tiền. [Bài tham khảo 80](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/80-capstone-refactor)

**Lời giải Java từng bước.**

1. Ghi lại kết quả của lớp ôm tính giá, lưu đơn và thông báo.
2. Tách `price()` thành phép tính thuần rồi giữ orchestration trong dịch vụ.
3. Chạy lại checkout và dùng bộ đếm để so I/O của riêng phép tính trước và sau.

[Mã Java](examples/solutions/Lesson080.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson080.java` từ thư mục gốc.
