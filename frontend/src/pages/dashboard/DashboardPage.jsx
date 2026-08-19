import DashboardLayout from "../../components/DashboardLayout";
import DashboardCard from "../../components/DashboardCard";

function DashboardPage() {

    return (

        <DashboardLayout>

            <div>

                <h1
                    style={{
                        color: "#173b78",
                        marginBottom: "10px"
                    }}
                >
                    Welcome Back 👋
                </h1>

                <p
                    style={{
                        color: "#555",
                        marginBottom: "30px"
                    }}
                >
                    Manage your education loans with confidence.
                </p>

                <div
                    style={{
                        display: "grid",
                        gridTemplateColumns: "repeat(auto-fit,minmax(220px,1fr))",
                        gap: "25px"
                    }}
                >

                    <DashboardCard
                        title="Colleges"
                        value="120"
                        icon="🎓"
                        color="#2563eb"
                    />

                    <DashboardCard
                        title="Loan Comparison"
                        value="18 Banks"
                        icon="🏦"
                        color="#16a34a"
                    />

                    <DashboardCard
                        title="EMI Calculator"
                        value="Ready"
                        icon="💰"
                        color="#f59e0b"
                    />

                    <DashboardCard
                        title="Budget Planner"
                        value="Active"
                        icon="📊"
                        color="#9333ea"
                    />

                </div>

                <div
                    style={{
                        marginTop: "40px",
                        background: "white",
                        padding: "30px",
                        borderRadius: "15px",
                        boxShadow: "0px 4px 10px rgba(0,0,0,.1)"
                    }}
                >

                    <h2
                        style={{
                            color: "#173b78"
                        }}
                    >
                        Recent Activity
                    </h2>

                    <hr
                        style={{
                            margin: "20px 0"
                        }}
                    />

                    <ul
                        style={{
                            lineHeight: "35px",
                            color: "#555"
                        }}
                    >

                        <li>Compared SBI and HDFC Education Loans</li>

                        <li>Calculated EMI for ₹10,00,000 Loan</li>

                        <li>Viewed Amrita University Fee Structure</li>

                        <li>Updated Monthly Budget</li>

                    </ul>

                </div>

            </div>

        </DashboardLayout>

    );

}

export default DashboardPage;