/** 保存一支温度传感器的编号、量程和读数。 */
public class SensorData {
    public String id;
    public double upperLimit;
    public double reading;

    /** 根据编号和量程创建传感器。 */
    public SensorData(String id, double upperLimit) {
        this.id = id;
        upperLimit = upperLimit;
    }

    /** 更新当前温度读数。 */
    public void updateReading(double reading) {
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
