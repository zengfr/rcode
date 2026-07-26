const formatTime = date => {
  const year = date.getFullYear()
  const month = date.getMonth() + 1
  const day = date.getDate()
  const hour = date.getHours()
  const minute = date.getMinutes()
  const second = date.getSeconds()
  return `${[year, month, day].map(formatNumber).join('/')} ${[hour, minute, second].map(formatNumber).join(':')}`
}

const formatNumber = n => {
  n = n.toString()
  return n[1] ? n : `0${n}`
}

/**
 * 统一请求方法，设置默认超时时�?
 * @param {Object} options - wx.request 参数（不�?timeout�?
 * @param {number} [timeout=10000] - 超时时间（毫秒），默�?10 �?
 */
const request = (options, timeout = 10000) => {
  return app.request(Object.assign({ timeout }, options))
}

module.exports = { formatTime, request }
