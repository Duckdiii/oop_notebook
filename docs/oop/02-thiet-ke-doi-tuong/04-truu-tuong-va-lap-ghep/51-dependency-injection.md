# 51. Dependency injection

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Cùng một thời điểm có thể thuộc hai ngày lịch khác nhau tùy múi giờ.

## Ví dụ từng bước

1. **Bắt đầu.** Cố định đồng hồ ở 20:00 UTC ngày 1/1.
2. **Xử lý.** Đưa Clock UTC hoặc Clock UTC+7 vào OrderCreator. Mỗi đồng hồ cho phép tính ngày theo múi giờ của nó.
3. **Kết quả.** Đơn theo UTC được ghi ngày 1/1. Đơn theo UTC+7 được ghi ngày 2/1.

**Hiểu theo cách này.** Tiêm phụ thuộc là đưa thứ đối tượng cần từ bên ngoài vào. Ta có thể chọn đồng hồ khác mà không sửa cách tạo đơn.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Cùng mốc 20:00 UTC"] --> B["Đọc theo UTC hoặc UTC+7"]
    B --> C["Ngày 1/1 hoặc 2/1"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    C ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tiêm Clock và bộ cấp mã, rồi kiểm cùng một instant cho ra ngày khác nhau ở hai múi giờ.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Hai máy có thể cùng chỉ một thời điểm mà lịch vẫn khác ngày. **Dependency injection**, hay tiêm phụ thuộc, nghĩa là đưa thứ cần dùng vào constructor hoặc tham số thay vì bắt đối tượng tự đi tìm.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ lấy cùng 20:00 UTC ngày 1/1. Clock UTC đọc ngày 1/1, Clock UTC+7 đọc 03:00 ngày 2/1. OrderCreator dùng đồng hồ nhận vào để tính ngày, và dùng bộ cấp mã được truyền vào.

### Khi áp dụng

Clock chứa nguồn thời gian và múi giờ. Test dùng `Clock.fixed` để mốc không thay theo giờ chạy. Gọi `LocalDate.now()` theo mặc định của máy có thể làm ngày đổi khi triển khai sang máy ở múi khác.

Tạo đúng bộ ghép ở nơi dựng ứng dụng, nhân lúc đó chọn đồng hồ và bộ cấp mã cho môi trường. Không cần Spring để tiêm. Constructor giúp caller thấy các phụ thuộc bắt buộc ngay từ cách tạo.

### Tự kiểm lý thuyết

**Câu hỏi.** Có thể kiểm mốc đổi ngày bằng cách chạy test vào ban đêm không?

**Đáp án.** Không cần chờ. Đặt Clock ở instant muốn thử và chọn rõ múi giờ.

Đọc thêm. [Tài liệu Clock của Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/Clock.html)

## Tình huống thực tế

Một đơn đặt lúc 20:00 UTC được ghi nhận sang ngày hôm sau tại Việt Nam. Báo cáo theo ngày cần dùng múi giờ nghiệp vụ công bố.

## Thực hành

Tiêm Clock cố định và kiểm tra ngày trên đơn theo một múi giờ đã xác định. [Bài tham khảo 51](https://github.com/taovietducofficial/OOP-Student/tree/cde4a105d547e69723e09ff31e1bb613b4d203f1/51-dependency-injection)

## Lời giải Java từng bước

1. Nhận `Clock` và bộ sinh mã qua constructor.
2. Dùng timezone từ `Clock` khi xác định ngày đặt.
3. Tiêm hai clock cùng instant nhưng khác múi giờ để kiểm tra ngày khác.

[Mã Java](vi-du-java/Lesson051.java) · Chạy `java --source 17 docs/oop/02-thiet-ke-doi-tuong/04-truu-tuong-va-lap-ghep/vi-du-java/Lesson051.java` từ thư mục gốc.

## Lỗi thường gặp

Gọi LocalDate.now() ở bên trong use case lấy mặc định của máy chủ. Nhận Clock có zone đúng và test gần ranh giới ngày bằng Clock.fixed.

---

[Bài trước · 50. Repository interface](50-repository-interface.md) · [Bài tiếp · 52. Interface Segregation](52-interface-segregation.md)
