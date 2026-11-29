# Nền tảng OOP

Dùng Java 17 trở lên. Mỗi bài có một khái niệm, một bài thực hành và hành vi mong đợi. [Think Java](../materials/01-think-java-2e.pdf) có các ví dụ nhỏ. [Javanotes](../materials/01-javanotes-9-java-17.pdf) chương 5 giải thích đối tượng và lớp. Để đối chiếu với Python, đọc chương 15–18 của [Think Python](../materials/01-think-python-2e.pdf).

Trong Java, gán `Counter b = a` cho hai biến cùng trỏ tới một đối tượng. Hai lần gọi `new Counter()` tạo hai đối tượng có trạng thái riêng.

```java
final class Counter {
    private int value;

    void increment() {
        value++;
    }

    int value() {
        return value;
    }
}
```

Tạo hai Counter, tăng một cái rồi đọc cả hai. Kết quả lần lượt là 1 và 0.

## Lớp, đối tượng và phương thức

### 01. Lớp và đối tượng

Lớp định nghĩa dữ liệu và hành vi. Hai đối tượng hình chữ nhật giữ kích thước riêng và dùng chung cách tính diện tích.

**Thực hành.** Tạo hình 2 × 3 và 3 × 4. Kiểm tra diện tích 6 và 12. Thử tạo một hình có cạnh bằng 0. [Bài tham khảo 01](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/01-rectangle)

**Lời giải Java từng bước.**

1. Đặt hai cạnh trong mỗi `Rectangle` và kiểm tra chúng ngay khi tạo.
2. Tính diện tích bằng tích hai cạnh trong `area()`.
3. Tạo hai hình riêng và thử cạnh 0 để kiểm tra bất biến.

