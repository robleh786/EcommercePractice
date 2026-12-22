import Navbar from "../components/Navbar.jsx";
import { Outlet } from "react-router-dom";
import "./Layout.css";

export default function Layout() {
  return (
      <div className="layout-container">
        <Navbar />

        <main className="main-content">
          <Outlet />
        </main>

        <footer className="footer">
          © 2026 MyShop. All rights reserved.
        </footer>
      </div>
  );
}