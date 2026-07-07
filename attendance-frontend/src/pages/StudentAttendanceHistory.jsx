import { useEffect, useState } from "react";
import StudentSidebar from "../components/Sidebar";
import api from "../services/api";

function StudentAttendanceHistory() {

  const [attendance, setAttendance] = useState([]);

  useEffect(() => {
    loadAttendance();
  }, []);

  const loadAttendance = async () => {

    try {

      const token = localStorage.getItem("token");
      const rollNo = localStorage.getItem("rollNo");

      const response = await api.get(
        `/attendance/student/${rollNo}`,
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      );

      setAttendance(response.data);

    } catch (error) {
      console.error(error);
    }
  };

  const presentCount =
    attendance.filter(
      a => a.status === "PRESENT"
    ).length;

  const absentCount =
    attendance.filter(
      a => a.status === "ABSENT"
    ).length;

  const attendanceRate =
    attendance.length > 0
      ? Math.round(
          (presentCount / attendance.length) * 100
        )
      : 0;

  return (
    <div className="dashboard-layout">

      <Sidebar />

      <div
        style={{
          marginLeft: "300px",
          padding: "30px",
          width: "100%"
        }}
      >

        <div className="history-card">

          <div className="hero-card">

            <h1>📚 Attendance History</h1>

            <p>
              Track your attendance performance
              and session history.
            </p>

          </div>

          <div className="stats-grid">

            <div className="stat-card">
              <h3>{attendance.length}</h3>
              <p>Total Sessions</p>
            </div>

            <div className="stat-card">
              <h3>{presentCount}</h3>
              <p>Present</p>
            </div>

            <div className="stat-card">
              <h3>{absentCount}</h3>
              <p>Absent</p>
            </div>

            <div className="stat-card">
              <h3>{attendanceRate}%</h3>
              <p>Attendance Rate</p>
            </div>

          </div>

          <h2>Attendance Records</h2>

          <table className="table">

            <thead>

              <tr>
                <th>Date</th>
                <th>Session Type</th>
                <th>Status</th>
              </tr>

            </thead>

            <tbody>

              {attendance.map((record, index) => (

                <tr key={index}>

                  <td>{record.date}</td>

                  <td>{record.sessionType}</td>

                  <td>

                    <span
                      className={
                        record.status === "PRESENT"
                          ? "status-badge present"
                          : "status-badge absent"
                      }
                    >
                      {record.status}
                    </span>

                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

    </div>
  );
}

export default StudentAttendanceHistory;