import type { SearchMetrics } from '../types/product';

interface MetricsPanelProps {
  metrics: SearchMetrics;
  query: { category: string; maxPrice: number };
}

export default function MetricsPanel({ metrics, query }: MetricsPanelProps) {
  return (
    <div className="metrics-panel">
      <h3>Baseline Linear Scan — Evaluation Metrics</h3>
      <p style={{ marginBottom: 12, fontSize: '0.85rem', color: 'var(--text-muted)' }}>
        Query: in-stock <strong>{query.category}</strong> with price ≤ ₹{query.maxPrice.toLocaleString('en-IN')}
      </p>
      <div className="metrics-grid">
        <div className="metric-item">
          <div className="label">Catalogue Size</div>
          <div className="value">{metrics.catalogueSize}</div>
        </div>
        <div className="metric-item">
          <div className="label">Comparisons</div>
          <div className="value">{metrics.comparisons}</div>
        </div>
        <div className="metric-item">
          <div className="label">Block Transfers</div>
          <div className="value">{metrics.blockTransfersSimulated}</div>
        </div>
        <div className="metric-item">
          <div className="label">Results</div>
          <div className="value">{metrics.resultsCount}</div>
        </div>
        <div className="metric-item">
          <div className="label">Duration</div>
          <div className="value">{metrics.durationMs.toFixed(3)} ms</div>
        </div>
      </div>
      <details style={{ marginTop: 12, fontSize: '0.8rem' }}>
        <summary style={{ cursor: 'pointer', fontWeight: 600 }}>Cost model assumptions</summary>
        <ul style={{ marginTop: 8, paddingLeft: 20, color: 'var(--text-muted)' }}>
          <li><strong>RAM:</strong> {metrics.assumptions.RAM_model}</li>
          <li><strong>External memory:</strong> {metrics.assumptions.External_memory}</li>
          <li><strong>Work–span:</strong> {metrics.assumptions.Parallel_work_span}</li>
        </ul>
      </details>
    </div>
  );
}
