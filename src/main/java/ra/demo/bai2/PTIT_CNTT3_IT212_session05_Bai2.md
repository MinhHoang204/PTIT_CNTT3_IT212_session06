## 1. Tầm quan trọng của thứ tự ưu tiên tính toán trong nghiệp vụ kế toán/tài chính
Trong các hệ thống thương mại điện tử, ERP, POS hoặc kế toán, thứ tự thực hiện các phép tính có ý nghĩa rất quan trọng vì:
* Cùng một tập luật nhưng thay đổi thứ tự áp dụng có thể tạo ra kết quả tiền cuối cùng khác nhau.
* Thuế VAT thường phải được tính trên giá trị sau khi áp dụng các khoản giảm giá hợp lệ theo quy định.
* Nếu tính VAT trước giảm giá có thể dẫn tới thu thuế sai.
* Nếu áp dụng Loyalty Discount trước Coupon hoặc ngược lại có thể gây thất thoát doanh thu.
* Các hệ thống tài chính yêu cầu khả năng kiểm toán (Audit Trail), vì vậy mỗi bước phải minh bạch và truy vết được.
* Sai lệch chỉ vài nghìn đồng trên mỗi đơn hàng có thể gây tổn thất rất lớn khi hệ thống xử lý hàng triệu giao dịch.

## 2. Prompt CoT tối ưu
# Vai trò:
Bạn là Senior Software Architect chuyên thiết kế hệ thống E-commerce và Financial System với hơn 10 năm kinh nghiệm.
# Bối cảnh:
Tôi đang xây dựng hệ thống thanh toán cho SpeedyCart.
Hệ thống phải tính tổng tiền cuối cùng của đơn hàng dựa trên nhiều loại khuyến mãi, thuế và phí vận chuyển.
Do đây là nghiệp vụ tài chính nên chỉ cần sai thứ tự thực hiện một bước cũng có thể dẫn tới thất thoát doanh thu hoặc 
tính sai thuế.
# Nhiệm vụ:
Hãy áp dụng phương pháp Chain-of-thought (CoT).
KHÔNG nhảy trực tiếp tới kết quả cuối cùng.
Hãy suy luận tuần tự từng bước và giải thích lý do nghiệp vụ của từng bước.
Các quy tắc:
1. Tính tổng tiền gốc của giỏ hàng.
2. Áp dụng Product Discount
3. Áp dụng Coupon
4. Áp dụng Loyalty Discount
5. Tính Shipping Fee
6. Tính VAT