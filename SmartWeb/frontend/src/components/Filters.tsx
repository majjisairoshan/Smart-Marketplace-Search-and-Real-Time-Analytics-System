import { useState } from 'react';

interface FiltersProps {
  onSearch: (category: string, maxPrice: number) => void;
  onReset: () => void;
  defaultCategory: string;
  defaultMaxPrice: number;
}

export default function Filters({
  onSearch,
  onReset,
  defaultCategory,
  defaultMaxPrice,
}: FiltersProps) {
  const [category, setCategory] = useState(defaultCategory);
  const [maxPrice, setMaxPrice] = useState(defaultMaxPrice);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    onSearch(category, maxPrice);
  };

  return (
    <form className="filters-panel" onSubmit={handleSubmit}>
      <div className="filter-group">
        <label>Category</label>
        <select value={category} onChange={(e) => setCategory(e.target.value)}>
          <option value="Laptops">Laptops</option>
          <option value="Mobiles">Mobiles</option>
          <option value="Audio">Audio</option>
          <option value="Accessories">Accessories</option>
          <option value="Monitors">Monitors</option>
        </select>
      </div>

      <div className="filter-group">
        <label>Max Price (INR)</label>
        <input
          type="number"
          value={maxPrice}
          onChange={(e) => setMaxPrice(Number(e.target.value))}
          min={0}
          step={1000}
        />
      </div>

      <div className="filter-group">
        <label>Stock</label>
        <select defaultValue="in-stock" disabled>
          <option value="in-stock">In Stock only</option>
        </select>
      </div>

      <button type="submit" className="btn btn-primary">
        Run Baseline Scan
      </button>
      <button type="button" className="btn btn-accent" onClick={onReset}>
        Show All
      </button>
    </form>
  );
}
