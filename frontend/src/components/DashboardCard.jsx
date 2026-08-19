function DashboardCard({ title, value, icon, color }) {

    return (

        <div
            style={{
                background: "white",
                borderRadius: "12px",
                padding: "25px",
                boxShadow: "0px 4px 10px rgba(0,0,0,0.1)",
                minWidth: "220px",
                textAlign: "center",
                borderTop: `6px solid ${color}`,
            }}
        >

            <div
                style={{
                    fontSize: "40px",
                    marginBottom: "10px",
                }}
            >
                {icon}
            </div>

            <h3
                style={{
                    color: "#173b78",
                    marginBottom: "10px",
                }}
            >
                {title}
            </h3>

            <h2
                style={{
                    color: "#444",
                }}
            >
                {value}
            </h2>

        </div>

    );

}

export default DashboardCard;