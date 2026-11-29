# 17. Snapshot danh sách

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Snapshot cắt liên kết với danh sách mutable tại biên. Các phần tử mutable cũng cần được xem xét.

## Mục tiêu học

Tạo snapshot danh sách và kiểm tra cả nguồn lẫn bản trả về không thể làm đổi playlist đã tạo.

## Lý thuyết

Snapshot chụp nội dung của cấu trúc danh sách tại một thời điểm. `List.copyOf` trả danh sách không sửa được và các thay đổi cấu trúc sau đó trên danh sách đầu vào không xuất hiện trên bản đã chụp.

Một view chỉ đọc có thể vẫn nhìn thấy phần tử được thêm vào danh sách gốc. Snapshot cắt mối liên hệ về cấu trúc. Phần tử bên trong vẫn là cùng tham chiếu, nên việc sao chép sâu phụ thuộc kiểu phần tử.

Tên bài hát là `String` bất biến nên sao cấu trúc đủ cho ví dụ. Khi phần tử là object còn sửa được, có thể chuyển từng phần tử thành snapshot bất biến. `List.copyOf` cũng từ chối phần tử null.

Đọc thêm. [Tài liệu List.copyOf của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/List.html#copyOf%28java.util.Collection%29)

## Tình huống thực tế

Một playlist được gửi cho thiết bị phát trong khi người dùng tiếp tục sửa danh sách gốc trên điện thoại.

## Thực hành

Thử sửa danh sách gốc và bản trả về của playlist. Kiểm tra playlist giữ nguyên nội dung. [Bài tham khảo 17](https://github.com/taovietducofficial/OOP-Beginner/tree/c371aa474e1800dcf0cb8b0f69c393d9f97b49f3/17-playlist)

## Lời giải Java từng bước

1. Sao chép danh sách bài hát bằng `List.copyOf` ở constructor.
2. Trả danh sách đã sao chép qua accessor của record.
3. Sửa danh sách gốc và thử ghi vào snapshot để xác nhận cả hai biên.

[Mã Java](vi-du-java/Lesson017.java) · Chạy `java --source 17 docs/oop/01-nen-tang/03-quan-he-va-tap-hop/vi-du-java/Lesson017.java` từ thư mục gốc.

## Lỗi thường gặp

Collections.unmodifiableList chỉ tạo lớp bọc quanh danh sách có thể đổi. Dùng List.copyOf tại biên và xem xét sao chép phần tử nếu chúng mutable.

---

[Bài trước · 16. Biểu diễn chuẩn](16-bieu-dien-chuan.md) · [Bài tiếp · 18. Tùy chọn và chi phí](18-tuy-chon-va-chi-phi.md)
