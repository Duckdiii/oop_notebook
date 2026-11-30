# 17. Snapshot danh sách

[Lộ trình OOP](../../README.md) / [Mục lục chủ đề](README.md)

Bạn xuất một playlist cho thiết bị phát rồi thêm nhạc trên điện thoại.

## Ví dụ từng bước

1. **Bắt đầu.** Danh sách gốc có bài Intro. Tạo playlist từ danh sách đó.
2. **Xử lý.** Playlist chụp lại danh sách ở lúc tạo. Sau đó thêm một bài khác vào danh sách nguồn.
3. **Kết quả.** Playlist vẫn chỉ có Intro. Thêm trực tiếp vào bản playlist trả ra cũng bị chặn.

**Hiểu theo cách này.** Snapshot là bản chụp tại một thời điểm. Sao danh sách chưa đồng nghĩa sao mọi đối tượng bên trong.

## Sơ đồ minh họa

```mermaid
flowchart TD
    A["Danh sách nguồn: Intro"]
    A --> P["Tạo Playlist bằng bản chụp"]
    P --> N["Thêm bài vào danh sách nguồn"]
    N --> R["Đọc Playlist: vẫn chỉ Intro"]

    %% Chừa chỗ cho nút thu phóng của GitHub trên màn hình hẹp.
    MobileSpace["<br/><br/><br/><br/>"]:::mobileSpace
    R ~~~ MobileSpace
    classDef mobileSpace fill:transparent,stroke:transparent,color:transparent;
```

## Mục tiêu học

Tạo snapshot danh sách và kiểm tra cả nguồn lẫn bản trả về không thể làm đổi playlist đã tạo.

## Lý thuyết

### Hiểu thuật ngữ qua ví dụ

Điện thoại có playlist đang được sửa, còn thiết bị phát cần giữ danh sách lúc nhận. **Snapshot** là bản chụp dữ liệu tại một thời điểm. Nó khác một cửa sổ chỉ đọc vẫn nhìn vào dữ liệu gốc.

### Đọc sơ đồ

[Xem sơ đồ minh họa](#sơ-đồ-minh-họa)

Sơ đồ theo dõi lúc tạo Playlist từ nguồn Intro và lúc sửa nguồn. Sau bước sửa, Playlist vẫn chỉ có Intro. Trong Java, `List.copyOf` tạo cấu trúc danh sách không sửa được và không thấy các lần thêm, xóa tiếp theo của nguồn mutable.

### Khi áp dụng

`Collections.unmodifiableList(source)` chặn việc sửa qua giá trị trả về, nhưng vẫn phản ánh lần sửa qua `source`. Trả trực tiếp source còn cho người gọi sửa tùy ý. Chọn view nếu muốn dữ liệu luôn cập nhật, chọn snapshot nếu cần giữ bản cũ.

`List.copyOf` sao cấu trúc, còn các phần tử vẫn có thể là cùng object. String của ví dụ không sửa được. Với một Song còn cho thay tên, cần bản giá trị bất biến hoặc sao phần dữ liệu bắt buộc phải giữ.

| Giá trị trả về | Caller sửa qua giá trị trả về? | Thấy thao tác thêm của bên sở hữu sau đó? |
| --- | --- | --- |
| Danh sách mutable gốc | Có | Có |
| View từ `Collections.unmodifiableList` | Không | Có |
| Snapshot từ `List.copyOf` | Không | Không đối với cấu trúc danh sách |

### Tự kiểm lý thuyết

**Câu hỏi.** Playlist chứa một `StringBuilder` có thể bị đổi nội dung dù dùng `List.copyOf` không?

**Đáp án.** Có. Không thêm xóa được vị trí, nhưng phần tử mutable vẫn có thể bị sửa qua tham chiếu khác.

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
