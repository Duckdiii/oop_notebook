# Refactoring, SOLID và mẫu thiết kế

Giữ nguyên hành vi quan sát được bằng test mô tả hệ thống hiện tại. Chọn một lý do thay đổi cụ thể, như thêm kênh gửi, rồi đo số nơi phải sửa hoặc số lần test phải gọi I/O. [Danh mục của Fowler](https://refactoring.com/catalog/), [bài giảng MIT](../materials/02-mit-design-patterns.pdf) và [mã nguồn các pattern Java](../materials/03-java-design-patterns-examples.zip) có ví dụ đọc kèm.

SOLID gồm Single Responsibility (một nhóm lý do thay đổi), Open/Closed (mở rộng tại điểm biến thiên đã biết), Liskov Substitution (giữ hợp đồng của kiểu cha), Interface Segregation (giao diện sát nhu cầu caller) và Dependency Inversion (quy tắc cấp cao phụ thuộc hợp đồng do nó cần). Composition phù hợp khi các vai trò thay đổi độc lập. Những lựa chọn này nên được kiểm bằng thay đổi cụ thể.

## Trách nhiệm, gắn kết và hành vi

### 56. Single Responsibility

Xác định ai yêu cầu thay đổi và dữ liệu nào đổi cùng nhau. Thuế, định dạng và gửi hóa đơn thường có lịch thay đổi riêng.

**Thực hành.** Tách cách trình bày khỏi tính tiền. Dùng cùng test tổng trước và sau thay đổi. [Bài tham khảo 56](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/56-single-responsibility)

### 57. Extract Collaborator

Giữ chữ ký cũ, chuyển một phần việc có tên miền rõ sang cộng tác viên. Lớp cũ có thể làm điểm chuyển tiếp trong lúc di chuyển caller.

**Thực hành.** Tách bộ tạo mã khỏi dịch vụ đặt vé. Snapshot kết quả trả về phải giữ nguyên. [Bài tham khảo 57](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/57-extract-collaborator)

### 58. Cohesion

Dùng bảng phương thức và trường để phát hiện cụm công việc. Cụm dùng chung dữ liệu có thể cần ở cùng nhau vì cùng bảo vệ bất biến.

**Thực hành.** Vẽ nhóm thao tác tính giá và gửi thông báo. Giải thích một trường dùng chung thật sự có lý do gì. [Bài tham khảo 58](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/58-cohesion)

### 59. Command–Query Separation

Query đọc dữ liệu, command thay đổi dữ liệu. Một command có thể trả kết quả của chính thao tác nếu hợp đồng cần.

**Thực hành.** Đọc giá trị hai lần và kiểm tra bộ đếm nghiệp vụ không đổi. Gọi command riêng rồi xác nhận thay đổi. [Bài tham khảo 59](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/59-command-query-separation)

### 60. Law of Demeter

Tránh phụ thuộc vào cấu trúc sâu của object khác. Đặt câu hỏi theo nghiệp vụ ở nơi biết dữ liệu phù hợp.

**Thực hành.** Thay chuỗi truy xuất địa chỉ bằng thao tác tính phí theo vùng. Kiểm tra thay đổi cách lưu địa chỉ không phải sửa caller. [Bài tham khảo 60](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/60-law-of-demeter)

## Các điểm mở rộng có kiểm soát

### 61. Open–Closed Principle

Tách điểm biến thiên lặp lại thành một hợp đồng. Nếu thay đổi chạm chính sách chung, chính hợp đồng vẫn có thể cần đổi.

**Thực hành.** Thêm loại phí thứ ba và đếm tệp cần sửa. Kiểm tra hai loại cũ giữ kết quả. [Bài tham khảo 61](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/61-open-closed)

### 62. Handler registry

Map khóa tới handler giúp nơi chọn hành vi không biết toàn bộ cài đặt. Lúc lắp ghép cần phát hiện khóa trùng và thiếu.

**Thực hành.** Đăng ký một loại báo cáo mới. Thử mã lạ và hai handler trùng mã. [Bài tham khảo 62](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/62-handler-registry)

### 63. Decorator

Decorator chuyển tiếp hợp đồng rồi bổ sung hành vi. Thứ tự ghép có thể đổi kết quả vì hai lớp thực hiện việc khác nhau.

**Thực hành.** Bọc lưu đệm và đo thời gian theo hai thứ tự. Kiểm tra lượt nào (cache hit hay cả cache miss) được đo trong mỗi cấu hình. [Bài tham khảo 63](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/63-decorator)

### 64. Null Object

Một triển khai trung tính hữu ích khi hành vi trống là hợp lệ. Dữ liệu bắt buộc bị thiếu cần được báo rõ.

**Thực hành.** Dùng logger trống trong test. Vẫn báo lỗi nếu thiếu phương thức giao hàng bắt buộc. [Bài tham khảo 64](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/64-null-object)

### 65. Factory Method

Trong mẫu GoF, lớp cha giao việc chọn kiểu sản phẩm cho hook mà subtype có thể cài đặt. Static factory có tên là một kỹ thuật khởi tạo riêng.

**Thực hành.** Viết một quy trình dùng cùng hợp đồng Document. Lớp con chọn trình đọc JSON hoặc CSV. [Bài tham khảo 65](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/65-factory-method)

## Phụ thuộc và kiểm thử

### 66. Dependency Inversion

Quy tắc nghiệp vụ định nghĩa cổng theo nhu cầu của nó. Adapter bên ngoài triển khai cổng đó.

**Thực hành.** Tách cổng gửi thông báo khỏi SDK. Biên dịch phần tính giá khi chưa có thư viện SDK. [Bài tham khảo 66](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/66-dependency-inversion)

### 67. Clock injection

Clock cung cấp thời điểm theo lịch. Đo khoảng chạy cần một nguồn thời gian đơn điệu như System.nanoTime.

**Thực hành.** Test ngày hết hạn bằng Clock.fixed. Đo thời lượng bằng hiệu hai lần gọi nanoTime. [Bài tham khảo 67](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/67-clock-injection)

### 68. In-memory fake

Fake thực thi một phiên bản nhỏ của hợp đồng, giúp test hành vi. Contract test chung phát hiện sai khác với adapter thật.

**Thực hành.** Dùng cùng kịch bản tạo trùng, tìm thiếu và cập nhật cho fake và adapter có lưu trữ. [Bài tham khảo 68](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/68-in-memory-fake)

### 69. Temporal coupling

Các lời gọi bắt buộc theo thứ tự nên được làm rõ trong API. Constructor hoặc factory có thể trả đối tượng đã sẵn sàng.

**Thực hành.** Thay chuỗi khởi tạo bằng constructor có đối số bắt buộc. Test yêu cầu thiếu cấu hình ngay lúc tạo. [Bài tham khảo 69](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/69-temporal-coupling)

### 70. Test seam

Chỗ nối kiểm thử cho phép thay thế I/O với thay đổi nhỏ. Characterization test lưu lại hành vi đang có trước khi refactor.

**Thực hành.** Bọc lời gọi xuất báo cáo bằng một interface và kiểm tra định dạng đầu ra trước, sau khi tách. [Bài tham khảo 70](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/70-test-seam)

## Vòng đời và ranh giới

### 71. Aggregate Root

Root quản lý thay đổi các đối tượng con và giữ bất biến của cả cụm. Snapshot giúp bên ngoài đọc mà vẫn giữ quyền kiểm soát tại root.

**Thực hành.** Thử thêm dòng vượt hạn mức. Danh sách và tổng tiền phải giữ nguyên. [Bài tham khảo 71](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/71-aggregate-root)

### 72. Builder cho cấu hình phức tạp

Builder phù hợp khi nhiều tùy chọn làm lời gọi constructor khó đọc. Phải kiểm tra các tổ hợp ở điểm tạo cuối.

**Thực hành.** Viết builder gói có lịch nhắc tùy chọn. Từ chối lịch nhắc sau ngày kết thúc. [Bài tham khảo 72](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/72-builder)

### 73. Bất biến và with-method

final cố định tham chiếu. Giá trị thực sự bất biến còn cần dữ liệu con bất biến hoặc sao chép khi đi qua biên.

**Thực hành.** Đổi địa chỉ bằng withAddress và kiểm tra bản cũ cùng danh sách con không bị sửa. [Bài tham khảo 73](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/73-immutable-with)

### 74. Vòng đời tài nguyên

Đóng tài nguyên cả khi thao tác chính ném lỗi. try-with-resources gắn trách nhiệm đóng với phạm vi sử dụng.

**Thực hành.** Dùng AutoCloseable giả ném lỗi trong quá trình xử lý. Kiểm tra close được gọi đúng một lần. [Bài tham khảo 74](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/74-resource-lifecycle)

### 75. Khóa băm và giá trị thay đổi

Thay đổi trường dùng cho hashCode khi object đã ở trong HashMap có thể làm lookup thất bại.

**Thực hành.** Tái hiện với khóa mutable rồi chuyển sang khóa bất biến. Kiểm tra lookup và remove hoạt động. [Bài tham khảo 75](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/75-hash-key-mutation)

## Lỗi ở biên và refactor ứng dụng

### 76. Fail fast và đầu vào tương thích

Từ chối sớm khi thiếu dữ liệu bắt buộc. Với hợp đồng phiên bản có mở rộng, client có thể bỏ qua trường tùy chọn chưa biết.

**Thực hành.** Đọc DTO có trường mới thành công. Vẫn từ chối bản ghi thiếu mã hoặc sai kiểu. [Bài tham khảo 76](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/76-fail-fast)

### 77. Result và exception

Result có kiểu phù hợp với kết quả nghiệp vụ thường gặp. Exception truyền lỗi kỹ thuật bất thường tới tầng có cách phục hồi.

**Thực hành.** Phân biệt hết chỗ với mất kết nối. Kiểm tra client thấy hai kết quả khác nhau. [Bài tham khảo 77](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/77-result-vs-exception)

### 78. Ánh xạ DTO

Adapter dịch dữ liệu của đối tác sang kiểu của miền. Miền có thể dùng mã lỗi và kiểu ngày độc lập.

**Thực hành.** Ánh xạ hai phiên bản định dạng ngày. Cùng dữ liệu hợp lệ tạo cùng giá trị miền. [Bài tham khảo 78](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/78-dto-mapping)

### 79. Tiến hóa hợp đồng

Đổi mặc định, nullability hoặc quy tắc trạng thái có thể phá client dù mã vẫn biên dịch.

**Thực hành.** Dùng fixture request cũ và mới. Kiểm tra thêm một trường tùy chọn giữ nguyên kết quả client cũ. [Bài tham khảo 79](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/79-contract-evolution)

### 80. Refactor một lớp ôm nhiều việc

Chốt hành vi trước, tách từng nhóm công việc, rồi đo lại bằng cùng phép đo.

**Thực hành.** Dùng [dự án đặt hàng](05-du-an-dat-hang.md) để thử thêm adapter hoặc policy. Ghi trước và sau số phép gọi I/O cần cho test tính tiền. [Bài tham khảo 80](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/80-capstone-refactor)
