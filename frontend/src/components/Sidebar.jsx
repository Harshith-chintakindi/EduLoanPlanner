import { NavLink } from "react-router-dom";
import "../styles/sidebar.css";

function Sidebar() {
    return (
        <div className="sidebar">

            <h2 className="sidebar-title">
                Dashboard
            </h2>

            <NavLink
                to="/dashboard"
                className="menu-item"
            >
                🏠 Dashboard
            </NavLink>

            <NavLink
                to="/college-cost"
                className="menu-item"
            >
                🎓 College Cost
            </NavLink>

            <NavLink
                to="/emi-calculator"
                className="menu-item"
            >
                💰 EMI Calculator
            </NavLink>

            <NavLink
                to="/loan-comparison"
                className="menu-item"
            >
                🏦 Loan Comparison
            </NavLink>

            <NavLink
                to="/budget-planner"
                className="menu-item"
            >
                📊 Budget Planner
            </NavLink>

        </div>
    );
}

export default Sidebar;