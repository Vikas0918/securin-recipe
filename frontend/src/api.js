import axios from 'axios'

const api = axios.create({ baseURL: 'http://localhost:8080' })

export const fetchRecipes = async (page = 1, limit = 15) => {
  const { data } = await api.get(`/api/recipes`, { params: { page, limit } })
  return data
}

export const searchRecipes = async (params) => {
  const { data } = await api.get(`/api/recipes/search`, { params })
  return data
}
