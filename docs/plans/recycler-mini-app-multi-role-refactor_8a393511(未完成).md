---
name: recycler-mini-app-multi-role-refactor
overview: 将现有仅包含回收员功能的 recycler-mini-app 重构为同时支持回收员、业务员、清运人员三个角色的统一小程序，通过角色检测和动态路由实现合理结构，再补充业务员和清运人员缺失功能。
todos:
  - id: backend-salesman-field
    content: 后端：TSalesman 领域模型增加 isOnline 字段，同步更新数据库表、Mapper XML 和 Param 类
    status: pending
  - id: backend-salesman-api
    content: 后端：新建 SalesmanAppApiController，提供业务员移动端接口（个人信息、在线状态、门店审核列表、业务数据统计）
    status: pending
    dependencies:
      - backend-salesman-field
  - id: backend-transport-api
    content: 后端：新建 TransportStaffAppApiController，提供清运人员移动端接口（个人信息、在线状态、清运任务列表/接取/完成、业务数据统计）
    status: pending
  - id: frontend-app-refactor
    content: 前端重构 app.js：新增角色路由机制（roleType 缓存、getApiPrefix 方法、角色信息加载）；app.json 注册新页面、标题改为通用"回收平台工作台"
    status: pending
  - id: frontend-mine-refactor
    content: 前端重构 mine 页面：根据 roleType 条件渲染三种角色的个人信息、业务数据及上下线切换
    status: pending
    dependencies:
      - frontend-app-refactor
  - id: frontend-salesman-home-order
    content: 前端新增业务员功能：home 页门店审核列表（待审核/已通过/已拒绝）及业务数据模块
    status: pending
    dependencies:
      - frontend-app-refactor
      - backend-salesman-api
  - id: frontend-transport-home-order
    content: 前端新增清运人员功能：home 页待清运任务列表、order 页清运中/已清运任务及接取/完成操作
    status: pending
    dependencies:
      - frontend-app-refactor
      - backend-transport-api
---

## 用户需求

将现有 `recycler-mini-app` 微信小程序从仅支持"回收员"单一角色，重构为同时支持"回收员 + 业务员 + 清运人员"三角色共存的统一工作台小程序。

## 产品概述

三个角色共用一个小程序，用户在首次使用时绑定对应身份（回收员/业务员/清运人员），系统根据角色展示不同的首页、订单和业务数据。角色可手动切换。共享相同的 TabBar 结构（首页/订单/我的）、客服电话、在线客服等基础能力。

## 核心功能

### 三角色共用能力

- 绑定角色身份（输入 userId 查询角色信息）
- 上线/下线状态切换
- 业务数据统计面板
- 客服电话 + 微信在线客服

### 回收员功能（已有，保持）

- 首页：电动车回收门店列表 + 废品回收待接单列表
- 订单：全部/电动车/废品订单列表及详情，接单/取消/完成回收操作
- 我的：回收员基本信息、累计回收数/佣金统计

### 业务员功能（新增）

- 首页：负责门店审核列表（待审核/已通过/已拒绝）
- 业务数据：负责门店数量、累计佣金统计及明细
- 我的：业务员基本信息、上下线切换

### 清运人员功能（新增）

- 首页：待清运任务列表
- 订单：清运中、已清运任务列表
- 业务数据：累计清运数统计
- 我的：清运人员基本信息、上下线切换

## 技术选型

- **前端框架**: 微信小程序原生框架（与现有项目一致）
- **后端框架**: Spring Boot 2.x + MyBatis（与现有项目一致）
- **数据持久化**: 小程序端使用 wx.getStorageSync/setStorageSync 缓存角色信息

## 实现方案

### 核心架构决策：角色路由模式

在单一小程序内实现多角色共存的推荐方案是 **角色路由模式**，理由如下：

1. **代码复用最大化**: 三个角色共享 app.js 的基础工具方法、API 请求封装、UI 样式
2. **用户体验统一**: 同一个小程序入口，角色切换无需跳出
3. **维护成本低**: 一套代码，按角色条件渲染，避免维护三个独立小程序
4. **后端一致性强**: 共享同一 domain 和 urlBase

