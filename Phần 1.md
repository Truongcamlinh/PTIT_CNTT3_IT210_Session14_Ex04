Phần 1: Phân tích và đề xuất
1. I/O
    Input:
        - productId
        - quantity
        - userId

    Output:
        - Thành công: tạo đơn -> PENDING
        - Sau 15p: thanh toán: PAID
                    timeout: CANCELLED

2. Vấn để:
    - Không thể giữ transaction 15p -> gây ra deadlock
    - Nhiều user giữ hàng cùng lúc -> sai lệch stock
    - Cần cơ chế tách seserve và release

3. Giải pháp
GP1:
    ý tưởng: 
        Khi checkout:   Trừ kho ngay
                        tạo order = PENDING
        SAU 15P: chưa thanh toán: hoàn kho

GP2: Scheduled Task
    ý tưởng:
        Lưu thêm createdAt
        Cron job chạy mỗi phút
            Tìm order PENDING quá 15p
            hoàn kho

    Tiêu chí	Giải pháp 1 (Order PENDING)	Giải pháp 2 (Scheduler)
Tốc độ	Nhanh	Nhanh
An toàn dữ liệu	Trung bình	Cao
Tài nguyên	Thấp	Trung bình
Độ phức tạp	Dễ	Trung bình
Khả năng mở rộng	Kém	Tốt