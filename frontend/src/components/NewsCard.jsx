import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useBookmark } from '../context/BookmarkContext';

export default function NewsCard({ news }) {
  const navigate = useNavigate();
  const { toggle, isBookmarked } = useBookmark();
  const [imgFailed, setImgFailed] = useState(false);
  const bookmarked = isBookmarked(news.id);

  const formatDate = (dateStr) => {
    if (!dateStr) return '';
    return new Date(dateStr).toLocaleDateString('ko-KR', {
      month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit',
    });
  };

  return (
    <div className="news-card" onClick={() => navigate(`/news/${news.id}`)}>
      {news.imageUrl && !imgFailed && (
        <img
          className="news-card-img"
          src={news.imageUrl}
          alt={news.title}
          loading="lazy"
          onError={() => setImgFailed(true)}
        />
      )}
      <div className="news-card-body">
        <div className="news-card-meta">
          <span className="badge category">{news.categoryDisplayName}</span>
          <span className="badge region">{news.regionDisplayName}</span>
          <span className="source">{news.source}</span>
          <button
            type="button"
            className={['bookmark-btn', bookmarked && 'bookmarked'].filter(Boolean).join(' ')}
            onClick={(e) => { e.stopPropagation(); toggle(news); }}
            title={bookmarked ? '북마크 해제' : '북마크'}
            aria-label={bookmarked ? '북마크 해제' : '북마크'}
          >
            {bookmarked ? '★' : '☆'}
          </button>
        </div>
        <h3 className="news-card-title">{news.title}</h3>
        <p className="news-card-content">{news.content}</p>
        <span className="news-card-date">{formatDate(news.publishedAt)}</span>
      </div>
    </div>
  );
}
