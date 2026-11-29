# 58. Cohesion

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Dùng bảng phương thức và trường để phát hiện cụm công việc. Cụm dùng chung dữ liệu có thể cần ở cùng nhau vì cùng bảo vệ bất biến.

## Mục tiêu học

Lập bảng phương thức–trường và dùng kết nối bắc cầu để nhận ra các cụm trách nhiệm.

## Lý thuyết

Cohesion đo mức các phần của một lớp cùng phục vụ một mục đích. Một cách khảo sát là lập quan hệ giữa phương thức và những trường nó sử dụng. Hai phương thức có trường chung tạo cạnh trong đồ thị.

Tìm các thành phần liên thông, kể cả đường nối bắc cầu. Nếu A dùng chung trường với B và B dùng chung trường với C, cả ba thuộc cùng cụm dù A và C không có trường chung. Ví dụ dùng duyệt đồ thị để đếm cụm.

Đồ thị là dấu hiệu để xem xét, không tự quyết định ranh giới. Logger dùng bởi mọi phương thức có thể nối những trách nhiệm vốn rời nhau. Ngược lại, một quy tắc nghiệp vụ có thể liên kết hai nhóm dù chúng đọc các field khác nhau.

### Cơ chế và hợp đồng

Đồ thị phương thức–trường giúp nhìn ra các phần không chia sẻ trạng thái. Mô hình chiếu mỗi phương thức thành nút và nối nếu có trường chung. Tìm thành phần liên thông bao gồm các đường bắc cầu. Với cách kiểm mọi cặp như ví dụ, số cặp tăng theo bình phương số phương thức.

### Đối chiếu thiết kế

Cần ghi cách khảo sát. Nếu tính trường logger hay tên cấu hình chung, chúng có thể làm mọi nút liên thông giả. Nếu không tính trường được truy cập qua helper, có thể tách giả các phần vốn cùng trách nhiệm. Dùng số cụm để chọn nơi đọc sâu, rồi kiểm bằng lý do thay đổi và bất biến.

### Tự kiểm lý thuyết

**Câu hỏi.** A dùng giá, B dùng giá và thuế, C dùng thuế. Có bao nhiêu cụm?

**Đáp án.** Một cụm. A nối C qua B dù A và C không có trường chung.

## Tình huống thực tế

Một lớp quản lý đơn chứa cả phí và thông tin gửi thông báo. Nhóm phát triển muốn biết phần nào có thể tách trước khi đổi chức năng.

## Thực hành

Vẽ nhóm thao tác tính giá và gửi thông báo. Giải thích một trường dùng chung thật sự có lý do gì. [Bài tham khảo 58](https://github.com/taovietducofficial/OOP-Junior/tree/bdd0e9bf45989eb0abc7ebeecddaae0fa2d38ff3/58-cohesion)

## Lời giải Java từng bước

1. Lập bảng trường mà mỗi phương thức sử dụng.
2. Nối phương thức nếu chúng chia sẻ một trường, kể cả nối bắc cầu.
3. Kiểm tra tính giá và gửi thông báo tách thành hai cụm.

[Mã Java](vi-du-java/Lesson058.java) · Chạy `java --source 17 docs/oop/03-refactoring-va-patterns/01-trach-nhiem-va-gan-ket/vi-du-java/Lesson058.java` từ thư mục gốc.

## Lỗi thường gặp

Đếm mỗi cặp phương thức chia sẻ trường như một cụm riêng sẽ bỏ qua nối bắc cầu. Tìm thành phần liên thông rồi dùng ngữ nghĩa miền để quyết định.

---

[Bài trước · 57. Extract Collaborator](57-extract-collaborator.md) · [Bài tiếp · 59. Command–Query Separation](59-commandquery-separation.md)
