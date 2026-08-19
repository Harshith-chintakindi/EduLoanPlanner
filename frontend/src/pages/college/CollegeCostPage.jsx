import DashboardLayout from "../../components/DashboardLayout";
import { useEffect, useState } from "react";
import {
    getStates,
    getCollegesByState,
    getCollegeDetails
} from "../../services/collegeService";

function CollegeCostPage() {

    const [state, setState] = useState("");
    const [states, setStates] = useState([]);

    const [selectedCollegeId, setSelectedCollegeId] = useState("");
    const [colleges, setColleges] = useState([]);

    const [collegeDetails, setCollegeDetails] = useState(null);

    useEffect(() => {
        loadStates();
    }, []);

    const loadStates = async () => {

        try {

            const response = await getStates();

            setStates(response.data);

        } catch (error) {

            console.error(error);
            alert("Unable to load states");

        }

    };

    const loadColleges = async (selectedState) => {

        try {

            const response = await getCollegesByState(selectedState);

            setColleges(response.data);

            setSelectedCollegeId("");

            setCollegeDetails(null);

        } catch (error) {

            console.error(error);

            alert("Unable to load colleges");

        }

    };

    const searchCollege = async () => {

        if (!selectedCollegeId) {

            alert("Please select a college");

            return;

        }

        try {

            const response = await getCollegeDetails(selectedCollegeId);

            setCollegeDetails(response.data);

        } catch (error) {

            console.error(error);

            alert("Unable to fetch college details");

        }

    };

    return (

        <DashboardLayout>

            <div>

                <h1
                    style={{
                        color: "#173b78",
                        marginBottom: "10px"
                    }}
                >
                    🎓 College Cost Comparison
                </h1>

                <p
                    style={{
                        color: "#555",
                        marginBottom: "30px"
                    }}
                >
                    Search and compare college education costs.
                </p>

                <div
                    style={{
                        background: "white",
                        padding: "30px",
                        borderRadius: "12px",
                        boxShadow: "0 4px 10px rgba(0,0,0,.1)"
                    }}
                >

                    <div
                        style={{
                            display: "grid",
                            gridTemplateColumns: "1fr 1fr",
                            gap: "20px"
                        }}
                    >

                        <div>

                            <label>State</label>

                            <select
                                value={state}
                                onChange={(e) => {

                                    setState(e.target.value);

                                    loadColleges(e.target.value);

                                }}
                                style={{
                                    width: "100%",
                                    padding: "12px",
                                    marginTop: "8px"
                                }}
                            >

                                <option value="">
                                    Select State
                                </option>

                                {states.map((stateName) => (

                                    <option
                                        key={stateName}
                                        value={stateName}
                                    >
                                        {stateName}
                                    </option>

                                ))}

                            </select>

                        </div>

                        <div>

                            <label>College</label>

                            <select
                                value={selectedCollegeId}
                                onChange={(e) =>
                                    setSelectedCollegeId(e.target.value)
                                }
                                style={{
                                    width: "100%",
                                    padding: "12px",
                                    marginTop: "8px"
                                }}
                            >

                                <option value="">
                                    Select College
                                </option>

                                {colleges.map((college) => (

                                    <option
                                        key={college.id}
                                        value={college.id}
                                    >
                                        {college.collegeName}
                                    </option>

                                ))}

                            </select>

                        </div>

                    </div>

                    <button
                        onClick={searchCollege}
                        style={{
                            marginTop: "25px",
                            width: "100%",
                            padding: "14px",
                            background: "#173b78",
                            color: "white",
                            border: "none",
                            borderRadius: "8px",
                            cursor: "pointer",
                            fontSize: "16px"
                        }}
                    >
                        Search College
                    </button>

                </div>

                <div
                    style={{
                        marginTop: "35px",
                        background: "white",
                        borderRadius: "12px",
                        padding: "30px",
                        boxShadow: "0 4px 10px rgba(0,0,0,.1)"
                    }}
                >

                    <h2
                        style={{
                            color: "#173b78",
                            marginBottom: "20px"
                        }}
                    >
                        College Cost Details
                    </h2>

                    <table
                        style={{
                            width: "100%",
                            borderCollapse: "collapse"
                        }}
                    >

                        <thead>

                        <tr
                            style={{
                                background: "#173b78",
                                color: "white"
                            }}
                        >

                            <th style={{padding:"12px"}}>College</th>
                            <th style={{padding:"12px"}}>Tuition Fee</th>
                            <th style={{padding:"12px"}}>Hostel Fee</th>
                            <th style={{padding:"12px"}}>Books Fee</th>
                            <th style={{padding:"12px"}}>Misc Fee</th>
                            <th style={{padding:"12px"}}>Total Cost</th>

                        </tr>

                        </thead>

                        <tbody>

                        {collegeDetails ? (

                            <tr>

                                <td style={{padding:"15px"}}>
                                    {collegeDetails.collegeName}
                                </td>

                                <td style={{padding:"15px"}}>
                                    ₹ {collegeDetails.tuitionFee}
                                </td>

                                <td style={{padding:"15px"}}>
                                    ₹ {collegeDetails.hostelFee}
                                </td>

                                <td style={{padding:"15px"}}>
                                    ₹ {collegeDetails.booksFee}
                                </td>

                                <td style={{padding:"15px"}}>
                                    ₹ {collegeDetails.miscFee}
                                </td>

                                <td style={{padding:"15px"}}>
                                    ₹ {collegeDetails.totalCost}
                                </td>

                            </tr>

                        ) : (

                            <tr>

                                <td
                                    colSpan="6"
                                    style={{
                                        textAlign:"center",
                                        padding:"20px"
                                    }}
                                >
                                    No College Selected
                                </td>

                            </tr>

                        )}

                        </tbody>

                    </table>

                </div>

            </div>

        </DashboardLayout>

    );

}

export default CollegeCostPage;