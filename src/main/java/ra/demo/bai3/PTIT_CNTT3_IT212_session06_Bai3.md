## 1. Phân tích các lỗ hổng nghiêm trọng của đoạn code ban đầu
Đoạn code của lập trình viên tập sự tồn tại nhiều rủi ro nghiêm trọng trong môi trường Production:
1. Không kiểm tra dữ liệu đầu vào
2. Không kiểm tra sản phẩm tồn tại
3. Không kiểm tra tồn kho
4. Không xử lý lỗi Payment Gateway
5. Không có Transaction
6. Không có Logging
7. Không trả về kết quả chuẩn
8. Không có Unit Test

## 2. Chuỗi Prompt Refinement Chain
# Vòng 1 — Robustness
Bạn là Senior Java Backend Engineer.
Hãy refactor đoạn code OrderPlacementService theo hướng Robustness.
Yêu cầu:
1. Kiểm tra:
* order không được null
* danh sách items không được null hoặc rỗng 
2. Với mỗi sản phẩm:
* Nếu không tồn tại => ProductNotFoundException
* Nếu tồn kho không đủ => OutOfStockException
3. Trước khi trừ kho:
* Kiểm tra stock hiện tại
4. Khi gọi PaymentGateway:
* Bắt mọi exception
* Wrap thành PaymentFailedException
5. Không được để phát sinh NullPointerException.
6. Giải thích mọi thay đổi.

# Vòng 2 — Maintainability & Clean Code
Tiếp tục cải tiến phiên bản ở vòng trước.
Yêu cầu:
1. Chuyển sang Spring Boot Production Style.
2. Thêm:
@Service
@RequiredArgsConstructor
@Transactional
3. Đảm bảo ACID:
* Nếu Payment thất bại
* Inventory rollback
4. Sử dụng Lombok: @Slf4j

# Vòng 3 — Context-specific Tuning
Tiếp tục cải tiến phiên bản ở vòng trước.
Yêu cầu:
1. Không trả về void.
2. Tạo DTO:
   OrderPlacementResult
   Bao gồm:
* orderId
* status
* totalAmount
* message
3. placeOrder() phải trả về: OrderPlacementResult
4. Viết JUnit 5 + Mockito Test
5. Viết test case
6. Thêm test thành công: testPlaceOrder_Success()