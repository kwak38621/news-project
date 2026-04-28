export default function SkeletonCard() {
  return (
    <div className="news-card skeleton">
      <div className="skeleton-img" />
      <div className="skeleton-body">
        <div className="skeleton-line long" />
        <div className="skeleton-line medium" />
        <div className="skeleton-line short" />
      </div>
    </div>
  );
}
