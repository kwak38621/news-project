export default function CategoryTab({ categories, selected, onSelect }) {
  const all = [{ value: '', label: '전체' }, ...categories];
  return (
    <div className="category-tab">
      {all.map((cat) => (
        <button
          key={cat.value}
          className={`tab-btn ${selected === cat.value ? 'active' : ''}`}
          onClick={() => onSelect(cat.value)}
        >
          {cat.label}
        </button>
      ))}
    </div>
  );
}
