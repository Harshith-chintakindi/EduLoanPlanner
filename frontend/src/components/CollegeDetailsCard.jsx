function CollegeDetailsCard({ college }) {

    if (!college) {

        return (

            <div
                style={{
                    background: "white",
                    padding: "30px",
                    borderRadius: "12px",
                    textAlign: "center",
                    boxShadow: "0 4px 10px rgba(0,0,0,.1)"
                }}
            >

                <h2>No College Selected</h2>

                <p>
                    Please select a state and a college,
                    then click Search College.
                </p>

            </div>

        );

    }

    return (

        <div
            style={{
                background: "white",
                padding: "30px",
                borderRadius: "12px",
                boxShadow: "0 4px 10px rgba(0,0,0,.1)"
            }}
        >

            <h2
                style={{
                    color: "#173b78",
                    marginBottom: "25px"
                }}
            >
                {college.collegeName}
            </h2>

            <table
                style={{
                    width: "100%",
                    borderCollapse: "collapse"
                }}
            >

                <tbody>

                <tr>
                    <td><b>Tuition Fee</b></td>
                    <td>₹ {college.tuitionFee}</td>
                </tr>

                <tr>
                    <td><b>Hostel Fee</b></td>
                    <td>₹ {college.hostelFee}</td>
                </tr>

                <tr>
                    <td><b>Books Fee</b></td>
                    <td>₹ {college.booksFee}</td>
                </tr>

                <tr>
                    <td><b>Misc Fee</b></td>
                    <td>₹ {college.miscFee}</td>
                </tr>

                <tr>
                    <td>
                        <b>Total Cost</b>
                    </td>

                    <td
                        style={{
                            color: "#173b78",
                            fontWeight: "bold",
                            fontSize: "20px"
                        }}
                    >
                        ₹ {college.totalCost}
                    </td>

                </tr>

                </tbody>

            </table>

        </div>

    );

}

export default CollegeDetailsCard;