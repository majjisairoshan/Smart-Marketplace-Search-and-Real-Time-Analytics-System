import axios from 'axios';
import type { Product, BaselineSearchResponse } from '../types/product';

const api = axios.create({
  baseURL: '/api',
  headers: {
    'Content-Type': 'application/json',
  },
});

export const productApi = {
  getAll: async (): Promise<Product[]> => {
    const { data } = await api.get<Product[]>('/products');
    return data;
  },

  getById: async (id: number): Promise<Product> => {
    const { data } = await api.get<Product>(`/products/${id}`);
    return data;
  },

  baselineSearch: async (category: string, maxPrice: number): Promise<BaselineSearchResponse> => {
    const { data } = await api.get<BaselineSearchResponse>('/products/search/baseline', {
      params: { category, maxPrice },
    });
    return data;
  },

  getMetrics: async () => {
    const { data } = await api.get('/products/metrics/baseline');
    return data;
  },
};

export const analyticsApi = {
  status: async () => {
    const { data } = await api.get('/analytics/status');
    return data;
  },
  accessPatterns: async (category = 'Laptops', maxPrice = 60000) => {
    const { data } = await api.get('/analytics/access-patterns', { params: { category, maxPrice } });
    return data;
  },
  eventBuffer: async () => {
    const { data } = await api.get('/analytics/event-buffer');
    return data;
  },
  appendEvents: async (count = 10) => {
    const { data } = await api.post(`/analytics/event-buffer/append?count=${count}`);
    return data;
  },
  fingerprintCheck: async (text: string) => {
    const { data } = await api.get('/analytics/fingerprint/check', { params: { text } });
    return data;
  },
  fingerprintCollision: async () => {
    const { data } = await api.get('/analytics/fingerprint/collision-demo');
    return data;
  },
  profile: async (category = 'Laptops', maxPrice = 60000) => {
    const { data } = await api.get('/analytics/profile', { params: { category, maxPrice } });
    return data;
  },
  salesRange: async (left: number, right: number) => {
    const { data } = await api.get('/analytics/sales/range', { params: { left, right } });
    return data;
  },
  inventoryRangeSum: async (left: number, right: number) => {
    const { data } = await api.get('/analytics/inventory/range-sum', { params: { left, right } });
    return data;
  },
  inventoryRangeAdd: async (left: number, right: number, delta: number) => {
    const { data } = await api.post('/analytics/inventory/range-add', null, { params: { left, right, delta } });
    return data;
  },
  createVersion: async (productKey: number, stock: number) => {
    const { data } = await api.post('/analytics/versions/update', null, { params: { productKey, stock } });
    return data;
  },
  queryVersion: async (version: number, productKey: number) => {
    const { data } = await api.get('/analytics/versions/query', { params: { version, productKey } });
    return data;
  },
  substring: async (pattern: string) => {
    const { data } = await api.get('/analytics/substring', { params: { pattern } });
    return data;
  },
  categoryPath: async (category: string) => {
    const { data } = await api.get('/analytics/category/path', { params: { category } });
    return data;
  },
  offlineDistinct: async (ranges: number[][]) => {
    const { data } = await api.post('/analytics/offline/distinct', ranges);
    return data;
  },
};

export default api;
