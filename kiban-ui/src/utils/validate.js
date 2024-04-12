/**
 * Created by PanJiaChen on 16/11/18.
 */

/**
 * @param {string} path
 * @returns {Boolean}
 */
export function isExternal(path) {
  return /^(https?:|mailto:|tel:)/.test(path)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validUsername(str) {
  if (typeof str !== 'string') {
    return false
  }
  if (str.length < 4 || str.length > 20) {
    // 账户长度必须在4到20个字符之间
    return false
  }
  // 只能以字母开头，包含字母数字下划线和连字符4-20位且不以_和-结尾
  return /^[A-Za-z][A-za-z0-9_-]{3,19}(?<!_)(?<!-)$/.test(str)
}

/**
 * @param {string} str
 * @returns {Boolean}
 */
export function validPassword(str) {
  if (typeof str !== 'string') {
    return false
  }
  if (str.length < 6 || str.length > 20) {
    // 账户长度必须在6到20个字符之间
    return false
  }
  /**
   * 正则表达式：验证密码(字母+数字)
   * <p>
   * ^ 匹配一行的开头位置
   * (?![0-9]+$) 预测该位置后面不全是数字
   * (?![a-zA-Z]+$) 预测该位置后面不全是字母
   * [0-9A-Za-z] {8,16} 由8-16位数字或这字母组成
   * $ 匹配行结尾位置
   * 注：(?!x) 是正则表达式的负向零宽断言一种形式，标识预该位置后不是x字符。
   */
  return /^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{6,20}$/.test(str)
}
