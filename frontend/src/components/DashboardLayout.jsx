import TopNavbar from "./TopNavbar";
import Sidebar from "./Sidebar";

function DashboardLayout({ children }) {

    return (

        <div
            style={{
                minHeight: "100vh",
                background: "#f5f7fb"
            }}
        >

            <TopNavbar />

            <div
                style={{
                    display: "flex"
                }}
            >

                <Sidebar />

                <div
                    style={{
                        flex: 1,
                        padding: "30px",
                        marginLeft: "250px",
                        minHeight: "calc(100vh - 70px)"
                    }}
                >

                    {children}

                </div>

            </div>

        </div>

    );

}

export default DashboardLayout;