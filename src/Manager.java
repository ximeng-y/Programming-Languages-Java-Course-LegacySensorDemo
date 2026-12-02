/** 更新传感器并显示当前状态。 */
public class Manager {
    /** 将新读数写入指定传感器。 */
    public void updateReading(SensorData sensor, double reading) {
        sensor.updateReading(reading);
    }

    /** 按实验规定的格式输出传感器状态。 */
    public void showStatus(SensorData sensor) {
        System.out.println("传感器编号：" + sensor.getId()
                + "／量程上限：" + sensor.getUpperLimit() + "℃"
                + "／当前读数：" + sensor.getReading() + "℃");
    }
}
