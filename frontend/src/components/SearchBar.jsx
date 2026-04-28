import { useState } from 'react';

export default function SearchBar({ onSearch }) {
  const [value, setValue] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    onSearch(value.trim());
  };

  return (
    <form className="search-bar" onSubmit={handleSubmit}>
      <input
        type="text"
        placeholder="키워드 검색..."
        value={value}
        onChange={(e) => setValue(e.target.value)}
      />
      <button type="submit">검색</button>
    </form>
  );
}
