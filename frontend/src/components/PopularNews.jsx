import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { fetchPopularNews } from '../api';

export default function PopularNews() {
  const [popular, setPopular] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    fetchPopularNews()
      .then(res => setPopular(res.data ?? []))
      .catch(() => setPopular([]));
  }, []);

  if (popular.length === 0) return null;

  return (
    <section className="popular-news" aria-labelledby="popular-news-heading">
      <h2 id="popular-news-heading" className="popular-title">🔥 인기 뉴스</h2>
      <ol className="popular-list">
        {popular.map((news, i) => (
          <li key={news.id} className="popular-item">
            <button
              type="button"
              className="popular-item-btn"
              onClick={() => navigate(`/news/${news.id}`)}
              aria-label={`${i + 1}위 뉴스: ${news.title}`}
            >
              <span className="popular-rank">{i + 1}</span>
              <div className="popular-item-info">
                <span className="popular-item-title">{news.title}</span>
                <span className="popular-source">{news.source}</span>
              </div>
            </button>
          </li>
        ))}
      </ol>
    </section>
  );
}
