import  { useState } from 'react';
import { Link } from 'react-router-dom';
import './Navbar.css';
import {useSearch} from "../Context/SearchContext.jsx"; // We will create this file next

const Navbar = () => {
    const cartItemCount = 3;
    const isLoggedIn = true;
    const {searchQuery,setSearchQuery} = useSearch()
    const [isMobileMenuOpen, setIsMobileMenuOpen] = useState(false);

    const toggleMobileMenu = () => {
        setIsMobileMenuOpen(!isMobileMenuOpen);
    };

    return (
        <nav className="navbar">
            <div className="navbar-container">

                {/* Left Side: Logo & Mobile Menu Toggle */}
                <div className="navbar-left">
                    <button className="mobile-menu-btn" onClick={toggleMobileMenu}>
                        ☰
                    </button>
                    <Link to="/" className="navbar-logo">
                        MyShop
                    </Link>
                </div>

                {/* Middle: Search Bar */}
                <div className="navbar-search">
                    <input
                        type="text"
                        placeholder="Search products..."
                        className="search-input"
                        value={searchQuery}
                        onChange={(e)=>setSearchQuery(e.target.value)}
                    />
                    <button className="search-btn">🔍</button>
                </div>

                {/* Right Side: Navigation Links & Cart */}
                <div className={`navbar-right ${isMobileMenuOpen ? 'active' : ''}`}>
                    <Link to="/shop" className="nav-link" onClick={toggleMobileMenu}>Shop</Link>
                    <Link to="/brands" className="nav-link" onClick={toggleMobileMenu}>Brands</Link>

                    {/* Account Dropdown */}
                    <div className="nav-dropdown">
                        <span className="nav-link">Account ▾</span>
                        <div className="dropdown-content">
                            {isLoggedIn ? (
                                <>
                                    <Link to="/profile">My Profile</Link>
                                    <Link to="/orders">My Orders</Link>
                                    <Link to="/logout" className="logout-link">Logout</Link>
                                </>
                            ) : (
                                <>
                                    <Link to="/login">Login</Link>
                                    <Link to="/register">Register</Link>
                                </>
                            )}
                        </div>
                    </div>

                    {/* Cart Icon */}
                    <Link to="/cart" className="nav-cart" onClick={toggleMobileMenu}>
                        🛒
                        {cartItemCount > 0 && (
                            <span className="cart-badge">{cartItemCount}</span>
                        )}
                    </Link>
                </div>

            </div>
        </nav>
    );
};

export default Navbar;