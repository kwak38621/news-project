export default function RegionFilter({ selected, onSelect }) {
  const options = [
    { value: '', label: '전체' },
    { value: 'DOMESTIC', label: '국내' },
    { value: 'INTERNATIONAL', label: '해외' },
  ];
  return (
    <div className="region-filter">
      {options.map((opt) => (
        <button
          key={opt.value}
          className={`region-btn ${selected === opt.value ? 'active' : ''}`}
          onClick={() => onSelect(opt.value)}
        >
          {opt.label}
        </button>
      ))}
    </div>
  );
}
