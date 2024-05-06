import { getCaptcha, getInfo, getSysInfo, login, logout } from '@/api/auth/auth'
import { getToken, removeToken, setToken } from '@/utils/auth'
import { resetRouter } from '@/router'

const getDefaultState = () => {
  return {
    token: getToken(),
    name: '',
    avatar: '',
    roles: [],
    menus: []
  }
}

const state = getDefaultState()

const mutations = {
  RESET_STATE: (state) => {
    Object.assign(state, getDefaultState())
  },
  // token
  SET_TOKEN: (state, token) => {
    state.token = token
  },
  // 名称
  SET_NAME: (state, name) => {
    state.name = name
  },
  // 头像
  SET_AVATAR: (state, avatar) => {
    state.avatar = 'data:image/png;base64,' + avatar
  },
  // 角色
  SET_ROLES: (state, roles) => {
    state.roles = roles
  },
  // 菜单
  SET_MENUS: (state, menus) => {
    state.menus = menus
  }
}

const actions = {
  // getCaptcha
  getCaptcha() {
    return new Promise((resolve, reject) => {
      getCaptcha().then(response => {
        const { body } = response
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },
  // getSysInfo
  getSysInfo() {
    return new Promise((resolve, reject) => {
      getSysInfo().then(response => {
        const { body } = response
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },
  // user login
  login({ commit }, userInfo) {
    const { username, password, userKey, code } = userInfo
    return new Promise((resolve, reject) => {
      login({
        account: username.trim(),
        password: password,
        loginType: 1,
        userKey: userKey,
        code: code
      }).then(response => {
        const { body } = response
        commit('SET_TOKEN', body.authorization)
        setToken(body.authorization)
        resolve()
      }).catch(error => {
        reject(error)
      })
    })
  },

  // get user info
  getInfo({ commit, state }) {
    return new Promise((resolve, reject) => {
      getInfo(state.token).then(response => {
        const { body } = response
        if (!body) {
          reject('Verification failed, please Login again.')
        }
        const { roles, userName, avatar, menus } = body
        // roles must be a non-empty array
        if (!roles || roles.length <= 0) {
          reject('getInfo: roles must be a non-null array!')
        }
        commit('SET_ROLES', roles)
        commit('SET_NAME', userName)
        commit('SET_AVATAR', avatar)
        commit('SET_MENUS', menus)
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },

  // user logout
  logout({ commit, state }) {
    return new Promise((resolve, reject) => {
      logout(state.token).then(() => {
        removeToken() // must remove  token  first
        resetRouter()
        commit('RESET_STATE')
        resolve()
      }).catch(error => {
        reject(error)
      })
    })
  },

  // remove token
  resetToken({ commit }) {
    return new Promise(resolve => {
      removeToken() // must remove  token  first
      commit('RESET_STATE')
      resolve()
    })
  }
}

export default {
  namespaced: true,
  state,
  mutations,
  actions
}

