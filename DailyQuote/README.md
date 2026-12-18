# 每日佳句（Android）

简约文艺风的 Android 桌面小组件工程。应用数据保存在手机本地，不需要注册账号或联网。

## 功能
- 添加佳句、作者/出处和分类
- 本地保存与查看收藏列表
- 桌面小组件展示当天佳句
- 应用内手动更换今日佳句
- 每日约 8:00 发出提醒通知
- 重启手机后重新安排每日提醒

## 构建 APK（无需在本地安装 Android Studio）

本项目提供完整源码和 GitHub Actions 构建配置。**当前下载的 ZIP 是源码，不是 APK**；需要通过下面步骤在线编译，生成可安装的 `app-debug.apk`。

1. 登录 GitHub，创建一个新的空仓库（例如 `DailyQuote`）。
2. 解压本 ZIP，把里面的所有文件和隐藏目录 `.github` 一起上传到仓库根目录。上传时不要漏掉 `.github/workflows/build-apk.yml`。
3. 打开仓库顶部的 **Actions** 页面。如果 GitHub 提示启用 Actions，请先启用。
4. 左侧选择 **Build Android APK**，点击 **Run workflow**，再点击绿色的 **Run workflow**。
5. 等待任务完成（绿色勾号）。打开该次运行页面，滚动到 **Artifacts**，下载 `DailyQuote-debug-apk`。
6. 解压下载的 Artifact，得到 `app-debug.apk`。把它传到荣耀手机，点击安装；如果系统询问是否允许此来源安装应用，请按系统提示授权。
7. 首次打开应用时允许通知。回到桌面，长按空白处，进入“窗口小工具/服务卡片”，找到“每日佳句”并添加。

## 技术配置
- applicationId：`com.example.dailyquote`
- compileSdk：36
- targetSdk：35
- minSdk：26
- Java：17
- Gradle：8.11.1
- Android Gradle Plugin：8.10.1

## 重要说明
- Debug APK 可供个人安装测试；不是应用商店发布用的正式签名版本。
- 每日提醒采用非精确重复闹钟，Android/荣耀系统可能因省电策略延迟通知。请允许通知，并检查应用的后台运行/电池优化设置。
- 第一次安装后需要手动把桌面小组件添加到桌面。
- 本项目尚未在荣耀60超级版真机上完成兼容性测试；桌面入口名称和样式可能随荣耀桌面版本有所不同。
