/** 执行指导书规定的传感器操作序列。 */
public class TestDriver {
    /** 创建两支传感器，显示初始读数及更新后的读数。 */
    public static void main(String[] args) {
        Manager manager = new Manager();
        SensorData first = new SensorData("TS-01", 150.0);
        SensorData second = new SensorData("TS-02", 200.0);
        manager.updateReading(first, 85.0);
        manager.showStatus(first);
        manager.updateReading(first, 92.3);
        manager.showStatus(first);
        manager.updateReading(second, 120.5);
        manager.showStatus(second);
    }
}
