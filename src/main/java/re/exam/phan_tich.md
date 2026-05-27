# Phân tích logic: Lỗi tính phí vận chuyển

## Lỗi 1: Tính phí cân nặng dùng Math.floor thay vì Math.ceil

Quy tắc: "Mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000 VND"
Code dùng Math.floor(weightKg - 1) nên 1.5kg chỉ tính thêm 0kg (floor(0.5)=0).
Đúng ra phải dùng Math.ceil(weightKg - 1) để 1.5kg tính thêm 1kg (ceil(0.5)=1).
Ví dụ: 1.5kg phải là 50000 + 10000 = 60000, nhưng code cũ trả về 50000.

## Lỗi 2: Tính phí khoảng cách nhân toàn bộ km thay vì phần vượt ngưỡng

Quy tắc: dưới 10km miễn phí, 10-50km tính thêm 5000/km, trên 50km tính thêm 4000/km.
Code nhân distanceKm * 5000 (toàn bộ) thay vì (distanceKm - 10) * 5000 (phần vượt 10km).
Ví dụ: 20km phải là (20-10)*5000 = 50000, nhưng code cũ trả về 20*5000 = 100000.
Tương tự với trên 50km: phải tính 40*5000 + (km-50)*4000 chứ không phải km*4000.
