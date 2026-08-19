import { useEffect, useState } from "react";
import {
    getStates,
    getCollegesByState
} from "../services/collegeService";

function CollegeSearch({ onSearch }) {

    const [states, setStates] = useState([]);
    const [colleges, setColleges] = useState([]);

    const [selectedState, setSelectedState] = useState("");
    const [selectedCollege, setSelectedCollege] = useState("");

    useEffect(() => {

        loadStates();

    }, []);

    const loadStates = async () => {

        try {

            const data = await getStates();

            setStates(data);

        } catch (e) {

            console.log(e);

        }

    };

    const handleStateChange = async (e) => {

        const state = e.target.value;

        setSelectedState(state);

        setSelectedCollege("");

        try {

            const data =
                await getCollegesByState(state);

            setColleges(data);

        } catch (e) {

            console.log(e);

        }

    };

    return (

        <div className="search-card">

            <div className="search-grid">

                <div>

                    <label>

                        State

                    </label>

                    <select
                        value={selectedState}
                        onChange={handleStateChange}
                    >

                        <option value="">
                            Select State
                        </option>

                        {
                            states.map((state) => (

                                <option
                                    key={state}
                                    value={state}
                                >
                                    {state}
                                </option>

                            ))
                        }

                    </select>

                </div>

                <div>

                    <label>

                        College

                    </label>

                    <select
                        value={selectedCollege}
                        onChange={(e) =>
                            setSelectedCollege(
                                e.target.value
                            )
                        }
                    >

                        <option value="">
                            Select College
                        </option>

                        {
                            colleges.map((college) => (

                                <option
                                    key={college.id}
                                    value={college.id}
                                >
                                    {college.collegeName}
                                </option>

                            ))
                        }

                    </select>

                </div>

            </div>

            <button

                className="search-btn"

                onClick={() =>

                    onSearch(selectedCollege)

                }

            >

                Search College

            </button>

        </div>

    );

}

export default CollegeSearch;