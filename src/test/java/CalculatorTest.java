import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalculatorTest {
    @Mock
    Adder adder;

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        when(adder.add(anyInt(),anyInt())).thenAnswer(invocation -> {
            int a = invocation.getArgument(0);
            int b = invocation.getArgument(1);
            return a + b;
        });
    }

    @Test
    void testAdd() {
        int result = calculator.add(1,2);
        assertThat(result).isEqualTo(3);
    }

    @Test
    void testSubtract() {
        int result = calculator.subtract(1,2);
        assertThat(result).isEqualTo(-1);
    }

    @Test
    void testMultiply() {
        int result = calculator.multiply(10,10);
        assertThat(result).isEqualTo(100);
    }

    @Test
    void testDivide() {
        int result = calculator.divide(10,10);
        assertThat(result).isEqualTo(1);
    }
}