package re.exam.logistics;

public class ShippingFeeCalculator {

    public double calculateFee(double weightKg, double distanceKm) {
        if (weightKg <= 0 || distanceKm <= 0) {
            throw new IllegalArgumentException("Weight and distance must be positive");
        }

        // Sửa lỗi 1: Dùng Math.ceil thay vì Math.floor
        // Vì "phân số của kg" vẫn tính thêm 10.000
        double weightFee;
        if (weightKg <= 1) {
            weightFee = 50000;
        } else {
            weightFee = 50000 + (Math.ceil(weightKg - 1) * 10000);
        }

        // Sửa lỗi 2: Phí khoảng cách chỉ tính phần vượt ngưỡng
        // Dưới 10km: 0
        // 10-50km: chỉ tính phí cho phần km từ 10 trở lên
        // Trên 50km: phí 10-50km + phí phần vượt 50km
        double distanceFee;
        if (distanceKm < 10) {
            distanceFee = 0;
        } else if (distanceKm < 50) {
            distanceFee = (distanceKm - 10) * 5000;
        } else {
            distanceFee = (40 * 5000) + ((distanceKm - 50) * 4000);
        }

        return weightFee + distanceFee;
    }
}
