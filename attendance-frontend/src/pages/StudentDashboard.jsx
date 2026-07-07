import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/Sidebar";
import StatCard from "../components/StatCard";
import AttendanceChart from "../components/AttendanceChart";
import AttendanceProgress from "../components/AttendanceProgress";

function StudentDashboard() {
  const [student, setStudent] = useState(null);
  const [history, setHistory] = useState([]);

  useEffect(() => {
    const fetchDashboard = async () => {
      try {
        const rollNo = localStorage.getItem("rollNo");
        const token = localStorage.getItem("token");

        console.log("ROLL:", rollNo);
console.log("TOKEN:", token);

        const dashboardResponse = await api.get(
          `/students/dashboard/${rollNo}`,
          {
            headers: {
              Authorization: `Bearer ${token}`,
            },
          }
        );

        const historyResponse = await api.get(
          `/students/history/${rollNo}`,
          {
            headers: {
              Authorization: `Bearer ${token}`,
            },
          }
        );

        setStudent(dashboardResponse.data);
        setHistory(historyResponse.data);

      } catch (error) {
        console.error(error);
        alert("Failed to load dashboard");
      }
    };

    fetchDashboard();
  }, []);

  if (!student) {
    return <h2>Loading...</h2>;
  }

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

  <div className="hero-avatar">
    {student.name?.charAt(0).toUpperCase()}
  </div>

  <div>
    <h1>
      👋 Welcome, {student.name}
    </h1>

    <p>
      Track your attendance and stay on target throughout the semester.
    </p>
  </div>

</div>

        <div className="stats-grid">

          

          <StatCard
            title="Attendance %"
            value={`${student.attendancePercentage}%`}
          />

          <StatCard
            title="Present Classes"
            value={student.presentCount}
          />

          <StatCard
            title="Total Classes"
            value={student.totalClasses}
          />

          <StatCard
  title="Attendance Status"
  value={
    student.attendancePercentage < 60
      ? "Critical"
      : student.attendancePercentage < 75
      ? "Warning"
      : "Safe"
  }
/>

        </div>
 
<div className="analytics-grid">

  <AttendanceProgress
    percentage={
      student.attendancePercentage
    }
  />

  <AttendanceChart />

</div>

        <div className="history-card">

          <h2>
            Attendance History
          </h2>

          <table className="table">

            <thead>
              <tr>
                <th>Date</th>
                <th>Session</th>
                <th>Status</th>
              </tr>
            </thead>

            <tbody>

              {history.map((record, index) => (

                <tr key={index}>
                  <td>{record.attendanceDate}</td>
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

export default StudentDashboard;