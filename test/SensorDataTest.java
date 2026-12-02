import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** SensorData 的单元测试。 */
public class SensorDataTest {
    /** 验证构造后编号、量程上限和初始读数正确。 */
    @Test
    @DisplayName("构造后保存编号、量程上限并初始化读数为 0")
    void constructorInitializesState() {
        SensorData sensor = new SensorData("TS-01", 150.0);

        assertEquals("TS-01", sensor.getId());
        assertEquals(150.0, sensor.getUpperLimit(), 0.0001);
        assertEquals(0.0, sensor.getReading(), 0.0001);
    }

    /** 验证量程内的正常读数可以更新。 */
    @Test
    @DisplayName("正常读数 85.0 可以更新")
    void updateReadingAcceptsNormalValue() {
        SensorData sensor = new SensorData("TS-01", 150.0);

        sensor.updateReading(85.0);

        assertEquals(85.0, sensor.getReading(), 0.0001);
    }

    /** 验证下边界 0 是合法读数。 */
    @Test
    @DisplayName("下边界 0.0 可以更新")
    void updateReadingAcceptsLowerBoundary() {
        SensorData sensor = new SensorData("TS-01", 150.0);

        sensor.updateReading(0.0);

        assertEquals(0.0, sensor.getReading(), 0.0001);
    }

    /** 验证上边界 150.0 是合法读数。 */
    @Test
    @DisplayName("上边界 150.0 可以更新")
    void updateReadingAcceptsUpperBoundary() {
        SensorData sensor = new SensorData("TS-01", 150.0);

        sensor.updateReading(150.0);

        assertEquals(150.0, sensor.getReading(), 0.0001);
    }

    /** 验证负读数被拒绝且原读数保持不变。 */
    @Test
    @DisplayName("负读数抛出异常且原读数不变")
    void updateReadingRejectsNegativeValue() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        sensor.updateReading(85.0);

        assertThrows(IllegalArgumentException.class, () -> sensor.updateReading(-0.1));

        assertEquals(85.0, sensor.getReading(), 0.0001);
    }

    /** 验证超过量程上限的读数被拒绝且原读数保持不变。 */
    @Test
    @DisplayName("超过上限的读数抛出异常且原读数不变")
    void updateReadingRejectsValueAboveUpperLimit() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        sensor.updateReading(85.0);

        assertThrows(IllegalArgumentException.class, () -> sensor.updateReading(150.1));

        assertEquals(85.0, sensor.getReading(), 0.0001);
    }

    /** 验证非正数量程上限不能用于构造传感器。 */
    @Test
    @DisplayName("量程上限为 0 时构造抛出异常")
    void constructorRejectsNonPositiveUpperLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> new SensorData("TS-01", 0.0));
    }
}