**角色路由流程**:

```mermaid
flowchart TD
    A[小程序启动] --> B[读取缓存 roleType]
    B --> C{roleType 存在?}
    C -->|是| D[设置 globalData.roleType<br/>加载对应角色数据]
    C -->|否| E[展示角色选择页]
    E --> F[用户输入 userId]
    F --> G{查询角色信息}
    G -->|存在 recycler| H[绑定为回收员]
    G -->|存在 salesman| I[绑定为业务员]
    G -->|存在 transportStaff| J[绑定为清运人员]
    G -->|都不存在| K[提示无对应角色]
    H --> L[缓存 roleType='recycler' + 角色信息]
    I --> L
    J --> L
    L --> D
    D --> M[根据 roleType 渲染对应首页]
```

### 前端架构重构

**app.js 重构**

- globalData 新增: `roleType` (recycler/salesman/transport), `roleInfo`, `roleId`
- 将现有 `recyclerId` 重构为通用的 `roleId`
- 新增角色缓存 key: `userRole`
- 新增 `getApiPrefix()` 方法根据角色返回不同 API 路径:
- recycler -> `/recyclerApp`
- salesman -> `/salesmanApp`
- transport -> `/transportApp`

**页面结构重组**

- 每个 tab 页面（home/order/mine）根据 `roleType` 条件渲染不同内容块
- 回收员的现有页面（storeDetail, wasteOrderDetail）保留在 home 子目录
- 业务员专属页面新增 `home/reviewList`
- 清运人员专属页面新增 `home/transportTaskList`, `order/transportTask`

**app.json 页面注册**

- 新增: `pages/home/reviewList`, `pages/home/transportTaskList`, `pages/order/transportTask`
- 保留所有回收员现有页面
- 导航标题改为通用"回收平台工作台"

### 后端架构

**新增 Controller: TransportStaffAppApiController**

- 路径: `recycle-admin/src/main/java/com/recycle/web/controller/app_api/transport/TransportStaffAppApiController.java`
- API prefix: `/r2Api/transportApp`
- 接口列表:
- `GET /transportInfo/{userId}` - 根据用户ID获取清运人员信息
- `POST /updateOnlineStatus` - 切换在线状态
- `GET /transportData/{transportStaffId}` - 业务数据统计
- `GET /transportTaskList` - 清运任务列表（按状态筛选：1待清运/2清运中/3已清运）
- `POST /acceptTask` - 接取清运任务 (1->2)
- `POST /completeTask` - 完成清运任务 (2->3)

**扩展 Controller: SalesmanAppApiController** (新建)

- 路径: `recycle-admin/src/main/java/com/recycle/web/controller/app_api/salesman/SalesmanAppApiController.java`
- API prefix: `/r2Api/salesmanApp`
- 接口列表:
- `GET /salesmanInfo/{userId}` - 根据用户ID获取业务员信息
- `POST /updateOnlineStatus` - 切换在线状态（需扩展 TSalesman 领域模型增加 isOnline 字段）
- `GET /salesmanData/{salesmanId}` - 业务数据统计（负责门店数、佣金明细）
- `GET /storeReviewList` - 门店审核列表（待审核/已通过/已拒绝，按 salesmanId 筛选其负责的门店）

### 数据库变更

- TSalesman 表增加 `is_online` 字段（tinyint, 0否1是），与回收员、清运人员保持一致

### 关键实现细节

**性能优化**:

- 角色信息使用缓存策略：app 启动时从 Storage 恢复，避免重复请求
- 业务数据页面 onShow 时刷新，避免 onLoad 重复加载
- 清运任务列表分页加载，与现有回收员订单列表模式一致

**向后兼容**:

- 现有回收员功能的所有页面路径、API 调用、缓存 key 保持不变
- 仅在 app.js 层面增加角色分支判断，不破坏现有代码
- 现有 `recyclerInfo` 缓存保留，新增 `userRole` 缓存

**日志与错误处理**:

- 复用现有 app.successTip / app.errorTip / app.loading / app.hideLoading
- API 请求失败统一在 fail 回调中处理，避免页面崩溃