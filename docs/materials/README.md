# Tài liệu học lập trình hướng đối tượng (OOP)

Đọc cùng [OOP Notebook](../../README.md). Java là trục chính, có Python để đối chiếu và ví dụ .NET cho phần kiến trúc. Liên kết tệp tương đối mở bản ngoại tuyến trong repo. Liên kết web dẫn đến bản đọc hoặc tải từ nguồn. Hai bài How Kteam viết bằng tiếng Việt.

## 01. Cơ bản

| Tài liệu | Cách đọc | Nguồn gốc |
| --- | --- | --- |
| [Think Java, 2e](01-think-java-2e.pdf) | Allen Downey và Chris Mayfield. Bắt đầu từ lớp, đối tượng, constructor và phương thức. Tiếp tục với kế thừa và đa hình. Sách đầy đủ, [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). | [Green Tea Press](https://greenteapress.com/wp/think-java-2e/) |
| [Introduction to Programming Using Java, v9](01-javanotes-9-java-17.pdf) | David J. Eck. Đọc chương 5 về đối tượng, lớp và interface. Quay lại chương 8 và 10 khi học kiểm thử, tính đúng đắn, generic và collections. Sách đầy đủ dùng Java 17, [CC BY-NC-SA 4.0](https://creativecommons.org/licenses/by-nc-sa/4.0/). | [Trang của tác giả tại HWS](https://math.hws.edu/javanotes/) |
| [Think Python, 2e](01-think-python-2e.pdf) | Allen Downey. Đọc chương 15–18 để so sánh class, method và inheritance trong Python với Java. Sách đầy đủ, [CC BY-NC 3.0](https://creativecommons.org/licenses/by-nc/3.0/). | [Green Tea Press](https://greenteapress.com/wp/think-python-2e/) |
| [Class trong lập trình hướng đối tượng](https://howkteam.vn/learn/printpdf/3864) | Bài học tiếng Việt về khai báo lớp và tạo đối tượng. | [How Kteam](https://howkteam.vn/course/lap-trinh-java-co-ban-den-huong-doi-tuong/class-trong-lap-trinh-huong-doi-tuong-3864) |
| [Interface trong lập trình hướng đối tượng Java](https://howkteam.vn/learn/printpdf/3881) | Bài học tiếng Việt có ví dụ khai báo và triển khai interface. | [How Kteam](https://howkteam.vn/course/lap-trinh-java-co-ban-den-huong-doi-tuong/interface-trong-lap-trinh-huong-doi-tuong-java-3881) |

Đọc thêm và làm bài tập. [Java Programming I & II của Đại học Helsinki](https://java-programming.mooc.fi/) (khóa cũ, bài tập vẫn hữu ích), [OOP trên dev.java](https://dev.java/learn/oop/), [giáo trình Java của NXB Đại học Cần Thơ, bản đọc thử](https://ebook.ctu.edu.vn/o/commerce-media/accounts/-1/attachments/1987847?download=false).

## 02. Thiết kế đối tượng và refactoring

| Tài liệu | Cách đọc | Nguồn gốc |
| --- | --- | --- |
| [Abstract Data Types](02-mit-abstract-data-types.pdf) | Daniel Jackson, MIT OpenCourseWare, 6.170 Software Studio, mùa xuân 2013. Tập xác định trạng thái hợp lệ và giấu cách biểu diễn dữ liệu qua API. | [MIT OpenCourseWare, Software Studio](https://ocw.mit.edu/courses/6-170-software-studio-spring-2013/resources/mit6_170s13_39-java-adts/) |
| [Design Patterns](02-mit-design-patterns.pdf) | Bài giảng 18 của MIT OpenCourseWare, 6.170 Laboratory in Software Engineering, mùa thu 2005. Giảng viên Daniel Jackson và Srini Devadas. | [MIT OpenCourseWare 6.170](https://ocw.mit.edu/courses/6-170-laboratory-in-software-engineering-fall-2005/resources/lec18/) |
| [A Behavioral Notion of Subtyping](02-liskov-wing-behavioral-subtyping.pdf) | Bài báo của Barbara Liskov và Jeannette Wing. Đọc sau khi đã dùng interface và đa hình để hiểu các cam kết về hành vi khi thay một kiểu bằng kiểu con. © 1994 ACM, bài được sao theo sự cho phép của ACM cho mục đích phi thương mại như ghi trong bản gốc. | [Carnegie Mellon University](https://www.cs.cmu.edu/~svc/papers/view-publications-lw94.html) |
| [Refactoring: Doing Design](https://martinfowler.com/distributedComputing/refactoring.pdf) | Bài viết ngắn của Martin Fowler về cải thiện thiết kế bằng thay đổi nhỏ có kiểm thử. | [Trang của Martin Fowler](https://martinfowler.com/distributedComputing/refactoring.pdf) |

Tra cứu khi luyện thiết kế. [Design Principles and Design Patterns của Robert C. Martin](https://objectmentor.com/resources/articles/Principles_and_Patterns.pdf), [danh mục refactoring của Martin Fowler](https://refactoring.com/catalog/), [đặc tả UML của OMG](https://www.omg.org/spec/UML/). Sách đọc tiếp có [Design Patterns của GoF](https://www.informit.com/store/design-patterns-elements-of-reusable-object-oriented-9780201633610), [Effective Java](https://www.informit.com/store/effective-java-9780134685991) và [Refactoring, 2e](https://martinfowler.com/books/refactoring.html).

## 03. Thực hành với mã nguồn

| Tài liệu | Cách đọc | Nguồn gốc |
| --- | --- | --- |
| [Java Design Patterns, mã nguồn ZIP](03-java-design-patterns-examples.zip) | Đọc các ví dụ Strategy, State, Observer, Factory Method và Adapter cùng unit test. MIT. | [gazbert/java-design-patterns](https://github.com/gazbert/java-design-patterns) |
| [Spring Petclinic, mã nguồn ZIP](03-spring-petclinic.zip) | Lần theo một thao tác từ controller đến model và repository, sau đó đối chiếu với kiểm thử. Đọc README trong ZIP để chạy theo yêu cầu của dự án. Apache 2.0. | [spring-projects/spring-petclinic](https://github.com/spring-projects/spring-petclinic) |

## 04. Thiết kế ứng dụng doanh nghiệp

| Tài liệu | Cách đọc | Nguồn gốc |
| --- | --- | --- |
| [Domain-Driven Design Reference](04-eric-evans-ddd-reference.pdf) | Eric Evans. Dùng để tra cứu Entity, Value Object, Aggregate, Repository và Bounded Context. [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/). | [Domain Language](https://www.domainlanguage.com/ddd/reference/) |
| [Implementing Domain-Driven Design, chương mẫu](https://ptgmedia.pearsoncmg.com/images/9780321834577/samplepages/0321834577.pdf) | Vaughn Vernon. Bản đọc thử do Pearson phát hành, có nội dung chương 10 về Aggregates. | [Bản đọc thử của Pearson](https://ptgmedia.pearsoncmg.com/images/9780321834577/samplepages/0321834577.pdf) |
| [jMolecules Examples, mã nguồn ZIP](04-jmolecules-examples.zip) | Đọc cách thể hiện các khái niệm DDD trong Java và ánh xạ domain model qua Spring Data JDBC hoặc JPA. Apache 2.0. | [xmolecules/jmolecules-examples](https://github.com/xmolecules/jmolecules-examples) |
| [Architecting Modern Web Applications with ASP.NET Core and Azure](https://dotnet.microsoft.com/en-us/download/e-book/aspnet/pdf) | Đọc về ứng dụng phân lớp, dependency inversion và tổ chức ứng dụng web theo Clean Architecture. Ví dụ dùng .NET. | [Microsoft Learn](https://learn.microsoft.com/en-us/dotnet/architecture/modern-web-apps-azure/common-web-application-architectures) |
| [.NET Microservices Architecture](https://dotnet.microsoft.com/en-us/download/e-book/microservices-architecture/pdf) | Đọc phần DDD/CQRS và ranh giới dịch vụ sau khi đã nắm được kiến trúc ứng dụng đơn khối. Đối chiếu phiên bản .NET trong sách trước khi chạy ví dụ. | [Microsoft Learn](https://learn.microsoft.com/en-us/dotnet/architecture/microservices/) |
| [Software Engineering at Google](https://abseil.io/resources/swe-book) | Đọc về code review, kiểm thử và bảo trì codebase ở quy mô tổ chức. | [Abseil](https://abseil.io/resources/swe-book) |

Tra cứu theo bài toán. [Patterns of Enterprise Application Architecture của Fowler](https://martinfowler.com/eaaCatalog/index.html) có Domain Model, Data Mapper và Unit of Work. [Hexagonal Architecture của Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture) giải thích ports và adapters. [Architecture Patterns with Python](https://www.cosmicpython.com/) minh họa Repository, Unit of Work và domain events bằng bài toán phân bổ hàng.

## Một bài tập xuyên suốt

1. Viết ứng dụng đặt hàng bằng Java với `Order`, `OrderLine` và `Product`. Kiểm thử quy tắc số lượng phải dương và đơn đã xác nhận không được sửa.
2. Thêm `DiscountPolicy` khi có từ hai cách tính giảm giá. Dùng test để kiểm tra từng chính sách và giữ nguyên hành vi khi refactor.
3. Thêm lưu trữ qua repository và đưa thao tác xác nhận đơn vào Spring. Viết một kiểm thử tích hợp cho luồng xác nhận.
4. Tách phần đặt hàng và tồn kho thành hai module trong cùng ứng dụng. Ghi lại các quy tắc và dữ liệu mỗi module sở hữu, rồi cân nhắc khi nào việc tách dịch vụ mang lại lợi ích.

## Bốn bộ bài tập của taovietducofficial

| Bộ bài tập | Bài | Tài liệu trong notebook |
| --- | ---: | --- |
| [OOP-Beginner](https://github.com/taovietducofficial/OOP-Beginner) | 01–25 | [Nền tảng](../oop/01-nen-tang/README.md) |
| [OOP-Student](https://github.com/taovietducofficial/OOP-Student) | 26–55 | [Thiết kế đối tượng](../oop/02-thiet-ke-doi-tuong/README.md) |
| [OOP-Junior](https://github.com/taovietducofficial/OOP-Junior) | 56–80 | [Refactoring và mẫu thiết kế](../oop/03-refactoring-va-patterns/README.md) |
| [OOP-Competitive](https://github.com/taovietducofficial/OOP-Competitive) | 81–100 | [OOP trong doanh nghiệp](../oop/04-oop-doanh-nghiep/README.md) |

## Đọc sâu theo nhóm bài

| Nhóm bài | Đọc phần nào và đối chiếu điều gì |
| --- | --- |
| **01–10** · Lớp, trạng thái và giá trị | Đọc phần trường instance, constructor và record trong [Javanotes chương 5](https://math.hws.edu/javanotes/c5/index.html). So sánh hai cách biểu diễn dữ liệu mutable và immutable trong [Think Java 2e, chương 9–11](01-think-java-2e.pdf). |
| **11–25** · Quan hệ, tập hợp và cách tạo | Đọc [Javanotes chương 10](https://math.hws.edu/javanotes/c10/index.html) về tập hợp, map và thứ tự. Khi đọc ví dụ gốc, tách câu hỏi ai tạo đối tượng khỏi câu hỏi ai sở hữu vòng đời. |
| **26–39** · Bất biến, đóng gói và kế thừa | Đọc phần bất biến biểu diễn và dữ liệu nội bộ bị lộ trong [MIT Software Construction](https://ocw.mit.edu/ans7870/6/6.005/s16/classes/13-abstraction-functions-rep-invariants/). Dùng [Javanotes chương 8](https://math.hws.edu/javanotes/c8/index.html) để đối chiếu xử lý đầu vào và ngoại lệ. |
| **40–55** · Đa hình và hợp đồng | Đọc phần behavioral subtyping trong [bài của Liskov và Wing](02-liskov-wing-behavioral-subtyping.pdf), rồi viết một kiểm thử hợp đồng dùng chung cho hai cài đặt. Đọc [Think Java 2e, chương 14 và 16](01-think-java-2e.pdf) về kế thừa và tái sử dụng. |
| **56–80** · Refactoring và mẫu thiết kế | Dùng [danh mục refactoring của Fowler](https://refactoring.com/catalog/) để chọn phép tách phù hợp. Đọc phần đánh đổi khi dùng pattern trong [bài giảng MIT](02-mit-design-patterns.pdf), rồi kiểm đầu ra, thứ tự I/O và các đường lỗi trước và sau khi tách. |
| **81–94** · DDD và tính nhất quán | Tra Aggregate, Entity, Value Object, Repository và Bounded Context trong [DDD Reference](04-eric-evans-ddd-reference.pdf). Đối chiếu Aggregate với [chương mẫu về Aggregates](https://ptgmedia.pearsoncmg.com/images/9780321834577/samplepages/0321834577.pdf), rồi xem Unit of Work trong [danh mục của Fowler](https://martinfowler.com/eaaCatalog/index.html). |
| **95–100** · Mô hình đọc, sự kiện và kiến trúc | Đọc riêng [CQRS](https://learn.microsoft.com/azure/architecture/patterns/cqrs), [Event Sourcing](https://learn.microsoft.com/azure/architecture/patterns/event-sourcing), [Saga](https://learn.microsoft.com/azure/architecture/patterns/saga) và [Ports and Adapters](https://alistair.cockburn.us/hexagonal-architecture). Với mỗi mẫu, xác định vấn đề cần giải quyết, hành vi đã thấy ở Java và phép thử còn cần trên hạ tầng thật. |

## Điều khoản sử dụng tài liệu

Các bản ngoại tuyến giữ nguyên nội dung và ghi công theo giấy phép gốc. Hai tài liệu MIT OpenCourseWare dùng theo [CC BY-NC-SA 4.0 và điều khoản MIT OCW](https://ocw.mit.edu/pages/privacy-and-terms-of-use/). Các nguồn có bản phân phối chính thức nhưng chưa xác nhận quyền đăng lại theo định dạng đã tải được dẫn bằng liên kết ở trên.
