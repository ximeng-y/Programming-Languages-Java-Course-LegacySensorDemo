# LegacySensorDemo

程序设计语言（Java）实验四：调试、单元测试与版本迭代。

按指导书补充实验用代码，包含 `SensorData`、`Manager`、`TestDriver`。
初始版本用于复现构造赋值、读数校验、状态显示和字段封装问题。
各阶段的代码与实际运行记录保存在 Git 提交中。

## 目录

- `src/`：传感器类、管理类和演示入口。
- `test/`：JUnit 测试。
- `evidence/`：输出基准及实验记录。

使用 JDK 21，测试使用 JUnit 5.11.4。

## 运行测试

在项目目录使用 PowerShell 执行：

```powershell
.\run-tests.ps1
```

脚本读取 `JDK_21` 环境变量，也可以用 `-JdkHome` 指定 JDK 目录。
首次执行从 Maven Central 下载一个 JUnit 独立测试包。
编译产物、测试包和 XML 报告存放在 `.XMTEMP/`，不提交到 Git。
源代码使用 Java 标准库。

## 调试与版本记录

初始提交保留缺陷代码；`evidence/debugging.txt` 记录 jdb 断点、单步及变量观察。
后续提交分别记录代码修复、JUnit 用例、故障注入和修复后的回归。
故障注入把读数上限判断的 `<=` 改成 `<`，由上边界测试发现问题。
实验报告、记录图和个人信息不提交到 Git。
