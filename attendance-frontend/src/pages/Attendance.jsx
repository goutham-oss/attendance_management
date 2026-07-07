import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/Sidebar";

function Attendance() {
  const [history, setHistory] = useState([]);
  const [filteredHistory, setFilteredHistory] = useState([]);
  const [filter, setFilter] = useState("ALL");

  useEffect(() => {
    const fetchAttendance = async () => {
      try {
        const rollNo = localStorage.getItem("rollNo");
        const token = localStorage.getItem("token");

        const response = await api.get(
          `/students/history/${rollNo}`,
          {
            headers: {
              Authorization: `Bearer ${token}`,
            },
          }
        );

        setHistory(response.data);
        setFilteredHistory(response.data);

      } catch (error) {
        console.error(error);
        alert("Failed to load attendance");
      }
    };

    fetchAttendance();
  }, []);

  const handleFilter = (value) => {
    setFilter(value);

    if (value === "ALL") {
      setFilteredHistory(history);
    } else {
      setFilteredHistory(
        history.filter(
          (record) => record.status === value
        )
      );
    }
  };

  const presentCount = history.filter(
    (record) => record.status === "PRESENT"
  ).length;

  const absentCount = history.filter(
    (record) => record.status === "ABSENT"
  ).length;

  const totalClasses = history.length;

  const attendancePercentage =
    totalClasses === 0
      ? 0
      : Math.round(
          (presentCount / totalClasses) * 100
        );

  return (
    <div className="dashboard-layout">

      <Sidebar />

      <div
        style={{
          marginLeft: "300px",
          padding: "40px",
        }}
      >

        <div className="hero-card">
          <h1>📋 Attendance Records</h1>
          <p>
            View your attendance history and statistics.
          </p>
        </div>

        <div className="stats-grid">

          <div className="stat-card">
            <h3>Attendance %</h3>
            <h1>{attendancePercentage}%</h1>
          </div>

          <div className="stat-card">
            <h3>Present</h3>
            <h1>{presentCount}</h1>
          </div>

          <div className="stat-card">
            <h3>Absent</h3>
            <h1>{absentCount}</h1>
          </div>

          <div className="stat-card">
            <h3>Total Classes</h3>
            <h1>{totalClasses}</h1>
          </div>

        </div>

        <div className="history-card">

          <div
            style={{
              display: "flex",
              justifyContent: "space-between",
              alignItems: "center",
              marginBottom: "20px",
            }}
          >
            <h2>Attendance History</h2>

            <select
              value={filter}
              onChange={(e) =>
                handleFilter(e.target.value)
              }
              className="form-control"
              style={{
                width: "180px",
              }}
            >
              <option value="ALL">
                All Records
              </option>

              <option value="PRESENT">
                Present
              </option>

              <option value="ABSENT">
                Absent
              </option>

            </select>
          </div>

          <table className="table">

            <thead>
              <tr>
                <th>Date</th>
                <th>Session</th>
                <th>Status</th>
              </tr>
            </thead>

            <tbody>

              {filteredHistory.map(
                (record, index) => (

                  <tr key={index}>
                    <td>
                      {record.attendanceDate}
                    </td>

                    <td>
                      {record.sessionType}
                    </td>

                    <td>
                      <span
                        className={
                          record.status ===
                          "PRESENT"
                            ? "status-badge present"
                            : "status-badge absent"
                        }
                      >
                        {record.status}
                      </span>
                    </td>
                  </tr>

                )
              )}

            </tbody>

          </table>

        </div>

      </div>

    </div>
  );
}

export default Attendance;