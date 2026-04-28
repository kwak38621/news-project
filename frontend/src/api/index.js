import axios from 'axios';

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
  timeout: 10000,
});

export const fetchNews = (params) => api.get('/news', { params });
export const fetchNewsById = (id) => api.get(`/news/${id}`);
export const fetchNewsSummary = (id) => api.get(`/news/${id}/summary`);
export const fetchCategories = () => api.get('/categories');
export const fetchPopularNews = () => api.get('/news/popular');
