Component({
  properties: {
    isOnline: {
      type: Number,
      value: 0
    },
    roleId: {
      type: Number,
      value: null
    },
    onlineText: {
      type: String,
      value: '工作中（点击下线）'
    },
    offlineText: {
      type: String,
      value: '已下线（点击上线）'
    }
  },
  methods: {
    toggle() {
      this.triggerEvent('toggle', { isOnline: this.properties.isOnline });
    }
  }
});
