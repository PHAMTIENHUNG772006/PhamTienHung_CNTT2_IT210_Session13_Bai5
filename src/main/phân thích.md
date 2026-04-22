1. Truy cập dữ liệu sau khi ra khỏi Service


Controller gọi service.getAll()
Service trả về danh sách Prescription
Session đóng




2. Truy cập quan hệ lồng

Lỗi tương tự vì:

details lazy
medicine cũng có thể lazy



3. Trả entity ra ngoài (API hoặc View)
   Service trả entity thô
   Không fetch trước
   View/JSON cố truy cập quan hệ



cách khắc phục :

Cách 1: Fetch ngay từ query 


Cách 2: Dùng @Transactional ở Service

Cách 3: Chuyển sang EAGER (không khuyến khích)


Cách 4: DTO (chuẩn clean nhất)

Cách 5: Hibernate.initialize()