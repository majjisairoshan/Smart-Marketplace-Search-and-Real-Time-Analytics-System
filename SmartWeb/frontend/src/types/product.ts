export interface Product {
  id: number;
  title: string;
  description: string;
  category: string;
  price: number;
  stock: number;
  version: number;
  imageUrl?: string;
  location?: string;
  createdAt?: string;
  updatedAt?: string;
}

export interface SearchMetrics {
  algorithm: string;
  catalogueSize: number;
  comparisons: number;
  blockTransfersSimulated: number;
  resultsCount: number;
  durationNs: number;
  durationMs: number;
  assumptions: {
    RAM_model: string;
    External_memory: string;
    Parallel_work_span: string;
  };
}

export interface BaselineSearchResponse {
  products: Product[];
  metrics: SearchMetrics;
  query: {
    category: string;
    maxPrice: number;
  };
}
