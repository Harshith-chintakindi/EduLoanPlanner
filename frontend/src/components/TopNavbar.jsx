import "./../styles/navbar.css";

function TopNavbar() {

    const email = localStorage.getItem("userEmail");

    return (

        <nav className="navbar">

            <div className="navbar-logo">

                🎓 EduLoan Planner

            </div>

            <div className="navbar-right">

                <span className="notification">
                    🔔
                </span>

                <span className="user-email">

                    {email}

                </span>

            </div>

        </nav>

    );

}

export default TopNavbar;