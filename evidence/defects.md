# 缺陷清单与定位记录

代码来源：按实验四指导书补充的 LegacySensorDemo 实验代码。
下表的行号对应初始缺陷版本。

| 现象 | 断点位置 | 变量证据 | 结论与修复 |
| --- | --- | --- | --- |
| 构造后量程仍为0.0 | SensorData.java:10 | 参数upperLimit=150.0，单步后this.upperLimit=0.0 | 参数给自身赋值，改为this.upperLimit=upperLimit |
| 160.0读数可以写入150.0量程 | SensorData.java:15；在Manager.java:10暂停后调用updateReading | 先将量程设为150.0，调用updateReading(160.0)后reading=160.0 | 更新缺少校验，增加[0,upperLimit]范围判断，非法输入抛出异常 |
| 状态显示的量程与读数颠倒 | Manager.java:10-12 | 显示前upperLimit=0.0、reading=85.0，实际显示量程85.0、读数0.0 | 显示使用了错误字段，改用getUpperLimit和getReading |
| 外部代码可以直接修改字段 | SensorData.java:3-5 | 字段声明为public；调试时直接设置upperLimit成功 | 三个字段设为private，编号和量程设为final，通过方法访问与更新 |

调试工具为JDK自带的jdb。断点、单步和变量输出见debugging.txt。
原版与修复版的实际输出分别见legacy-output.txt和fixed-output.txt。
