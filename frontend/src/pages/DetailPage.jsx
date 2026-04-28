import { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { fetchNewsById, fetchNewsSummary } from '../api';
import { useBookmark } from '../context/BookmarkContext';

export default function DetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [news, setNews] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [summary, setSummary] = useState(null);
  const [summaryLoading, setSummaryLoading] = useState(false);
  const { toggle, isBookmarked } = useBookmark();

  useEffect(() => {
    fetchNewsById(id)
      .then((res) => setNews(res.data))
      .catch(() => setError('뉴스를 불러오지 못했습니다.'))
      .finally(() => setLoading(false));
  }, [id]);

  useEffect(() => {
    if (!news) return;
    setSummaryLoading(true);
    fetchNewsSummary(id)
      .then((res) => {
        if (res.data.enabled && res.data.summary) {
          setSummary(res.data.summary);
        }
      })
      .catch(() => {})
      .finally(() => setSummaryLoading(false));
  }, [news, id]);

  const formatDate = (dateStr) => {
    if (!dateStr) return '';
    return new Date(dateStr).toLocaleDateString('ko-KR', {
      year: 'numeric', month: 'long', day: 'numeric',
      hour: '2-digit', minute: '2-digit',
    });
  };

  if (loading) return <div className="detail-loading">불러오는 중...</div>;
  if (error) return <div className="error-msg">{error}</div>;
  if (!news) return null;

  const bookmarked = isBookmarked(news.id);

  return (
    <div className="detail-page">
      <button className="back-btn" onClick={() => navigate(-1)}>← 목록으로</button>

      <article className="news-detail">
        <div className="news-detail-meta">
          <span className="badge category">{news.categoryDisplayName}</span>
          <span className="badge region">{news.regionDisplayName}</span>
          <span className="source">{news.source}</span>
          <span className="detail-date">{formatDate(news.publishedAt)}</span>
        </div>

        <h1 className="news-detail-title">{news.title}</h1>

        <div className="detail-bookmark-row">
          <button
            type="button"
            className={['bookmark-btn', 'large', bookmarked && 'bookmarked'].filter(Boolean).join(' ')}
            onClick={() => toggle(news)}
            title={bookmarked ? '북마크 해제' : '북마크'}
            aria-label={bookmarked ? '북마크 해제' : '북마크'}
          >
            {bookmarked ? '★ 북마크됨' : '☆ 북마크'}
          </button>
        </div>

        {news.imageUrl && (
          <img className="news-detail-img" src={news.imageUrl} alt={news.title} />
        )}

        <div className="ai-summary-box">
          <div className="ai-summary-header">
            <span className="ai-badge">AI</span>
            <span className="ai-summary-label">3줄 요약</span>
          </div>
          {summaryLoading ? (
            <div className="ai-summary-loading">
              <span className="ai-loading-dot" />
              <span className="ai-loading-dot" />
              <span className="ai-loading-dot" />
              <span style={{ marginLeft: 8, color: '#888', fontSize: '0.85rem' }}>요약 생성 중...</span>
            </div>
          ) : summary ? (
            <ul className="ai-summary-list">
              {summary.split('\n').filter(l => l.trim()).map((line, i) => (
                <li key={i}>{line.replace(/^[•\-]\s*/, '')}</li>
              ))}
            </ul>
          ) : (
            <p className="ai-summary-unavailable">API 키가 설정되지 않아 요약을 제공할 수 없습니다.</p>
          )}
        </div>

        <p className="news-detail-content">{news.content}</p>

        <a className="read-more-link" href={news.url} target="_blank" rel="noreferrer">
          원문 보기 →
        </a>
      </article>
    </div>
  );
}
