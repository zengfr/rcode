---
name: store-mini-app-implementation
overview: 分析门店端PRD需求，参考用户端小程序架构，编写详细的门店端实施文档，涵盖前端小程序页面设计和后端API接口规划，待用户确认后再编码实现。
design:
  styleKeywords:
    - Material Design
    - 绿色环保
    - 简洁专业
    - 卡片式布局
    - 状态标签体系
  fontSystem:
    fontFamily: PingFang SC
    heading:
      size: 18px
      weight: 600
    subheading:
      size: 15px
      weight: 500
    body:
      size: 14px
      weight: 400
  colorSystem:
    primary:
      - "#2E7D32"
      - "#4CAF50"
      - "#1B5E20"
    background:
      - "#F5F5F5"
      - "#FFFFFF"
    text:
      - "#333333"
      - "#666666"
      - "#999999"
    functional:
      - "#FF9800"
      - "#2196F3"
      - "#4CAF50"
      - "#9E9E9E"
      - "#F44336"
todos:
  - id: write-implementation-doc
    content: 编写门店端小程序完整实施文档（docs/store-mini-app-implementation.md），包含架构设计、页面规划、API接口定义、数据流设计、开发规范等，待用户确认后进入编码阶段
    status: completed
  - id: backend-store-api
    content: 新建后端门店端API控制器 StoreAppApiController.java，实现订单列表查询(按storeId+status)、订单详情、门店报价、门店业务数据统计等接口，同时扩展TOrderVehicleMapper增加按门店+状态联合查询方法
    status: completed
    dependencies:
      - write-implementation-doc
  - id: frontend-app-scaffold
    content: 搭建门店端小程序项目骨架：创建app.js/app.json/app.wxss全局配置、项目配置文件、工具函数、Tab图标资源，3Tab导航栏（订单管理/添加信息/我的）
    status: completed
    dependencies:
      - write-implementation-doc
  - id: order-list-and-detail
    content: 实现订单管理模块页面：订单列表页（4状态Tab+数量徽标+卡片式列表）、订单详情页（车辆信息+照片+报价输入+已成交按钮），对接后端API
    status: completed
    dependencies:
      - frontend-app-scaffold
      - backend-store-api
  - id: add-info-pages
    content: 实现添加信息模块页面：车辆信息表单（车架号/车辆类型/车型/电池/多图上传）、电池信息表单（铅酸/锂电池数量+价格），完整表单校验逻辑
    status: completed
    dependencies:
      - frontend-app-scaffold
      - backend-store-api
  - id: mine-page
    content: 实现我的模块页面：门店信息展示（照片/名称/地址/电话/品牌）、业务数据统计（现有车辆款/累计回收款/盈利金额三列数据）、客服电话和在线客服功能
    status: completed
    dependencies:
      - frontend-app-scaffold
      - backend-store-api
---

## 项目概述

为再生资源回收平台开发门店端微信小程序（store-mini-app），面向合作回收门店提供订单报价、车辆电池信息管理、门店数据查看等核心业务功能。门店端与现有用户端（recycle-applet）共用同一后端服务，新增门店端专用API控制器。

## 核心功能模块

### 一、订单列表模块

- **待报价订单（status=1）**：展示待报价订单数量徽标；订单列表含车架号、车辆类型、电池类型、电池数量；点击进入详情页查看完整车辆照片信息，门店填写回收价格后点击"已成交"按钮，订单状态变更为"待打款"（status=2）
- **待打款订单（status=2）**：展示关联车辆信息列表，呈现待打款订单数据
- **已回收订单（status=3）**：展示已完成的车辆回收信息列表
- **已取消订单（status=4）**：展示已取消的订单及取消原因

### 二、添加车辆与电池信息模块

- **车辆信息录入**：车架号（必填）、车辆类型（6/5/4/3电瓶）、具体车型（磷酸铁锂三元锂48V/60V/72V等，部分重点标注红色）、电池类型（铅酸12A/铅酸20A/锂电池）、电池数量（手动输入）
- **车辆照片上传**：正前脸、侧前脸、车架号、电池照、身份证正反面（可从实名认证缓存自动带出）、补充材料照片
- **电池信息**：铅酸电池（4A款，需填数量+价格）、锂电池（如铝60V50A，需填数量+价格）

### 三、我的模块

- **门店信息展示**：门店照片、门店名称、门店地址、营业时间、联系电话、所属品牌
- **业务数据统计**：现有车辆款（现有金额）、累计回收款（累计金额）、盈利金额
- **客服功能**：拨打客服电话、微信小程序在线客服

## 技术选型

### 前端（门店端小程序）

- **框架**：微信小程序原生开发（与用户端保持一致）
- **基础库版本**：3.15.2
- **样式**：复用用户端 app.wxss 全局样式体系（form-container、form-item、required、submit-btn、upload-list 等）
- **尺寸单位**：统一 rpx
- **页面传参**：wx.setStorageSync / wx.getStorageSync 模式（与用户端一致）
- **AppID**：wx4bc8373dba188943（与用户端共用）

