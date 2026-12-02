import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Manager 的单元测试。 */
public class ManagerTest {
    /** 验证正常读数会委托给传感器并完成更新。 */
    @Test
    @DisplayName("正常读数委托给传感器")
    void updateReadingDelegatesNormalValue() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        Manager manager = new Manager();

        manager.updateReading(sensor, 85.0);

        assertEquals(85.0, sensor.getReading(), 0.0001);
    }

    /** 验证上边界读数会委托给传感器并完成更新。 */
    @Test
    @DisplayName("上边界读数委托给传感器")
    void updateReadingDelegatesUpperBoundary() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        Manager manager = new Manager();

        manager.updateReading(sensor, 150.0);

        assertEquals(150.0, sensor.getReading(), 0.0001);
    }

    /** 验证负读数经 Manager 委托后仍被拒绝且原读数保持不变。 */
    @Test
    @DisplayName("负读数委托后抛出异常且原读数不变")
    void updateReadingDelegatesNegativeValue() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        sensor.updateReading(85.0);
        Manager manager = new Manager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.updateReading(sensor, -0.1));

        assertEquals(85.0, sensor.getReading(), 0.0001);
    }

    /** 验证 TS-01 的状态显示格式与读数正确。 */
    @Test
    @DisplayName("显示 TS-01 的传感器状态")
    void showStatusDisplaysTs01() {
        SensorData sensor = new SensorData("TS-01", 150.0);
        sensor.updateReading(85.0);
        Manager manager = new Manager();

        String actual = captureOutput(() -> manager.showStatus(sensor));
        String expected = "传感器编号：TS-01／量程上限：150.0℃／当前读数：85.0℃"
                + System.lineSeparator();

        assertEquals(expected, actual);
    }

    /** 验证两支传感器的三行状态输出基准序列。 */
    @Test
    @DisplayName("两支传感器按操作顺序输出三行状态")
    void showStatusProducesThreeLineBaselineSequence() {
        SensorData firstSensor = new SensorData("TS-01", 150.0);
        SensorData secondSensor = new SensorData("TS-02", 200.0);
        Manager manager = new Manager();

        String actual = captureOutput(() -> {
            manager.updateReading(firstSensor, 85.0);
            manager.showStatus(firstSensor);
            manager.updateReading(firstSensor, 92.3);
            manager.showStatus(firstSensor);
            manager.updateReading(secondSensor, 120.5);
            manager.showStatus(secondSensor);
        });
        String expected = String.join(System.lineSeparator(),
                "传感器编号：TS-01／量程上限：150.0℃／当前读数：85.0℃",
                "传感器编号：TS-01／量程上限：150.0℃／当前读数：92.3℃",
                "传感器编号：TS-02／量程上限：200.0℃／当前读数：120.5℃")
                + System.lineSeparator();

        assertEquals(expected, actual);
    }

    /** 捕获标准输出，并在结束后恢复原始输出流。 */
    private String captureOutput(Runnable action) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try (PrintStream printStream = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(printStream);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8);
    }
}
