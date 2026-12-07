import { useState } from 'react';
import { analyticsApi } from '../services/api';

export default function AnalyticsPanel() {
  const [output, setOutput] = useState<string>('Select an experiment to run…');
  const [loading, setLoading] = useState(false);

  const run = async (label: string, fn: () => Promise<unknown>) => {
    setLoading(true);
    setOutput(`Running ${label}…`);
    try {
      const data = await fn();
      setOutput(JSON.stringify(data, null, 2));
    } catch (e) {
      setOutput(`Error running ${label}: ${e}`);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="metrics-panel" style={{ marginTop: 16 }}>
      <h3 style={{ marginBottom: 12 }}>Real-Time Analytics & Algorithm Experiments</h3>
      <p style={{ fontSize: '0.85rem', color: '#666', marginBottom: 12 }}>
        Sessions 2–12: hardware-aware scans, amortised buffers, fingerprints, Fenwick / segment trees,
        persistent versions, suffix structures, category paths, Mo&apos;s offline queries.
      </p>
      <div style={{ display: 'flex', flexWrap: 'wrap', gap: 8, marginBottom: 12 }}>
        <button className="header-btn" disabled={loading} onClick={() => run('System Status', analyticsApi.status)}>
          Status
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Access Patterns (L2)', () => analyticsApi.accessPatterns())}>
          Access Patterns
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Event Buffer (L3)', analyticsApi.eventBuffer)}>
          Event Buffer
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Append Events', () => analyticsApi.appendEvents(20))}>
          Append 20 Events
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Fingerprint Collision (L4)', analyticsApi.fingerprintCollision)}>
          Fingerprint Demo
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Profile (L5/L6)', () => analyticsApi.profile())}>
          Profile Baseline
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Sales Range (L7)', () => analyticsApi.salesRange(3, 9))}>
          Sales Day 3–9
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Inventory Sum (L7)', () => analyticsApi.inventoryRangeSum(0, 9))}>
          Inventory Sum
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Create Version (L8)', () => analyticsApi.createVersion(1, 99))}>
          New Stock Version
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Substring (L9/L10)', () => analyticsApi.substring('laptop'))}>
          Substring &quot;laptop&quot;
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Category Path (L11)', () => analyticsApi.categoryPath('Laptops'))}>
          Category Path
        </button>
        <button className="header-btn" disabled={loading} onClick={() => run('Mo Offline Distinct (L12)', () => analyticsApi.offlineDistinct([[0, 50], [10, 80], [5, 30]]))}>
          Mo&apos;s Distinct
        </button>
      </div>
      <pre style={{
        background: '#0f172a',
        color: '#e2e8f0',
        padding: 16,
        borderRadius: 8,
        fontSize: '0.8rem',
        maxHeight: 320,
        overflow: 'auto',
        whiteSpace: 'pre-wrap',
      }}>
        {output}
      </pre>
    </section>
  );
}
