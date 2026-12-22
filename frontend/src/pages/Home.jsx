import { useEffect, useMemo, useState } from "react";
import config from "../config.js";
import './home.css'
import {useSearch} from "../Context/SearchContext.jsx";


export default function Home() {
    const [products, setProducts] = useState([]);
    const {searchQuery} = useSearch()
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        async function loadProducts() {
            try {
                const res = await fetch(`${config.apiUrl}/products/all`);
                console.log('products are :' + res)
                if (!res.ok) throw new Error(`Server responded with ${res.status}`);
                const body = await res.json();
                setProducts(body.data ?? []); // ApiResponse wraps the list in "data"
            } catch (e) {
                setError(e.message);
            } finally {
                setLoading(false);
            }
        }
        loadProducts();
    }, []);

    const visible = useMemo(() => {
        const q = searchQuery.trim().toLowerCase();
        if (!q) return products;
        return products.filter(
            (p) =>
                p.name?.toLowerCase().includes(q) ||
                p.categoryName?.toLowerCase().includes(q)
        );
    }, [products, searchQuery]);

    return (
        <main className="shop">
            <header className="shop-header">
                <h1>Shop</h1>
            </header>

            {loading && <p className="status">Loading products...</p>}

            {error && (
                <p className="status status-error">
                    Could not load products: {error}. Check that Spring Boot is running
                    and CORS allows this site.
                </p>
            )}

            {!loading && !error && visible.length === 0 && (
                <p className="status">
                    {searchQuery ? `No products match "${searchQuery}".` : "No products yet."}
                </p>
            )}

            <section className="grid">
                {visible.map((p) => {
                    const image = p.images?.[0];
                    return (
                        <article className="card" key={p.id}>
                            <div className="card-image">
                                {image ? (
                                    <img
                                        src={`${API_BASE}${image.downloadUrl}`}
                                        alt={p.name}
                                        loading="lazy"
                                    />
                                ) : (
                                    <span className="no-image">No image</span>
                                )}
                            </div>
                            <div className="card-body">
                                <p className="card-category">{p.categoryName}</p>
                                <h2 className="card-name">{p.name}</h2>
                                <div className="card-footer">
                  <span className="card-price">
                    {Number(p.price).toLocaleString("en-GB", {
                        style: "currency",
                        currency: "GBP",
                    })}
                  </span>
                                    <button className="btn" type="button">
                                        View
                                    </button>
                                </div>
                            </div>
                        </article>
                    );
                })}
            </section>
        </main>
    );
}
