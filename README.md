# 开发工具箱插件
这是是一款面向开发者的工具集合插件，专为 IntelliJ IDEA 设计。内部提供了涉及开发的多种小工具，可以方便地提高开发者效率。如有使用有问题，请联系我，联系方式在底部

<img src="./pictures/扫码_搜索联合传播样式-标准色版.png" style="border:2px solid #f4f4f4;border-radius:10px"/>

## 介绍
这是是一款面向开发者的工具集合插件，专为 IntelliJ IDEA 设计。内部提供了涉及开发的多种小工具，可以方便地提高开发者效率。

## 项目截图

| ![输入图片说明](pictures/img.png)   | ![输入图片说明](pictures/img_1.png) | ![输入图片说明](pictures/img_2.png) |
|-------------------------------|-------------------------------|-------------------------------|
| ![输入图片说明](pictures/img_3.png) |                               |                               |

## 开发指南

### 运行项目

要运行和测试插件，您可以使用以下命令：

```bash
./gradlew runIde
```
这将启动一个独立的 IntelliJ IDEA 实例，并自动安装您的插件以供测试。
如果您遇到任何与 Gradle 兼容性相关的问题，可以尝试添加 --no-daemon 参数：

```
./gradlew runIde --no-daemon
```

### 打包项目

### 构建插件

要构建插件，您可以使用以下命令：

```
./gradlew buildPlugin
```
构建完成后，插件的 ZIP 包将位于 build/distributions 目录中，例如 ToolsBox-1.5.1.zip。
如果您只想构建插件 JAR 文件而不打包成 ZIP，可以使用：

```
./gradlew jar
```

生成的 JAR 文件将位于 build/libs 目录中。

### 发布插件

要发布插件到 JetBrains Marketplace，配置好环境变量后运行：

```
./gradlew publishPlugin
```

需要设置以下环境变量：
- CERTIFICATE_CHAIN - 证书链
- PRIVATE_KEY - 私钥
- PRIVATE_KEY_PASSWORD - 私钥密码
- PUBLISH_TOKEN - 发布令牌

#### 作者的其他项目
- [友你](https://sj.qq.com/appdetail/com.youni.mobile) 友你是一款征婚交友APP,在这里,你可以把你的真实信息登记下来,系统会根据您的信息,为您匹配最合适的TA,友你集交友、恋爱于一身，通过在线匹配，解决陌生人社交破冰难题，打造更真实的恋爱社区。
- [友圈](https://sj.qq.com/appdetail/com.youquan.mobile) 友圈是一款基于圈子交友的社区交友软件，被广大年轻人所青睐，在这里有着你所感兴趣的方方面面，应用内拥有生活、游戏、元宇宙、二次元、娱乐、绘画、设计、文学、时尚等多个领域，上千种兴趣标签，给你丰富的吐槽空间，在这里你可以吐槽生活中的不愉快，也可以针对时事新闻发表自己的观点。
- [一木林（已开源）](https://sj.qq.com/appdetail/com.yimulin.mobile) [开源版本](https://github.com/dxmwl/Yimulin)这是一款多功能工具类应用，因为 一木林 体积十分小巧而功能却又非常的完善强大，使它风评很高。
- [天天省钱（计划开源）](https://sj.qq.com/appdetail/com.ttsq.mobile) 优惠券，优惠劵，优惠，淘宝优惠券，返利优惠券，返利网，拼多多优惠券，饿了么红包，外卖红包优惠劵，淘趣购物返利优惠券，省钱就选天天省钱。 专注于淘宝优惠券的购物APP，超级折扣超级优惠，省钱20%以上。
- [青果短剧（已开源）](https://github.com/dxmwl/qg_android) 这是一个免费观看短剧、短视频的开源项目，供大家免费学习使用
- [小蜜蜂传包（已开源）](https://github.com/dxmwl/new_bee_upload_app) 一键上传Apk到多个应用市场，开源，免费
- [应用内更新（已开源）](https://github.com/dxmwl/update_app_online) 几行代码实现应用内更新功能
-
#### 联系开发者
欢迎加入开发者交流群，可加我微信:dxmcpjl,加好友备注"ToolsBox",否则可能无法添加好友,如果本项目对您的业务有所帮助，欢迎对本项目进行资助，我将对本项目进行持续维护

如果您有开发类的需求，可以随时联系我，我擅长Android、Java等开发，可以以个人或公司名义接单，提供靠谱的开发服务。

| ![输入图片说明](pictures/6f4e4459ef7777c93b1e6ad351e2d96.png) | ![输入图片说明](pictures/751b466d70425e942fd25318c4c68b6.png) | ![输入图片说明](pictures/dd1fae18c9c1bf30d50070e951dfe39.png) | ![输入图片说明](pictures/54a5061995e4cd45dbc2be36e4dd8d0.png) |
|-------------------------------------------------------|---------------------------------------------------------|---------------------------------------------------------|---------------------------------------------------------|

## 写在最后
撸码不易，欢迎点赞对我进行鼓励，点赞越多，优化越快
