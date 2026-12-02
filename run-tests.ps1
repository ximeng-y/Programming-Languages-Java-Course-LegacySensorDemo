param(
    [string]$JdkHome = $env:JDK_21
)

$ErrorActionPreference = "Stop"
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
[Console]::OutputEncoding = $OutputEncoding

# 使用JDK和单个JUnit测试包，编译及下载文件放入临时目录。
if (-not $JdkHome) {
    throw "Please set JDK_21 or pass -JdkHome."
}
$temp = Join-Path $PSScriptRoot ".XMTEMP"
$classes = Join-Path $temp "classes"
$reports = Join-Path $temp "reports"
$jar = Join-Path $temp "junit-platform-console-standalone-1.11.4.jar"
New-Item -ItemType Directory -Force -Path $classes, $reports | Out-Null
if (-not (Test-Path -LiteralPath $jar)) {
    Invoke-WebRequest -Uri "https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar" -OutFile $jar
}

# 编译源代码和测试类，再运行整个测试套件。
$sources = Get-ChildItem -LiteralPath (Join-Path $PSScriptRoot "src"), (Join-Path $PSScriptRoot "test") -Filter "*.java" |
    ForEach-Object { $_.FullName }
& (Join-Path $JdkHome "bin\javac.exe") -encoding UTF-8 -g -cp $jar -d $classes @sources
if ($LASTEXITCODE -ne 0) {
    exit $LASTEXITCODE
}
& (Join-Path $JdkHome "bin\java.exe") "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" "-Dstderr.encoding=UTF-8" `
    -jar $jar execute --class-path $classes --scan-class-path --disable-banner --disable-ansi-colors `
    --details tree --reports-dir $reports
exit $LASTEXITCODE
