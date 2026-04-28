import { useNavigate } from 'react-router-dom';
import { useBookmark } from '../context/BookmarkContext';
import { useNews } from '../context/NewsContext';
import NewsCard from '../components/NewsCard';

export default function BookmarkPage() {
  const { bookmarks } = useBookmark();
  const { darkMode, toggleDark } = useNews();
  const navigate = useNavigate();

  return (
    <div className="home-page">
      <header className="site-header">
        <h1>★ 북마크</h1>
        <div style={{ display: 'flex', gap: 8, alignItems: 'center' }}>
          <button type="button" className="header-link-btn" onClick={() => navigate('/')}>← 홈</button>
          <button type="button" className="dark-toggle" onClick={toggleDark} title={darkMode ? '라이트 모드' : '다크 모드'}>{darkMode ? '☀️' : '🌙'}</button>
        </div>
      </header>

      {bookmarks.length === 0 ? (
        <div className="bookmark-empty">
          <p>저장한 뉴스가 없습니다.</p>
          <button type="button" className="load-more-btn" onClick={() => navigate('/')}>뉴스 보러 가기</button>
        </div>
      ) : (
        <div className="news-grid">
          {bookmarks.map(news => <NewsCard key={news.id} news={news} />)}
        </div>
      )}
    </div>
  );
}
