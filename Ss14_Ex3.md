Phần 1: Báo cáo phân tích và thiết kế giải pháp 
1. Phân tích I/O
Input:

Khách hàng nhấn nút "Mua ngay"

Dữ liệu liên quan: Stock (số lượng tồn kho), Order (đơn hàng mới)

Output:

Nếu còn hàng: Tạo đơn hàng thành công, giảm tồn kho

Nếu hết hàng: Thông báo "Hết hàng"

Yêu cầu: Không được xảy ra tình trạng Over-selling
2. Vấn đề Concurrency
   Khi nhiều luồng (threads) cùng đọc tồn kho, ví dụ tồn kho = 1:

Cả 2 luồng đều thấy còn hàng

Cả 2 cùng tạo đơn và trừ kho → dẫn đến kho âm hoặc bán lố

Đây là vấn đề race condition trong giao dịch song song.

3 Đề xuất giải pháp

Optimistic Locking (@Version): kiểm tra version, nếu thay đổi thì báo lỗi hoặc retry.

Pessimistic Locking (SELECT … FOR UPDATE): khóa dòng dữ liệu, ngăn tuyệt đối overselling.

Isolation Level (SERIALIZABLE/REPEATABLE READ): đảm bảo tính nhất quán, nhưng tốn tài nguyên.

4. Thiết kế luồng xử lý 

   Bắt đầu transaction → đọc tồn kho (có lock) → kiểm tra số lượng (nếu >0 thì tiếp tục, nếu =0 thì rollback và báo hết hàng) → tạo order → giảm tồn kho → commit transaction → nếu lỗi OptimisticLockException thì retry hoặc báo hết hàng.