[Mã Java](examples/solutions/Lesson001.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson001.java` từ thư mục gốc.

### 02. Constructor và bất biến

Constructor thiết lập bất biến, tức điều kiện mỗi đối tượng hợp lệ luôn thỏa.

**Thực hành.** Viết hồ sơ có mã và điểm trong khoảng 0–10. Chấp nhận hai đầu mút, từ chối điểm ngoài khoảng và mã rỗng. [Bài tham khảo 02](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/02-student-record)

**Lời giải Java từng bước.**

1. Gom mã và điểm vào `Student`.
2. Từ chối mã trống và điểm ngoài đoạn đóng 0–10 trong constructor.
3. Kiểm tra hai đầu mút, điểm vượt giới hạn và mã trắng.

[Mã Java](examples/solutions/Lesson002.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson002.java` từ thư mục gốc.

### 03. Giá trị tính từ dữ liệu gốc

Tính diện tích theo bán kính giúp tránh lưu một trường có thể lệch khi bán kính thay đổi.

**Thực hành.** Dùng Math.PI để tính diện tích. So với kết quả chuẩn bằng sai số và từ chối bán kính vô hạn hoặc không dương. [Bài tham khảo 03](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/03-circle)

**Lời giải Java từng bước.**

1. Lưu bán kính hữu hạn và dương trong `Circle`.
2. Tính diện tích trực tiếp từ bán kính bằng `Math.PI`.
3. Dùng sai số khi so kết quả và thử giá trị không hợp lệ.

[Mã Java](examples/solutions/Lesson003.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson003.java` từ thư mục gốc.

### 04. Đóng gói trạng thái

Trường private giới hạn việc sửa trạng thái vào các hành động đã công bố.

**Thực hành.** Viết bộ đếm có tăng và reset. Hai bộ đếm hoạt động độc lập và reset đưa số đếm về 0. [Bài tham khảo 04](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/04-counter)

**Lời giải Java từng bước.**

1. Giữ `value` riêng tư và công bố `increment`, `reset`, `value`.
2. Tạo hai instance để kiểm tra trạng thái riêng của mỗi bộ đếm.
3. Đặt lại bộ đếm đã tăng và kiểm tra về 0.

[Mã Java](examples/solutions/Lesson004.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson004.java` từ thư mục gốc.

### 05. Phương thức và dữ liệu của instance

Một phương thức có thể trả về lời chào cấu thành từ tên. Phần gọi quyết định hiển thị ở đâu.

**Thực hành.** Tạo hai người và kiểm tra hai lời chào mà không cần đọc console. [Bài tham khảo 05](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/05-person-greeting)

**Lời giải Java từng bước.**

1. Lưu tên trên từng instance `Person`.
2. Trả lời chào dưới dạng chuỗi để người gọi tùy chọn cách hiển thị.
3. So hai chuỗi trả về từ hai instance.

[Mã Java](examples/solutions/Lesson005.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson005.java` từ thư mục gốc.

## Bất biến và mô hình giá trị

### 06. Hành động bảo vệ số dư

Kiểm tra số tiền và hạn mức trước khi cập nhật đảm bảo lần rút bị từ chối giữ nguyên số dư.

**Thực hành.** Nạp 100, rút 40, thử rút tiếp 70 và thử nạp 0. Số dư cuối là 60. [Bài tham khảo 06](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/06-bank-account)

**Lời giải Java từng bước.**

1. Chỉ cho phép đổi số dư qua `deposit` và `withdraw`.
2. Kiểm tra số tiền và hạn mức trước khi trừ.
3. Kiểm tra hai lệnh lỗi giữ số dư ở 60.

[Mã Java](examples/solutions/Lesson006.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson006.java` từ thư mục gốc.

### 07. Đối tượng bất biến

Phép dịch chuyển có thể trả về điểm mới. Các nơi đang giữ điểm cũ vẫn thấy cùng tọa độ.

**Thực hành.** Dịch (2, 3) thêm (−1, 4). Điểm gốc giữ nguyên, điểm mới là (1, 7). [Bài tham khảo 07](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/07-point)

**Lời giải Java từng bước.**

1. Giữ tọa độ trong một `record` bất biến.
2. Tạo điểm mới từ tọa độ cũ và độ dịch.
3. Kiểm tra đồng thời điểm gốc và điểm mới.

[Mã Java](examples/solutions/Lesson007.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson007.java` từ thư mục gốc.

### 08. Mã và dữ liệu mô tả

Các bản sao của cùng một đầu sách có thể cùng nhan đề nhưng có mã bản sao khác nhau.

**Thực hành.** Mượn một trong hai bản cùng đầu sách. Bản kia vẫn còn. [Bài tham khảo 08](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/08-book)

**Lời giải Java từng bước.**

1. Tách mã đầu sách và mã từng bản vật lý.
2. Lưu tình trạng mượn trên từng bản sách.
3. Mượn bản thứ nhất rồi kiểm tra bản thứ hai vẫn có thể mượn.

[Mã Java](examples/solutions/Lesson008.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson008.java` từ thư mục gốc.

### 09. Giá trị và tham chiếu

Trong Java, == so tham chiếu object. equals mô tả bình đẳng theo miền và hashCode phải tương thích.

**Thực hành.** Tạo hai khoản VND bằng nhau từ hai lần tạo riêng. Hai tham chiếu khác nhau và HashSet chỉ giữ một giá trị. [Bài tham khảo 09](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/09-money)

**Lời giải Java từng bước.**

1. Biểu diễn tiền bằng `record Money` chứa số tiền và đơn vị.
2. Dùng `==` để so tham chiếu và `equals` để so các thành phần.
3. Dùng `HashSet` để xác nhận hai giá trị bằng nhau chỉ xuất hiện một lần.

[Mã Java](examples/solutions/Lesson009.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson009.java` từ thư mục gốc.

### 10. Trạng thái và thời điểm

Truyền thời điểm vào thao tác giúp kiểm tra quy tắc hết hạn ngay tại ranh giới.

**Thực hành.** Chọn quy tắc hết hạn tại đúng mốc. Kiểm tra ngay trước, ngay tại và ngay sau mốc. [Bài tham khảo 10](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/10-ticket)

**Lời giải Java từng bước.**

1. Giữ thời điểm hết hạn bằng `Instant`.
2. Dùng `now.isBefore(expiresAt)` làm điều kiện còn hiệu lực.
3. Kiểm tra ngay trước, đúng mốc và ngay sau mốc.

[Mã Java](examples/solutions/Lesson010.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson010.java` từ thư mục gốc.

## Quan hệ và tập hợp

### 11. Composition và ủy quyền

Xe chứa động cơ và giao hành vi khởi động cho động cơ. Mỗi thành phần giữ trạng thái riêng.

**Thực hành.** Dùng động cơ giả đếm lời gọi. Khởi động xe một lần phải chuyển đúng một lời gọi. [Bài tham khảo 11](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/11-car-engine)

**Lời giải Java từng bước.**

1. Để `Car` giữ một tham chiếu `Engine`.
2. Chuyển tiếp thao tác `start()` sang động cơ đã nhận.
3. Lắp động cơ đếm lời gọi rồi xác nhận xe chuyển đúng một lần.

[Mã Java](examples/solutions/Lesson011.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson011.java` từ thư mục gốc.

### 12. Đối tượng sở hữu tập hợp

Lớp học quản lý thành viên bằng hành động thêm hoặc bỏ để bảo vệ sĩ số và tính duy nhất.

**Thực hành.** Thêm cùng mã hai lần. Kiểm tra số thành viên và thử thêm khi đủ chỗ. [Bài tham khảo 12](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/12-classroom)

**Lời giải Java từng bước.**

1. Dùng `Set` để giữ mã học viên duy nhất.
2. Kiểm tra trùng mã trước khi kiểm tra chỗ trống.
3. Thử nhập trùng rồi thêm mã mới khi lớp đã đầy.

[Mã Java](examples/solutions/Lesson012.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson012.java` từ thư mục gốc.

### 13. Static factory có tên

fromCelsius và fromFahrenheit làm đơn vị rõ ở chỗ gọi. Cả hai có thể dùng cùng biểu diễn nội bộ.

**Thực hành.** Kiểm tra 0 °C tương ứng 32 °F và −40 bằng nhau ở hai thang. [Bài tham khảo 13](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/13-temperature)

**Lời giải Java từng bước.**

1. Chọn Celsius làm biểu diễn nội bộ.
2. Tạo hai factory có tên nêu đơn vị đầu vào, với công thức `(F - 32) * 5 / 9`.
3. So hai cặp mốc 0/32 và −40/−40.

[Mã Java](examples/solutions/Lesson013.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson013.java` từ thư mục gốc.

### 14. Tổng hợp đối tượng con

Hóa đơn tính trên dòng hàng. Kiểm tra số lượng và đơn vị tiền trước khi tổng hợp.

**Thực hành.** Tạo hai dòng có thành tiền 30 và 40. Tổng là 70. Dòng có số lượng âm bị từ chối. [Bài tham khảo 14](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/14-invoice)

**Lời giải Java từng bước.**

1. Tạo `Line` tự xác thực số lượng và tính thành tiền.
2. Chụp danh sách tại biên `Invoice` rồi cộng tiền từng dòng.
3. Kiểm tra tổng của hai dòng và từ chối số lượng âm.

[Mã Java](examples/solutions/Lesson014.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson014.java` từ thư mục gốc.

### 15. Enum và chuyển trạng thái

Enum giới hạn danh sách trạng thái. Hành động nghiệp vụ giới hạn đường chuyển giữa chúng.

**Thực hành.** Xác nhận đơn nháp thành công. Xác nhận đơn đã hủy bị từ chối và vẫn giữ trạng thái cũ. [Bài tham khảo 15](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/15-order-status)

**Lời giải Java từng bước.**

1. Khai báo enum chứa ba trạng thái của ví dụ.
2. Buộc xác nhận và hủy đi qua `requireDraft()` trước khi cập nhật.
3. Thử xác nhận đơn đã hủy và kiểm tra trạng thái vẫn là `CANCELLED`.

[Mã Java](examples/solutions/Lesson015.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson015.java` từ thư mục gốc.

### 16. Biểu diễn chuẩn

Rút gọn phân số và chuẩn hóa dấu khi tạo giúp phép so sánh theo giá trị đơn giản.

**Thực hành.** Kiểm tra 2/4 bằng 1/2, mẫu âm dồn dấu về tử và mẫu bằng 0 bị từ chối. [Bài tham khảo 16](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/16-fraction)

**Lời giải Java từng bước.**

1. Từ chối mẫu 0 tại constructor.
2. Dùng ước chung lớn nhất của tử và mẫu rồi chuyển dấu xuống quy tắc mẫu dương.
3. So `2/4`, `1/2` và `-2/-4`, sau đó thử mẫu 0.

[Mã Java](examples/solutions/Lesson016.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson016.java` từ thư mục gốc.

### 17. Snapshot danh sách

Snapshot cắt liên kết với danh sách mutable tại biên. Các phần tử mutable cũng cần được xem xét.

**Thực hành.** Thử sửa danh sách gốc và bản trả về của playlist. Kiểm tra playlist giữ nguyên nội dung. [Bài tham khảo 17](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/17-playlist)

**Lời giải Java từng bước.**

1. Sao chép danh sách bài hát bằng `List.copyOf` ở constructor.
2. Trả danh sách đã sao chép qua accessor của record.
3. Sửa danh sách gốc và thử ghi vào snapshot để xác nhận cả hai biên.

[Mã Java](examples/solutions/Lesson017.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson017.java` từ thư mục gốc.

### 18. Tùy chọn và chi phí

Tách việc xác thực lựa chọn khỏi việc cộng thành tiền giúp quy tắc dễ kiểm thử.

**Thực hành.** Tạo pizza cỡ trung với hai topping. Tính tổng rồi thử lặp một topping khi mỗi loại chỉ được thêm một lần. [Bài tham khảo 18](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/18-pizza-order)

**Lời giải Java từng bước.**

1. Gán giá cho từng cỡ và topping bằng enum.
2. Từ chối topping lặp khi tạo, sau đó cộng giá cơ sở và giá từng lựa chọn.
3. Kiểm tra pizza trung giá 100 với topping 20 và 30 có tổng 150.

[Mã Java](examples/solutions/Lesson018.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson018.java` từ thư mục gốc.

### 19. Association và sở hữu

Nhân viên có thể đổi phòng ban. Một thao tác quản lý quan hệ giúp hai phía nhất quán.

**Thực hành.** Chuyển nhân viên A sang phòng B. Phòng cũ mất một thành viên, phòng mới có đúng một bản ghi A. [Bài tham khảo 19](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/19-employee-department)

**Lời giải Java từng bước.**

1. Để danh bạ sở hữu ánh xạ mỗi nhân viên sang một phòng.
2. Cập nhật phòng bằng một thao tác thay thế; truy vấn thành viên từ cùng ánh xạ.
3. Chuyển A sang phòng mới và kiểm tra cả hai kết quả truy vấn.

[Mã Java](examples/solutions/Lesson019.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson019.java` từ thư mục gốc.

### 20. Giỏ hàng và khóa gộp

SKU có thể làm khóa gộp dòng. Cùng SKU khác giá cần quy tắc rõ để tổng tiền xác định.

**Thực hành.** Thêm hai lần cùng SKU, kiểm tra số lượng. Thử cùng SKU khác giá và kiểm tra cách xử lý đã chọn. [Bài tham khảo 20](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/20-shopping-cart)

**Lời giải Java từng bước.**

1. Lưu một `Line` cho mỗi SKU trong map.
2. Khi mã lặp, chỉ cộng số lượng nếu giá đơn vị giống nhau.
3. Thử giá khác và kiểm tra dòng cũ giữ nguyên.

[Mã Java](examples/solutions/Lesson020.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson020.java` từ thư mục gốc.

## Mô hình và cách khởi tạo

### 21. Địa chỉ như một giá trị

Địa chỉ giao của đơn thường là snapshot. Khi hồ sơ thay đổi, đơn cũ cần giữ dữ liệu tại lúc đặt.

**Thực hành.** Đặt đơn, đổi địa chỉ hồ sơ và kiểm tra đơn vẫn giữ địa chỉ trước đó. [Bài tham khảo 21](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/21-customer-address)

**Lời giải Java từng bước.**

1. Biểu diễn địa chỉ bằng một giá trị bất biến.
2. Khi tạo đơn, lưu địa chỉ hiện tại của hồ sơ.
3. Đổi địa chỉ trên hồ sơ và kiểm tra địa chỉ trên đơn cũ.

[Mã Java](examples/solutions/Lesson021.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson021.java` từ thư mục gốc.

### 22. Comparator và tiêu chí hòa

Thứ tự phụ giúp xếp hạng tất định khi điểm bằng nhau.

**Thực hành.** Sắp điểm giảm dần rồi mã tăng dần. Đảo input và kiểm tra thứ tự không đổi. [Bài tham khảo 22](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/22-leaderboard)

**Lời giải Java từng bước.**

1. Tạo comparator xếp theo điểm giảm dần.
2. Nối quy tắc phụ theo mã tăng dần bằng `thenComparing`.
3. Chạy với cùng học viên theo hai thứ tự đầu vào.

[Mã Java](examples/solutions/Lesson022.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson022.java` từ thư mục gốc.

### 23. Hàm static

Biến đổi thuần có thể là phương thức static. Đối tượng có ích nếu các lời gọi cần cấu hình dùng chung.

**Thực hành.** Chuẩn hóa khoảng trắng. Kiểm tra chuỗi rỗng và việc áp dụng hai lần. [Bài tham khảo 23](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/23-text-utils)

**Lời giải Java từng bước.**

1. Định nghĩa thao tác thuần chuẩn hóa khoảng trắng bằng hàm `static`.
2. Thay mỗi dãy khoảng trắng thành một dấu cách rồi bỏ khoảng trắng hai đầu.
3. Kiểm tra chuỗi rỗng và tính ổn định khi chạy hai lần.

[Mã Java](examples/solutions/Lesson023.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson023.java` từ thư mục gốc.

### 24. Builder

Builder làm rõ các tùy chọn khi gọi. Bản kết quả chỉ được tạo sau khi đủ đầu vào bắt buộc.

**Thực hành.** Xây cấu hình có CPU và RAM bắt buộc. Thiếu CPU bị từ chối, sửa builder sau đó không đổi cấu hình đã tạo. [Bài tham khảo 24](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/24-computer-builder)

**Lời giải Java từng bước.**

1. Đưa các tùy chọn vào `Builder` qua phương thức có tên rõ nghĩa.
2. Dồn kiểm tra CPU và RAM vào constructor của `Computer` và gọi khi `build()`.
3. Đổi builder sau khi build và kiểm tra cấu hình cũ giữ nguyên.

[Mã Java](examples/solutions/Lesson024.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson024.java` từ thư mục gốc.

### 25. Registry

Một registry dùng chung các giá trị bất biến theo mã. Với tập mã đóng, dùng map cố định hoặc enum.

**Thực hành.** Tra VND hai lần, thử mã lạ và kiểm tra quy tắc chuẩn hóa mã. [Bài tham khảo 25](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/25-currency-registry)

**Lời giải Java từng bước.**

1. Dùng enum để cố định tập giá trị tiền tệ dùng chung.
2. Chuẩn hóa mã với `Locale.ROOT` trước khi tra.
3. Kiểm tra cùng mã trả cùng instance và mã ngoài danh sách bị từ chối.

[Mã Java](examples/solutions/Lesson025.java) · Chạy `java --source 17 docs/oop/examples/solutions/Lesson025.java` từ thư mục gốc.
