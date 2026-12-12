import { useState, useEffect } from 'react';
import Header from './components/Header';
import ProductGrid from './components/ProductGrid';
import Filters from './components/Filters';
import MetricsPanel from './components/MetricsPanel';
import AnalyticsPanel from './components/AnalyticsPanel';
import { productApi } from './services/api';
import type { Product, BaselineSearchResponse } from './types/product';

function App() {
  const [products, setProducts] = useState<Product[]>([]);
  const [loading, setLoading] = useState(true);
  const [searchResult, setSearchResult] = useState<BaselineSearchResponse | null>(null);
  const [error, setError] = useState<string | null>(null);

  const loadAll = async () => {
    setLoading(true);
    setError(null);
    try {
      const data = await productApi.getAll();
      setProducts(data);
      setSearchResult(null);
    } catch (e) {
      setError('Unable to load catalogue. Ensure the backend is running on port 8080.');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadAll();
  }, []);

  const handleBaselineSearch = async (category: string, maxPrice: number) => {
    setLoading(true);
    setError(null);
    try {
      const result = await productApi.baselineSearch(category, maxPrice);
      setSearchResult(result);
      setProducts(result.products);
    } catch (e) {
      setError('Search failed. Check backend connection.');
    } finally {
      setLoading(false);
    }
  };

  const handleReset = () => {
    loadAll();
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <Header onSearch={(q) => handleBaselineSearch(q || 'Laptops', 60000)} />
      
      <main className="main">
        <Filters 
          onSearch={handleBaselineSearch} 
          onReset={handleReset}
          defaultCategory="Laptops"
          defaultMaxPrice={60000}
        />

        {searchResult && (
          <MetricsPanel metrics={searchResult.metrics} query={searchResult.query} />
        )}

        <AnalyticsPanel />

        {error && (
          <div className="empty-state" style={{ color: '#c53030' }}>
            <h3>Connection issue</h3>
            <p>{error}</p>
          </div>
        )}

        {loading ? (
          <div className="loading">Loading catalogue…</div>
        ) : (
          <>
            <div className="section-title">
              <span>
                {searchResult
                  ? `Results: ${products.length} in-stock ${searchResult.query.category} under ₹${searchResult.query.maxPrice.toLocaleString('en-IN')}`
                  : `All Listings (${products.length})`}
              </span>
            </div>
            <ProductGrid products={products} />
          </>
        )}
      </main>

      <footer className="footer">
        <p>Smart Marketplace Search and Real-Time Analytics System</p>
        <p style={{ marginTop: 8, fontSize: '0.8rem' }}>
          Sessions 1–12 · Algorithm Engineering · Advanced Data Structures · Evaluation &amp; Reproducibility
        </p>
      </footer>
    </div>
  );
}

export default App;
