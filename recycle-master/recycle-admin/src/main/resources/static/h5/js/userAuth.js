// - 微信用户信息授权模块
(function(window) {
    // 定义模块对象
    const UserAuth = {
        // 配置项
        config: {
            storageKey: 'wechatUserInfo',
            // 后台接口地址（请替换为你的实际接口地址）
            api: {
                // 获取微信授权链接接口
                getAuthUrl: '/h5/wxApi/getAuthUrl',
                // 通过code获取用户信息接口
                getUserInfoByCode: '/h5/wxApi/getUserInfo'
            },
            // 微信授权回调页面（需和后台配置一致）
            redirectUri: window.location.origin + '/h5/wxApi/callback'
        },

        // 弹窗DOM元素引用
        modalElements: null,

        /**
         * 初始化授权流程
         */
        init: function(customConfig = {}) {
            // 合并自定义配置
            Object.assign(this.config, customConfig);
            // 页面加载完成后执行
            if (document.readyState === 'complete') {
                this.checkUserInfo();
            } else {
                window.addEventListener('DOMContentLoaded', () => this.checkUserInfo());
            }
        },

        /**
         * 检查本地缓存中的用户信息
         */
        checkUserInfo: function() {
            try {
                // 从localStorage获取用户信息
                const userInfo ={"id":"2","gzhOpenId":"oD11e6bMWeKT6VwgL3INqkbqg8qw", "nickname":"梦醒ノ时分",
                    "avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/PiajxSqBRaEL2bJzIicaAaaXL0DkzP67zWJcJfsticUclvia6sDPpiaK5mUKI54yOJ6HdsB1gbd66n2Y6o04MDW03zjCoY8fzLwNrCbWib8nFiaGC7ibHbNlLzgKGw/132"};
                localStorage.setItem(this.config.storageKey, JSON.stringify(userInfo));

                const userInfoStr = localStorage.getItem(this.config.storageKey);
                // 有缓存则直接返回用户信息
                if (userInfoStr) {
                    const userInfo = JSON.parse(userInfoStr);
                    this.onUserInfoReady(userInfo);
                    return;
                }
                // 检查是否是微信授权回调页面（有code参数）
                const code = this.getUrlParam('code');
                if (code) {
                    // 有code则直接获取用户信息
                    this.getUserInfoByCode(code);
                    return;
                }
                // 无缓存且无code则弹出授权提示
                this.showAuthModal();
            } catch (error) {
                console.error('读取用户信息缓存失败:', error);
                this.showAuthModal();
            }
        },

        /**
         * 创建并显示自定义授权弹窗
         */
        showAuthModal: function() {
            // 防止重复创建弹窗
            if (this.modalElements) {
                this.modalElements.mask.style.display = 'flex';
                return;
            }

            // 1. 创建样式链接（如果未引入）
            if (!document.querySelector('link[href$="userAuth.css"]')) {
                const link = document.createElement('link');
                link.rel = 'stylesheet';
                link.href = 'userAuth.css'; // 请确保路径正确
                document.head.appendChild(link);
            }

            // 2. 创建弹窗DOM
            const mask = document.createElement('div');
            mask.className = 'auth-modal-mask';

            const content = document.createElement('div');
            content.className = 'auth-modal-content';

            const title = document.createElement('div');
            title.className = 'auth-modal-title';
            title.textContent = '授权提示';

            const desc = document.createElement('div');
            desc.className = 'auth-modal-desc';
            desc.textContent = '为了提供更好的服务，需要获取您的微信头像和昵称信息，是否授权？';

            const buttons = document.createElement('div');
            buttons.className = 'auth-modal-buttons';

            const cancelBtn = document.createElement('button');
            cancelBtn.className = 'auth-modal-btn auth-modal-btn-cancel';
            cancelBtn.textContent = '取消';
            cancelBtn.addEventListener('click', () => this.handleCancel());

            const confirmBtn = document.createElement('button');
            confirmBtn.className = 'auth-modal-btn auth-modal-btn-confirm';
            confirmBtn.textContent = '确定';
            confirmBtn.addEventListener('click', () => this.handleConfirm());

            // 组装弹窗
            buttons.appendChild(cancelBtn);
            buttons.appendChild(confirmBtn);
            content.appendChild(title);
            content.appendChild(desc);
            content.appendChild(buttons);
            mask.appendChild(content);
            document.body.appendChild(mask);

            // 保存弹窗引用
            this.modalElements = {
                mask,
                content,
                cancelBtn,
                confirmBtn
            };
        },

        /**
         * 隐藏自定义弹窗
         */
        hideAuthModal: function() {
            if (this.modalElements) {
                this.modalElements.mask.style.display = 'none';
            }
        },

        /**
         * 销毁弹窗
         */
        destroyModal: function() {
            if (this.modalElements) {
                this.modalElements.mask.remove();
                this.modalElements = null;
            }
        },

        /**
         * 处理取消按钮点击
         */
        handleCancel: function() {
            this.hideAuthModal();
            this.closePage();
        },

        /**
         * 处理确定按钮点击
         */
        handleConfirm: function() {
            this.hideAuthModal();
            // 获取微信授权链接并跳转
            this.getWechatAuthUrl();
        },

        /**
         * 调用后台接口获取微信授权链接
         */
        getWechatAuthUrl: async function() {
            try {
                // 显示加载提示
                this.showLoading('正在跳转授权页面...');

                // 调用后台接口获取授权链接
                const response = await this.request({
                    url: this.config.api.getAuthUrl,
                    method: 'GET',
                    params: {redirectUri: encodeURIComponent(this.config.redirectUri)}
                });
                if (response.code === 0 && response.data) {
                    // 跳转到微信授权页面
                    window.location.href = response.data;
                } else {
                    throw new Error(response.msg || '获取授权链接失败');
                }
            } catch (error) {
                console.error('获取微信授权链接失败:', error);
                this.hideLoading();
                this.showToast(error.message || '授权链接获取失败，请重试');
                // 授权失败后关闭页面
                setTimeout(() => this.closePage(), 2000);
            }
        },

        /**
         * 通过code调用后台接口获取用户信息
         * @param {string} code - 微信授权返回的code
         */
        getUserInfoByCode: async function(code) {
            try {
                this.showLoading('正在获取用户信息...');

                const response = await this.request({
                    url: this.config.api.getUserInfoByCode,
                    method: 'GET',
                    params: {code:code}
                });
                if (response.code === 0 && response.data) {
                    // 缓存用户信息
                    const userInfo = response.data;
                    localStorage.setItem(this.config.storageKey, JSON.stringify(userInfo));
                    this.hideLoading();
                    this.onUserInfoReady(userInfo);
                } else {
                    throw new Error(response.msg || '获取用户信息失败');
                }
            } catch (error) {
                console.error('通过code获取用户信息失败:', error);
                this.hideLoading();
                this.showToast(error.message || '用户信息获取失败');
                setTimeout(() => this.closePage(), 2000);
            }
        },

        /**
         * 通用HTTP请求方法
         * @param {Object} options - 请求配置
         */
        request: async function(options) {
            const { url, method = 'GET', params = {}, data = {} } = options;
            // 拼接GET参数
            let fullUrl = url;
            if (method.toUpperCase() === 'GET' && Object.keys(params).length > 0) {
                const searchParams = new URLSearchParams(params);
                fullUrl += (url.includes('?') ? '&' : '?') + searchParams.toString();
            }
            // 构建请求配置
            const fetchOptions = {
                method: method.toUpperCase(),
                headers: {
                    'Content-Type': 'application/json',
                    // 可添加token等请求头
                    // 'Authorization': 'Bearer ' + localStorage.getItem('token')
                },
                credentials: 'include' // 携带cookie，适配后台鉴权
            };
            // POST/PUT等请求添加请求体
            if (['POST', 'PUT', 'PATCH'].includes(fetchOptions.method)) {
                fetchOptions.body = JSON.stringify(data);
            }
            // 发送请求
            const response = await fetch(fullUrl, fetchOptions);
            const result = await response.json();

            if (!response.ok) {
                throw new Error(result.msg || `请求失败(${response.status})`);
            }
            return result;
        },

        /**
         * 获取URL参数
         * @param {string} name - 参数名
         */
        getUrlParam: function(name) {
            const searchParams = new URLSearchParams(window.location.search);
            return searchParams.get(name);
        },

        /**
         * 显示加载提示
         * @param {string} text - 加载文本
         */
        showLoading: function(text = '加载中...') {
            // 简单的加载提示（可根据需求美化）
            let loading = document.getElementById('auth-loading');
            if (!loading) {
                loading = document.createElement('div');
                loading.id = 'auth-loading';
                loading.style.cssText = `
                    position: fixed;
                    top: 50%;
                    left: 50%;
                    transform: translate(-50%, -50%);
                    background: rgba(0,0,0,0.7);
                    color: #fff;
                    padding: 12px 20px;
                    border-radius: 8px;
                    font-size: 14px;
                    z-index: 10000;
                `;
                document.body.appendChild(loading);
            }
            loading.textContent = text;
            loading.style.display = 'block';
        },

        /**
         * 隐藏加载提示
         */
        hideLoading: function() {
            const loading = document.getElementById('auth-loading');
            if (loading) {
                loading.style.display = 'none';
            }
        },

        /**
         * 显示Toast提示
         * @param {string} text - 提示文本
         */
        showToast: function(text) {
            let toast = document.getElementById('auth-toast');
            if (!toast) {
                toast = document.createElement('div');
                toast.id = 'auth-toast';
                toast.style.cssText = `
                    position: fixed;
                    top: 50%;
                    left: 50%;
                    transform: translate(-50%, -50%);
                    background: rgba(0,0,0,0.7);
                    color: #fff;
                    padding: 12px 20px;
                    border-radius: 8px;
                    font-size: 14px;
                    z-index: 10000;
                `;
                document.body.appendChild(toast);
            }
            toast.textContent = text;
            toast.style.display = 'block';
            setTimeout(() => {
                toast.style.display = 'none';
            }, 2000);
        },

        /**
         * 关闭当前页面
         */
        closePage: function() {
            try {
                // 微信内置浏览器
                if (typeof WeixinJSBridge !== 'undefined') {
                    WeixinJSBridge.invoke('closeWindow', {}, function(res) {});
                } else {
                    // 普通浏览器
                    window.close();
                    // 备用方案：跳转到退出页面
                    // window.location.href = '/exit.html';
                }
            } catch (error) {
                console.error('关闭页面失败:', error);
                this.showToast('请手动关闭当前页面');
            }
        },

        /**
         * 用户信息就绪回调（可由外部重写）
         * @param {Object} userInfo - 用户信息对象
         */
        onUserInfoReady: function(userInfo) {
            console.log('用户信息已就绪', userInfo);
        },

        /**
         * 清除用户信息缓存
         */
        clearUserInfo: function() {
            localStorage.removeItem(this.config.storageKey);
            console.log('已清除用户信息缓存');
        }
    };
    // 暴露到全局
    window.UserAuth = UserAuth;
})(window);