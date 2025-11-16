import axios from 'axios'
import config from './configuration.json'

const api = axios.create({ baseURL: config.baseUrl })

export function register(email: string, password: string, confirmPassword: string) {
  return api.post('/auth/register', { email, password, confirmPassword })
}

export function login(email: string, password: string) {
  return api.post('/auth/login', { email, password })
}

export default api