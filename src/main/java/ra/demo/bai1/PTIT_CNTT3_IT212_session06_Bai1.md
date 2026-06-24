## 1. Phân tích bối cảnh và lý do cần thiết kế Prompt đa chiều
Trong hệ thống thương mại điện tử như SpeedyCart, dữ liệu giỏ hàng tạm thời có đặc điểm:
* Tần suất đọc/ghi cực lớn do người dùng liên tục thêm, xóa, cập nhật số lượng sản phẩm.
* Yêu cầu phản hồi gần như tức thời để tránh ảnh hưởng trải nghiệm người dùng.
* Nếu chỉ sử dụng SQL Database, hệ thống dễ bị nghẽn do lượng truy vấn UPDATE/INSERT rất lớn.
* Redis giúp tăng tốc đáng kể nhưng lại phát sinh rủi ro mất dữ liệu khi sự cố xảy ra.
* Mỗi phương án lưu trữ đều có ưu điểm và nhược điểm riêng.
Vì vậy cần thiết kế một Prompt đa chiều kết hợp:
1. Role Prompting (đóng vai Kiến trúc sư hệ thống).
2. Multiple Options (đề xuất nhiều giải pháp thay vì một đáp án duy nhất).
3. Trade-off Analysis (phân tích ưu nhược điểm).
4. What-if Scenario (xử lý tình huống Redis gặp sự cố).
5. Implementation Request (cung cấp mã nguồn triển khai thực tế).

## 2. Prompt tối ưu
# Vai trò: 
Bạn là một System Architect có hơn 10 năm kinh nghiệm thiết kế hệ thống E-commerce quy mô lớn như Amazon, Shopee và Lazada.
# Bối cảnh: 
Hệ thống SpeedyCart đang gặp vấn đề hiệu năng ở chức năng Shopping Cart. Hiện tại mọi thao tác thêm sản phẩm, xóa sản phẩm 
và cập nhật số lượng đều ghi trực tiếp xuống SQL Database, gây nghẽn hệ thống khi lưu lượng truy cập tăng cao.
Tôi muốn thiết kế một giải pháp lưu trữ dữ liệu giỏ hàng tạm thời có hiệu năng cao, khả năng mở rộng tốt và hạn chế mất dữ liệu.
# Nhiệm vụ:
Hãy phân tích và đề xuất các phương án lưu trữ dữ liệu Shopping Cart.
Yêu cầu:
1. Đề xuất ít nhất 3 phương án công nghệ
2. Lập bảng so sánh chi tiết theo các tiêu chí
3. Phân tích Trade-offs
4. What-if Scenario
5. Đề xuất kiến trúc tối ưu nhất cho hệ thống SpeedyCart có 1 triệu người dùng hoạt động mỗi ngày.
# Yêu cầu triển khai:
Cung cấp mã nguồn Java Spring Boot:
* Maven dependency Redis.
* application.yml cấu hình Redis.
* Bean RedisConnectionFactory.
* Bean RedisTemplate<String, Object>.
* Serializer JSON an toàn.
* Cấu hình timeout.
* Ví dụ Service lưu và đọc Shopping Cart.
* Giải thích từng phần của mã nguồn.