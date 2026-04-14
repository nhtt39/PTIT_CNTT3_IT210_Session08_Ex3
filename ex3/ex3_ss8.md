Phần 1 – Báo cáo phân tích (I/O) & Thiết kế giải pháp

Input / Output

Input: withdrawAmount (kiểu Long hoặc Integer) do khách hàng truyền lên API.

Output:

Hợp lệ -> Cho phép thực hiện rút tiền.

Không hợp lệ -> Trả về thông báo lỗi (ví dụ: "Số tiền rút phải >= 50.000 và là bội số của 10.000").

Thiết kế giải pháp

Sử dụng Custom Annotation để tách biệt logic khỏi Controller.

Ví dụ: @MultipleOfTenThousand kết hợp với @Min(50000) để kiểm tra.

Annotation sẽ được gắn vào DTO (Data Transfer Object) thay vì viết if-else trong Controller.

