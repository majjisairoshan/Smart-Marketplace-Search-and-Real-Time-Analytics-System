import type { Product } from '../types/product';

interface ProductCardProps {
  product: Product;
}

export default function ProductCard({ product }: ProductCardProps) {
  const priceFormatted = new Intl.NumberFormat('en-IN', {
    style: 'currency',
    currency: 'INR',
    maximumFractionDigits: 0,
  }).format(product.price);

  return (
    <article className="product-card">
      <img
        className="product-image"
        src={product.imageUrl || `https://picsum.photos/seed/${product.id}/400/300`}
        alt={product.title}
        loading="lazy"
      />
      <div className="product-body">
        <div className="product-price">{priceFormatted}</div>
        <h3 className="product-title">{product.title}</h3>
        <div className="product-meta">
          <span>{product.location || 'India'}</span>
          <span>{product.category}</span>
        </div>
        <span className={`stock-badge ${product.stock > 0 ? 'in' : 'out'}`}>
          {product.stock > 0 ? `${product.stock} in stock` : 'Out of stock'}
        </span>
      </div>
    </article>
  );
}
