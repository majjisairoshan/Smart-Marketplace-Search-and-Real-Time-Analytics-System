
interface HeaderProps {
  onSearch: (query: string) => void;
}

export default function Header({ onSearch }: HeaderProps) {
  const handleSubmit = (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    const form = e.currentTarget;
    const input = form.elements.namedItem('q') as HTMLInputElement;
    onSearch(input.value.trim());
  };

  return (
    <header className="header">
      <div className="header-inner">
        <a
          href="/"
          className="logo"
          style={{
            maxWidth: '390px',
            whiteSpace: 'normal',
            fontSize: '16px',
            lineHeight: '1.3',
            flexShrink: 0
          }}
        >
          Smart<span>Marketplace Search and Real-Time Analytics System</span>
        </a>

        <form className="search-bar" onSubmit={handleSubmit}>
          <input
            name="q"
            type="text"
            placeholder='Try "lightweight laptop for programming"'
            defaultValue="Laptops"
          />
          <button type="submit">Search</button>
        </form>

        <div className="header-actions">
          <button className="header-btn">Login</button>
          <button className="header-btn primary">+ Sell</button>
        </div>
      </div>

      <div className="categories-bar">
        <div className="categories-inner">
          {[
            'All',
            'Laptops',
            'Mobiles',
            'Audio',
            'Accessories',
            'Monitors'
          ].map((cat) => (
            <button
              key={cat}
              className={`category-chip ${cat === 'Laptops' ? 'active' : ''}`}
              onClick={() => onSearch(cat === 'All' ? '' : cat)}
            >
              {cat}
            </button>
          ))}
        </div>
      </div>
    </header>
  );
}
