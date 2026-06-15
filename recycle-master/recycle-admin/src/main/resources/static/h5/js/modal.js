// 带分隔线+多主题+图标+自动关闭的极简提示框封装（含倒计时功能）
class SimpleModal {
    /**
     * 构造函数
     * @param {string} title - 提示框标题
     * @param {string} content - 提示框内容
     * @param {string} theme - 主题类型：success/error/warning/default
     * @param {number} autoClose - 自动关闭时间(毫秒)，0表示不自动关闭
     */
    constructor(title = '提示', content = '操作提示', theme = 'default', autoClose = 0) {
        this.title = title;
        this.content = content;
        this.theme = ['success', 'error', 'warning', 'default'].includes(theme) ? theme : 'default';
        this.autoClose = autoClose;
        this.autoCloseTimer = null;
        this.countdownTimer = null; // 新增：倒计时定时器
        this.remainingTime = autoClose; // 新增：剩余时间（毫秒）
        this.init();
    }

    // 初始化：创建样式、DOM、绑定事件
    init() {
        this.createStyle();
        this.createDOM();
        this.bindEvents();
    }

    // 创建弹窗样式（新增倒计时样式）
    createStyle() {
        if (document.getElementById('simple-modal-style')) return;

        const style = document.createElement('style');
        style.id = 'simple-modal-style';
        style.innerHTML = `
            /* 原有样式保持不变 */
            .simple-modal-overlay {
                position: fixed;
                top: 0;
                left: 0;
                width: 100%;
                height: 100%;
                background: rgba(0, 0, 0, 0.5);
                display: none;
                justify-content: center;
                align-items: center;
                z-index: 9999;
            }

            .simple-modal-container {
                width: 80%;
                max-width: 400px;
                background: #fff;
                border-radius: 8px;
                box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
                overflow: hidden;
            }

            .simple-modal-header {
                padding: 10px 20px;
                font-size: 18px;
                font-weight: 600;
                display: flex;
                align-items: center;
                gap: 8px;
            }

            .simple-modal-content {
                padding: 15px 10px 5px 10px; /* 调整内边距为倒计时留出空间 */
                font-size: 15px;
                color: #666;
                text-align: center;
                line-height: 1.6;
            }

            /* 新增：倒计时样式 */
            .simple-modal-countdown {
                color: #999;
                font-size: 13px;
                text-align: center;
                padding: 5px 10px 25px;
            }

            .simple-modal-divider {
                height: 1px;
                background: #dfdfdf;
                margin: 0;
            }

            .simple-modal-footer {
                padding: 10px 20px;
                text-align: right;
                border-top:1px solid #dfdfdf;
            }

            .simple-modal-close {
                padding: 6px 16px;
                background: #f5f5f5;
                border: none;
                border-radius: 4px;
                cursor: pointer;
                font-size: 14px;
                transition: background 0.2s;
            }

            .simple-modal-close:hover {
                background: #e5e5e5;
            }

            .simple-modal-theme-success .simple-modal-header {
                color: #52c41a;
            }

            .simple-modal-theme-error .simple-modal-header {
                color: #ff4d4f;
            }

            .simple-modal-theme-warning .simple-modal-header {
                color: #faad14;
            }

            .simple-modal-theme-default .simple-modal-header {
                color: #1890ff;
            }

            .simple-modal-icon {
                width: 20px;
                height: 20px;
                display: inline-block;
            }

            .simple-modal-icon-success {
                background: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1024 1024'%3E%3Cpath fill='%2352c41a' d='M512 64C264.6 64 64 264.6 64 512s200.6 448 448 448 448-200.6 448-448S759.4 64 512 64zm193.5 301.7l-210.8 292a31.8 31.8 0 0 1-51.7 0L318.5 484.9c-3.8-5.3 0-12.7 6.5-12.7h46.9c10.2 0 19.9 4.9 25.9 12.9l71.2 98.8 157.2-218c6-8.3 15.6-13.1 25.9-13.1H700c6.5 0 10.3 7.4 6.5 12.7z'%3E%3C/path%3E%3C/svg%3E") center/cover no-repeat;
            }

            .simple-modal-icon-error {
                background: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1024 1024'%3E%3Cpath fill='%23ff4d4f' d='M512 64C264.6 64 64 264.6 64 512s200.6 448 448 448 448-200.6 448-448S759.4 64 512 64zm165.4 618.2l-43.6 43.6c-4.7 4.7-12.3 4.7-17 0L512 617.4l-104.8 108.4c-4.7 4.7-12.3 4.7-17 0l-43.6-43.6c-4.7-4.7-4.7-12.3 0-17l108.4-104.8-108.4-104.8c-4.7-4.7-4.7-12.3 0-17l43.6-43.6c4.7-4.7 12.3-4.7 17 0l104.8 108.4 104.8-108.4c4.7-4.7 12.3-4.7 17 0l43.6 43.6c4.7 4.7 4.7 12.3 0 17L617.4 512l108.4 104.8c4.7 4.7 4.7 12.3 0 17z'%3E%3C/path%3E%3C/svg%3E") center/cover no-repeat;
            }

            .simple-modal-icon-warning {
                background: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1024 1024'%3E%3Cpath fill='%23faad14' d='M512 64C264.6 64 64 264.6 64 512s200.6 448 448 448 448-200.6 448-448S759.4 64 512 64zm-32 232c0-4.4 3.6-8 8-8h48c4.4 0 8 3.6 8 8v272c0 4.4-3.6 8-8 8h-48c-4.4 0-8-3.6-8-8V296zm32 440c-26.5 0-48-21.5-48-48s21.5-48 48-48 48 21.5 48 48-21.5 48-48 48z'%3E%3C/path%3E%3C/svg%3E") center/cover no-repeat;
            }

            .simple-modal-icon-default {
                background: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 1024 1024'%3E%3Cpath fill='%231890ff' d='M512 64C264.6 64 64 264.6 64 512s200.6 448 448 448 448-200.6 448-448S759.4 64 512 64zm0 820c-205.4 0-372-166.6-372-372s166.6-372 372-372 372 166.6 372 372-166.6 372-372 372z'%3E%3C/path%3E%3Cpath fill='%231890ff' d='M484 588c0 4.4 3.6 8 8 8h64c4.4 0 8-3.6 8-8v-48c0-4.4-3.6-8-8-8h-64c-4.4 0-8 3.6-8 8v48zM512 456c-22.1 0-40 17.9-40 40v64c0 22.1 17.9 40 40 40s40-17.9 40-40v-64c0-22.1-17.9-40-40-40z'%3E%3C/path%3E%3C/svg%3E") center/cover no-repeat;
            }
        `;
        document.head.appendChild(style);
    }

