import { useEffect, useCallback } from 'react';
import { useNavigate } from 'react-router-dom';
import { useNews } from '../context/NewsContext';
import { useBookmark } from '../context/BookmarkContext';
import { useIntersectionObserver } from '../hooks/useIntersectionObserver';
import CategoryTab from '../components/CategoryTab';
import RegionFilter from '../components/RegionFilter';
import SearchBar from '../components/SearchBar';
import NewsCard from '../components/NewsCard';
import SkeletonCard from '../components/SkeletonCard';
import PopularNews from '../components/PopularNews';

export default function HomePage() {
  const { newsList, categories, loading, error, totalPages, page, filters, loadNews, loadCategories, applyFilters, darkMode, toggleDark } = useNews();
  const navigate = useNavigate();
  const { bookmarks } = useBookmark();

  useEffect(() => {
    loadCategories();
  }, []);

  useEffect(() => {
    loadNews({}, true);
  }, [filters]);

  const handleLoadMore = useCallback(() => {
    if (page < totalPages) loadNews();
  }, [page, totalPages, loadNews]);

  const sentinelRef = useIntersectionObserver(handleLoadMore, !loading && page < totalPages);

  return (
    <div className="home-page">
      <header className="site-header">
        <h1>🌐 세계 뉴스</h1>
        <SearchBar onSearch={(keyword) => applyFilters({ keyword })} />
        <button
          type="button"
          className="header-link-btn"
          onClick={() => navigate('/bookmarks')}
          title="북마크 목록"
          aria-label="북마크 목록"
        >
          ★{bookmarks.length > 0 && <span className="bookmark-count">{bookmarks.length}</span>}
        </button>
        <button className="dark-toggle" onClick={toggleDark} title={darkMode ? '라이트 모드' : '다크 모드'}>
          {darkMode ? '☀️' : '🌙'}
        </button>
      </header>

      <div className="filter-bar">
        <CategoryTab
          categories={categories}
          selected={filters.category}
          onSelect={(category) => applyFilters({ category })}
        />
        <RegionFilter
          selected={filters.region}
          onSelect={(region) => applyFilters({ region })}
        />
      </div>

      <PopularNews />

      {error && <p className="error-msg">{error}</p>}

      <div className="news-grid">
        {loading && newsList.length === 0
          ? Array.from({ length: 8 }).map((_, i) => <SkeletonCard key={i} />)
          : newsList.map((news) => <NewsCard key={news.id} news={news} />)
        }
      </div>

      <div ref={sentinelRef} style={{ height: 1 }} />
      {loading && newsList.length > 0 && (
        <div className="loading-more">불러오는 중...</div>
      )}
    </div>
  );
}