### 后端（Java）

- **技术栈**：Spring Boot 3.3.5 + MyBatis 3.0.5 + Apache Shiro + MySQL 8.0
- **新增控制器**：`app_api/store/StoreAppApiController.java`
- **复用现有**：Service（ITStoreService、ITOrderVehicleService）、Mapper（TStoreMapper、TOrderVehicleMapper）、实体（TStore、TOrderVehicle）
- **认证方式**：沿用 wxApi 匿名访问模式，通过 userId / storeId 识别门店身份
- **API前缀**：`/r2Api/storeApp`
- **响应格式**：AjaxResult（code=0成功，code=500错误）、TableDataInfo（分页）

## 实施方案

### 前端实现策略

完全仿照用户端小程序（recycle-applet）的架构模式，复用全局样式和工具方法，构建独立但风格一致的门店端小程序：

- 复制用户端的 `app.wxss`（全局样式类）和 `app.js`（工具方法）到门店端，适配门店端特有的全局配置
- 页面传参采用 `wx.setStorageSync` / `wx.getStorageSync` 模式
- 表单校验采用逐项检查 + `wx.showToast` 提示模式
- 初期采用模拟数据 + 真实API混合方式，逐步替换为全量真实API
- TabBar采用3个Tab（订单管理、添加信息、我的），使用原生TabBar

### 后端实现策略

在现有 Spring Boot 架构中新增门店端专用控制器，最大程度复用现有 Service + Mapper 层：

- 新建 `StoreAppApiController.java` 到 `controller/app_api/store/` 目录
- 复用 `ITOrderVehicleService` 查询门店关联订单（通过 storeId 过滤）
- 复用 `ITStoreService` 查询门店信息和更新业务统计数据
- 为订单列表查询新增按 storeId + status 联合查询的 Mapper 方法
- 门店报价操作：更新订单 offerPrice 字段 + 状态从1→2

### 订单状态流转

```mermaid
stateDiagram-v2
    [*] --> 待报价: 用户下单(status=1)
    待报价 --> 待打款: 门店填写报价并确认(status=2)
    待打款 --> 已成交: 完成打款(status=3)
    待报价 --> 已取消: 取消订单(status=4)
    待打款 --> 已取消: 取消订单(status=4)
```

## 实施细节

### 前端性能注意事项

- 订单列表按 status 分Tab加载，每次仅请求当前Tab数据，避免一次性加载全部订单
- 车辆照片采用懒加载，缩略图模式展示，点击查看大图
- 门店业务数据通过单个聚合API获取，减少请求次数
- 表单图片上传限制单张不超过2MB，总数不超过5张

### 后端性能注意事项

- 订单列表查询按 storeId + status 建立索引，避免全表扫描
- 门店业务数据聚合查询（pendingCount/currentVehicles/totalDealAmount）通过单条SQL统计
- 报价操作使用乐观锁更新（update时带status=1条件），防止并发报价冲突

### 兼容性保持

- 后端新增代码不修改现有 wxApi 接口，确保用户端和H5端不受影响
- 新控制器放在独立目录 `app_api/store/`，与现有 `wxApi/` 物理隔离
- 共用相同的 Service 和 Mapper，仅新增必要的查询方法

## 架构设计

### 系统架构

门店端小程序通过 `/r2Api/storeApp` 与后端新控制器通信，控制器复用现有 Service 和 Mapper 层，操作同一数据库。

```mermaid
graph TD
    A[门店端小程序 store-mini-app] -->|HTTPS| B[Nginx 反向代理]
    B --> C[Spring Boot :8092]
    C --> D[StoreAppApiController /r2Api/storeApp]
    C --> E[OrderApiController /r2Api/order]
    D --> F[ITStoreService]
    D --> G[ITOrderVehicleService]
    E --> G
    F --> H[TStoreMapper]
    G --> I[TOrderVehicleMapper]
    H --> J[(MySQL recycle_platform)]
    I --> J
```

### 模块划分

- **前端页面模块**：order（订单列表+详情）、addInfo（添加车辆电池）、mine（门店信息+业务数据）
- **后端控制器模块**：StoreAppApiController（门店端专用API）
- **数据访问模块**：复用现有 Mapper + 新增storeId+status联合查询

## 目录结构

### 门店端小程序（新建目录）