    // 创建弹窗DOM结构（新增倒计时元素）
    createDOM() {
        this.overlay = document.createElement('div');
        this.overlay.className = `simple-modal-overlay simple-modal-theme-${this.theme}`;

        const container = document.createElement('div');
        container.className = 'simple-modal-container';

        const header = document.createElement('div');
        header.className = 'simple-modal-header';
        const icon = document.createElement('span');
        icon.className = `simple-modal-icon simple-modal-icon-${this.theme}`;
        const titleText = document.createElement('span');
        titleText.textContent = this.title;
        header.appendChild(icon);
        header.appendChild(titleText);

        const divider = document.createElement('div');
        divider.className = 'simple-modal-divider';

        // 内容区域容器
        const contentContainer = document.createElement('div');

        // 原有内容元素
        const content = document.createElement('div');
        content.className = 'simple-modal-content';
        content.textContent = this.content;

        // 新增：倒计时元素
        this.countdownEl = document.createElement('div');
        this.countdownEl.className = 'simple-modal-countdown';
        this.countdownEl.style.display = this.autoClose > 0 ? 'block' : 'none'; // 自动关闭时才显示

        // 组装内容区域
        contentContainer.appendChild(content);
        contentContainer.appendChild(this.countdownEl);

        const footer = document.createElement('div');
        footer.className = 'simple-modal-footer';
        const closeBtn = document.createElement('button');
        closeBtn.className = 'simple-modal-close';
        closeBtn.textContent = '关闭';
        this.closeBtn = closeBtn;
        footer.appendChild(closeBtn);

        container.appendChild(header);
        container.appendChild(divider);
        container.appendChild(contentContainer); // 使用新的内容容器
        // container.appendChild(footer);
        this.overlay.appendChild(container);

        document.body.appendChild(this.overlay);
    }

    // 绑定事件（保持不变）
    bindEvents() {
        this.closeBtn.addEventListener('click', () => {
            this.hide();
        });

        this.overlay.addEventListener('click', (e) => {
            if (e.target === this.overlay) {
                this.hide();
            }
        });
    }

    // 显示提示框（新增倒计时逻辑）
    show() {
        this.overlay.style.display = 'flex';

        if (this.autoClose > 0) {
            // 清除可能存在的定时器
            if (this.countdownTimer) clearInterval(this.countdownTimer);

            // 初始化剩余时间
            this.remainingTime = this.autoClose;
            this.updateCountdownText();

            // 启动倒计时定时器（每秒更新一次）
            this.countdownTimer = setInterval(() => {
                this.remainingTime -= 1000;
                this.updateCountdownText();

                // 时间到关闭弹窗
                if (this.remainingTime <= 0) {
                    this.hide();
                }
            }, 1000);

            // 启动自动关闭定时器
            this.autoCloseTimer = setTimeout(() => {
                this.hide();
            }, this.autoClose);
        }
    }

    // 新增：更新倒计时显示文本
    updateCountdownText() {
        if (this.autoClose > 0 && this.countdownEl) {
            const seconds = Math.ceil(this.remainingTime / 1000);
            this.countdownEl.textContent = `将在 ${seconds} 秒后自动关闭`;
        }
    }

    // 隐藏提示框（新增清除倒计时定时器）
    hide() {
        if (this.autoCloseTimer) {
            clearTimeout(this.autoCloseTimer);
            this.autoCloseTimer = null;
        }

        // 清除倒计时定时器
        if (this.countdownTimer) {
            clearInterval(this.countdownTimer);
            this.countdownTimer = null;
        }

        this.overlay.style.display = 'none';
    }

    // 销毁弹窗（保持不变）
    destroy() {
        this.hide();
        if (this.overlay && this.overlay.parentNode) {
            this.overlay.parentNode.removeChild(this.overlay);
        }
    }
}

// 全局调用方法保持不变
window.showSimpleModal = function(title, content, theme, autoClose) {
    const modal = new SimpleModal(title, content, theme, autoClose);
    modal.show();
    return modal;
};

window.showAutoCloseMsg = function(title, content, theme, autoClose = 2000) {
    const modal = new SimpleModal(title, content, theme, autoClose);
    modal.show();
    return modal;
};

window.showSuccessMsg = function(content, autoClose = 2000) {
    return window.showAutoCloseMsg("成功", content, 'success', autoClose);
};

window.showErrorMsg = function(content, autoClose = 2000) {
    return window.showAutoCloseMsg("失败", content, 'error', autoClose);
};

window.showWarningMsg = function(content, autoClose = 2000) {
    return window.showAutoCloseMsg("提示", content, 'warning', autoClose);
};

window.showDefaultAutoClose = function(content, autoClose = 2000) {
    return window.showAutoCloseMsg("提示", content, 'default', autoClose);
};