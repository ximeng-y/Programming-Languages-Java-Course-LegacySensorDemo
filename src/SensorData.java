/** 保存一支温度传感器的编号、量程和读数。 */
public class SensorData {
    private final String id;
    private final double upperLimit;
    private double reading;

    /** 根据编号和量程创建传感器。 */
    public SensorData(String id, double upperLimit) {
        if (!(upperLimit > 0)) {
            throw new IllegalArgumentException("量程上限必须为正数");
        }
        this.id = id;
        this.upperLimit = upperLimit;
    }

    /** 更新当前温度读数。 */
    public void updateReading(double reading) {
        if (!(reading >= 0 && reading <= upperLimit)) {
            throw new IllegalArgumentException("读数必须在0到量程上限之间");
        }
        this.reading = reading;
    }

    /** 获取传感器编号。 */
    public String getId() {
        return id;
    }

    /** 获取量程上限。 */
    public double getUpperLimit() {
        return upperLimit;
    }

    /** 获取当前读数。 */
    public double getReading() {
        return reading;
    }
}
