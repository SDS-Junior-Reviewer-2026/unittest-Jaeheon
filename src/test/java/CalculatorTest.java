import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {
    @Mock
    Adder adder;

    @BeforeEach
    void setUp() {
        when(adder.add(anyInt(), anyInt())).thenAnswer(invocation -> {
            int firstArg = invocation.getArgument(0);
            int secondArg = invocation.getArgument(1);
            return firstArg + secondArg;
        });
    }

    @Test
    public void addTest_pos_pos(){
        Calculator calc = new Calculator(adder);

        int ans = calc.add(1, 2);

        assertThat(ans).isEqualTo(3);
    }

    @Test
    public void subtractTest_pos_pos(){
        Calculator calc = new Calculator(adder);

        int ans = calc.subtract(1, 2);

        assertThat(ans).isEqualTo(-1);
    }

    @Test
    public void mulTest_pos_pos(){
        Calculator calc = new Calculator(adder);

        int ans = calc.multiply(3, 5);

        assertThat(ans).isEqualTo(15);
    }

    @Test
    public void mulTest_pos_neg(){
        Calculator calc = new Calculator(adder);

        int ans = calc.multiply(3, -5);

        assertThat(ans).isEqualTo(-15);
    }

    @Test
    public void divTest_pos_pos(){
        Calculator calc = new Calculator(adder);

        int ans = calc.divide(10, 7);

        assertThat(ans).isEqualTo(1);

    }
}