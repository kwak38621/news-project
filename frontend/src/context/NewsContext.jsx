import { createContext, useContext, useState, useCallback, useEffect } from 'react';
import { fetchNews, fetchCategories } from '../api';

const NewsContext = createContext(null);

export function NewsProvider({ children }) {
  const [newsList, setNewsList] = useState([]);
  const [categories, setCategories] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [filters, setFilters] = useState({ category: '', region: '', keyword: '' });
  const [darkMode, setDarkMode] = useState(() => localStorage.getItem('darkMode') === 'true');

  useEffect(() => {
    document.body.classList.toggle('dark', darkMode);
    localStorage.setItem('darkMode', darkMode);
  }, [darkMode]);

  const toggleDark = useCallback(() => setDarkMode(prev => !prev), []);

  const loadNews = useCallback(async (params = {}, reset = false) => {
    setLoading(true);
    setError(null);
    try {
      const nextPage = reset ? 0 : page;
      const res = await fetchNews({ ...filters, ...params, page: nextPage, size: 20 });
      const data = res.data;
      setNewsList(reset ? data.content : (prev) => [...prev, ...data.content]);
      setTotalPages(data.totalPages);
      setPage(reset ? 1 : nextPage + 1);
    } catch (e) {
      setError('뉴스를 불러오지 못했습니다.');
    } finally {
      setLoading(false);
    }
  }, [filters, page]);

  const loadCategories = useCallback(async () => {
    try {
      const res = await fetchCategories();
      setCategories(res.data);
    } catch (e) {
      setCategories([]);
    }
  }, []);

  const applyFilters = useCallback((newFilters) => {
    setFilters((prev) => ({ ...prev, ...newFilters }));
    setPage(0);
  }, []);

  return (
    <NewsContext.Provider value={{
      newsList, categories, loading, error,
      page, totalPages, filters,
      loadNews, loadCategories, applyFilters,
      darkMode, toggleDark,
    }}>
      {children}
    </NewsContext.Provider>
  );
}

export function useNews() {
  const ctx = useContext(NewsContext);
  if (!ctx) throw new Error('useNews must be used within NewsProvider');
  return ctx;
}
