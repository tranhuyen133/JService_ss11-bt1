package re.exam.logistics;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    @DisplayName("Test 1: weight <= 1kg, distance < 10km")
    void calculateFee_SmallWeightShortDistance_ReturnsBaseFee() {
        // 0.5kg, 5km → weightFee=50000, distanceFee=0
        double fee = calculator.calculateFee(0.5, 5);
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    @DisplayName("Test 2: weight > 1kg (integer), distance 10-50km")
    void calculateFee_IntegerWeightMediumDistance() {
        // 3kg, 20km → weightFee=50000+2*10000=70000, distanceFee=(20-10)*5000=50000
        double fee = calculator.calculateFee(3, 20);
        assertThat(fee).isEqualTo(120000);
    }

    @Test
    @DisplayName("Test 3: weight is decimal (1.5kg), distance > 50km")
    void calculateFee_DecimalWeightLongDistance() {
        // 1.5kg → weightFee=50000+ceil(0.5)*10000=60000
        // 60km → distanceFee=40*5000+(60-50)*4000=200000+40000=240000
        double fee = calculator.calculateFee(1.5, 60);
        assertThat(fee).isEqualTo(300000);
    }

    @Test
    @DisplayName("Test 4: distance exactly 10km and 50km")
    void calculateFee_BoundaryDistances() {
        // 1kg, 10km → weightFee=50000, distanceFee=(10-10)*5000=0
        double fee10 = calculator.calculateFee(1, 10);
        assertThat(fee10).isEqualTo(50000);

        // 1kg, 50km → distanceFee=40*5000+(50-50)*4000=200000
        double fee50 = calculator.calculateFee(1, 50);
        assertThat(fee50).isEqualTo(250000);
    }

    @Test
    @DisplayName("Test 5: invalid input throws IllegalArgumentException")
    void calculateFee_InvalidInput_ThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculateFee(2, -5))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> calculator.calculateFee(-1, 0))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
