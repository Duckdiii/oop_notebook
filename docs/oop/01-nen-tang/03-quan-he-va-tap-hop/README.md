# Quan hệ và tập hợp

[Lộ trình](../../README.md) / [Nền tảng OOP](../README.md) · Bài 11–20

## 11. Composition và ủy quyền

Xe chứa động cơ và giao hành vi khởi động cho động cơ. Mỗi thành phần giữ trạng thái riêng.

**Thực hành.** Dùng động cơ giả đếm lời gọi. Khởi động xe một lần phải chuyển đúng một lời gọi. [Bài tham khảo 11](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/11-car-engine)

**Lời giải Java từng bước.**

1. Để `Car` giữ một tham chiếu `Engine`.
2. Chuyển tiếp thao tác `start()` sang động cơ đã nhận.
3. Lắp động cơ đếm lời gọi rồi xác nhận xe chuyển đúng một lần.

[Mã Java](vi-du-java/Lesson011.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson011.java` từ thư mục gốc.

## 12. Đối tượng sở hữu tập hợp

Lớp học quản lý thành viên bằng hành động thêm hoặc bỏ để bảo vệ sĩ số và tính duy nhất.

**Thực hành.** Thêm cùng mã hai lần. Kiểm tra số thành viên và thử thêm khi đủ chỗ. [Bài tham khảo 12](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/12-classroom)

**Lời giải Java từng bước.**

1. Dùng `Set` để giữ mã học viên duy nhất.
2. Kiểm tra trùng mã trước khi kiểm tra chỗ trống.
3. Thử nhập trùng rồi thêm mã mới khi lớp đã đầy.

[Mã Java](vi-du-java/Lesson012.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson012.java` từ thư mục gốc.

## 13. Static factory có tên

fromCelsius và fromFahrenheit làm đơn vị rõ ở chỗ gọi. Cả hai có thể dùng cùng biểu diễn nội bộ.

**Thực hành.** Kiểm tra 0 °C tương ứng 32 °F và −40 bằng nhau ở hai thang. [Bài tham khảo 13](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/13-temperature)

**Lời giải Java từng bước.**

1. Chọn Celsius làm biểu diễn nội bộ.
2. Tạo hai factory có tên nêu đơn vị đầu vào, với công thức `(F - 32) * 5 / 9`.
3. So hai cặp mốc 0/32 và −40/−40.

[Mã Java](vi-du-java/Lesson013.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson013.java` từ thư mục gốc.

## 14. Tổng hợp đối tượng con

Hóa đơn tính trên dòng hàng. Kiểm tra số lượng và đơn vị tiền trước khi tổng hợp.

**Thực hành.** Tạo hai dòng có thành tiền 30 và 40. Tổng là 70. Dòng có số lượng âm bị từ chối. [Bài tham khảo 14](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/14-invoice)

**Lời giải Java từng bước.**

1. Tạo `Line` tự xác thực số lượng và tính thành tiền.
2. Chụp danh sách tại biên `Invoice` rồi cộng tiền từng dòng.
3. Kiểm tra tổng của hai dòng và từ chối số lượng âm.

[Mã Java](vi-du-java/Lesson014.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson014.java` từ thư mục gốc.

## 15. Enum và chuyển trạng thái

Enum giới hạn danh sách trạng thái. Hành động nghiệp vụ giới hạn đường chuyển giữa chúng.

**Thực hành.** Xác nhận đơn nháp thành công. Xác nhận đơn đã hủy bị từ chối và vẫn giữ trạng thái cũ. [Bài tham khảo 15](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/15-order-status)

**Lời giải Java từng bước.**

1. Khai báo enum chứa ba trạng thái của ví dụ.
2. Buộc xác nhận và hủy đi qua `requireDraft()` trước khi cập nhật.
3. Thử xác nhận đơn đã hủy và kiểm tra trạng thái vẫn là `CANCELLED`.

[Mã Java](vi-du-java/Lesson015.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson015.java` từ thư mục gốc.

## 16. Biểu diễn chuẩn

Rút gọn phân số và chuẩn hóa dấu khi tạo giúp phép so sánh theo giá trị đơn giản.

**Thực hành.** Kiểm tra 2/4 bằng 1/2, mẫu âm dồn dấu về tử và mẫu bằng 0 bị từ chối. [Bài tham khảo 16](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/16-fraction)

**Lời giải Java từng bước.**

1. Từ chối mẫu 0 tại constructor.
2. Dùng ước chung lớn nhất của tử và mẫu rồi chuyển dấu xuống quy tắc mẫu dương.
3. So `2/4`, `1/2` và `-2/-4`, sau đó thử mẫu 0.

[Mã Java](vi-du-java/Lesson016.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson016.java` từ thư mục gốc.

## 17. Snapshot danh sách

Snapshot cắt liên kết với danh sách mutable tại biên. Các phần tử mutable cũng cần được xem xét.

**Thực hành.** Thử sửa danh sách gốc và bản trả về của playlist. Kiểm tra playlist giữ nguyên nội dung. [Bài tham khảo 17](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/17-playlist)

**Lời giải Java từng bước.**

1. Sao chép danh sách bài hát bằng `List.copyOf` ở constructor.
2. Trả danh sách đã sao chép qua accessor của record.
3. Sửa danh sách gốc và thử ghi vào snapshot để xác nhận cả hai biên.

[Mã Java](vi-du-java/Lesson017.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson017.java` từ thư mục gốc.

## 18. Tùy chọn và chi phí

Tách việc xác thực lựa chọn khỏi việc cộng thành tiền giúp quy tắc dễ kiểm thử.

**Thực hành.** Tạo pizza cỡ trung với hai topping. Tính tổng rồi thử lặp một topping khi mỗi loại chỉ được thêm một lần. [Bài tham khảo 18](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/18-pizza-order)

**Lời giải Java từng bước.**

1. Gán giá cho từng cỡ và topping bằng enum.
2. Từ chối topping lặp khi tạo, sau đó cộng giá cơ sở và giá từng lựa chọn.
3. Kiểm tra pizza trung giá 100 với topping 20 và 30 có tổng 150.

[Mã Java](vi-du-java/Lesson018.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson018.java` từ thư mục gốc.

## 19. Association và sở hữu

Nhân viên có thể đổi phòng ban. Một thao tác quản lý quan hệ giúp hai phía nhất quán.

**Thực hành.** Chuyển nhân viên A sang phòng B. Phòng cũ mất một thành viên, phòng mới có đúng một bản ghi A. [Bài tham khảo 19](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/19-employee-department)

**Lời giải Java từng bước.**

1. Để danh bạ sở hữu ánh xạ mỗi nhân viên sang một phòng.
2. Cập nhật phòng bằng một thao tác thay thế; truy vấn thành viên từ cùng ánh xạ.
3. Chuyển A sang phòng mới và kiểm tra cả hai kết quả truy vấn.

[Mã Java](vi-du-java/Lesson019.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson019.java` từ thư mục gốc.

## 20. Giỏ hàng và khóa gộp

SKU có thể làm khóa gộp dòng. Cùng SKU khác giá cần quy tắc rõ để tổng tiền xác định.

**Thực hành.** Thêm hai lần cùng SKU, kiểm tra số lượng. Thử cùng SKU khác giá và kiểm tra cách xử lý đã chọn. [Bài tham khảo 20](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/20-shopping-cart)

**Lời giải Java từng bước.**

1. Lưu một `Line` cho mỗi SKU trong map.
2. Khi mã lặp, chỉ cộng số lượng nếu giá đơn vị giống nhau.
3. Thử giá khác và kiểm tra dòng cũ giữ nguyên.

[Mã Java](vi-du-java/Lesson020.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson020.java` từ thư mục gốc.