```
recycle-mini-app/store-mini-app/
├── app.js                          # [NEW] 门店端全局入口，仿照用户端app.js，含工具方法和全局数据
├── app.json                        # [NEW] 门店端全局配置，3Tab(订单管理/添加信息/我的)，原生TabBar
├── app.wxss                        # [NEW] 全局样式，与用户端保持一致
├── project.config.json             # [NEW] 小程序项目配置，appid=wx4bc8373dba188943
├── sitemap.json                    # [NEW] 站点地图配置
├── utils/
│   └── util.js                     # [NEW] 工具函数(formatTime等)，复用用户端代码
├── images/
│   └── tab/                        # [NEW] TabBar图标(订单/添加/我的 各2个状态)
├── pages/
│   ├── login/
│   │   └── login.*                 # [NEW] 门店登录页，微信授权获取openid，关联门店身份
│   ├── order/
│   │   ├── orderList.*             # [NEW] 订单列表页，4个子Tab(待报价/待打款/已回收/已取消)，每Tab显示数量徽标
│   │   └── orderDetail.*           # [NEW] 订单详情页，展示车辆完整信息+照片，填写报价+点击已成交按钮
│   ├── addInfo/
│   │   ├── vehicleForm.*           # [NEW] 车辆信息表单，车架号/车辆类型/具体车型/电池类型/电池数量+多图上传
│   │   └── batteryForm.*           # [NEW] 电池信息表单，铅酸/锂电池数量+价格
│   └── mine/
│       └── mine.*                  # [NEW] 门店信息展示+业务数据统计+客服电话+在线客服
```

### 后端新增/修改文件

```
recycle-master/
├── recycle-admin/src/main/java/com/recycle/web/controller/app_api/store/
│   └── StoreAppApiController.java  # [NEW] 门店端API控制器
│       ├── GET  /r2Api/storeApp/orderList        # 按storeId+status分页查询订单列表
│       ├── GET  /r2Api/storeApp/orderDetail/{id} # 获取订单详情
│       ├── POST /r2Api/storeApp/offerPrice       # 门店报价(更新offerPrice+status→待打款)
│       ├── GET  /r2Api/storeApp/storeInfo/{id}   # 获取门店信息
│       ├── GET  /r2Api/storeApp/storeData/{id}   # 获取门店业务数据(统计聚合)
│       └── POST /r2Api/storeApp/addVehicleInfo   # 门店添加车辆电池信息
├── recycle-system/src/main/resources/mapper/business/
│   └── TOrderVehicleMapper.xml     # [MODIFY] 新增按storeId+status查询的SQL片段
└── recycle-system/src/main/java/com/recycle/business/mapper/
    └── TOrderVehicleMapper.java    # [MODIFY] 新增按storeId+status查询的方法声明
```

## 设计风格

门店端小程序沿用用户端的品牌视觉体系，采用微信小程序原生风格。以绿色（#2E7D32）为主色调，象征环保再生，整体风格简洁专业、操作高效。

## 页面规划

### 页面一：订单管理（Tab主页）

- **顶部状态筛选栏**：4个Tab横向排列（待报价/待打款/已回收/已取消），当前选中Tab高亮绿色，每个Tab右侧显示对应订单数量红色圆形徽标
- **订单列表区域**：白色卡片式列表，每张卡片展示订单号、车架号、车辆类型、电池类型/数量，右侧状态标签（待报价-橙色/待打款-蓝色/已回收-绿色/已取消-灰色）
- **交互**：点击卡片进入订单详情页

### 页面二：添加信息（Tab页）

- **顶部切换栏**：车辆信息 / 电池信息 两个子Tab
- **车辆信息表单**：车架号（必填红色星号标记输入框）+ 车辆类型选择器（6/5/4/3电瓶）+ 具体车型选择器（磷酸铁锂三元锂48V等红色标注项）+ 电池类型选择器（铅酸12A/20A/锂电池）+ 电池数量数字输入 + 照片上传区（正前脸/侧前脸/车架号/电池照/身份证/补充材料各一张）
- **电池信息表单**：铅酸电池区（4A款，数量+价格输入）+ 锂电池区（型号如铝60V50A，数量+价格输入）
- **底部**：绿色提交按钮

### 页面三：我的（Tab页）

- **顶部绿色背景区**：门店照片（圆形头像）+ 门店名称 + 所属品牌标签
- **门店信息卡片**：门店地址、营业时间、联系电话（可点击拨打）
- **业务数据统计**：三列数据展示（现有车辆款金额 / 累计回收款金额 / 盈利金额），数字加粗突出
- **底部功能区**：客服电话（点击拨打）+ 在线客服（打开微信客服会话）

## 代理扩展

### SubAgent

- **code-explorer**
- 用途：在实施阶段遍历用户端小程序代码，提取关键样式文件和工具方法，确保门店端与用户端代码风格高度一致
- 预期结果：获取 app.wxss、app.js、关键页面的完整实现代码作为门店端开发的参考模板

### Skill

- **xlsx**
- 用途：分析 `sql/再生资源回收平台.xlsx` 中的数据库设计文档，验证表结构字段映射关系
- 预期结果：确认 t_order_vehicle、t_store 等核心表的字段定义与实体类一致