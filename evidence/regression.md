# 故障注入与回归记录

自行将SensorData.updateReading的上限条件由`reading <= upperLimit`改为`reading < upperLimit`。

JUnit实际运行结果：

- 注入前：12个用例，12通过、0失败。
- 注入后：12个用例，10通过、2失败。
- 失败用例：SensorDataTest.updateReadingAcceptsUpperBoundary、
  ManagerTest.updateReadingDelegatesUpperBoundary。
- 原因：150.0等于量程上限，被错误地当成非法读数。
- 定位：SensorData.java:18的上边界条件。
- 修复：恢复`<=`后全量运行测试，12通过、0失败。

原始控制台输出见baseline-tests.txt、injected-tests.txt、regression-tests.txt。
本次使用自行故障注入练习。
