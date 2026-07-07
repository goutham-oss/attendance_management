import { useEffect, useState } from "react";
import api from "../services/api";
import TeacherSidebar from "../components/TeacherSidebar";
import StatCard from "../components/StatCard";
import { useNavigate } from "react-router-dom";

function TeacherDashboard() {

  const navigate = useNavigate();

  const [dashboard, setDashboard] = useState(null);

  const [sessions, setSessions] = useState([]);

  useEffect(() => {

    const fetchData = async () => {

      try {

        const token = localStorage.getItem("token");

        const config = {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        };

        const batchNo = 4;

        const dashboardRes = await api.get(
          `/teachers/dashboard/${batchNo}`,
          config
        );

        setDashboard(dashboardRes.data);

        // Temporary Demo Sessions
        setSessions([
          {
            id: 1,
            sessionName: "Java Lab",
            sessionType: "MORNING",
            date: "2026-06-06",
            status: "ACTIVE",
          },
          {
            id: 2,
            sessionName: "DBMS",
            sessionType: "AFTERNOON",
            date: "2026-06-05",
            status: "CLOSED",
          },
          {
            id: 3,
            sessionName: "Python Lab",
            sessionType: "MORNING",
            date: "2026-06-04",
            status: "CLOSED",
          },
        ]);

      } catch (err) {

        console.log(err);

        alert("Failed to load dashboard");

      }
    };

    fetchData();

  }, []);

  if (!dashboard) {

    return <h2>Loading...</h2>;

  }

  return (

    <div className="dashboard-layout">

     <TeacherSidebar />
      <div
        style={{
          marginLeft: "300px",
          padding: "40px",
        }}
      >

        <div className="hero-card">

          <h1>
          Teacher Dashboard
          </h1>

          <p>
            Manage attendance sessions and monitor students.
          </p>

        </div>

        <div className="stats-grid">

          <StatCard
            title="Students"
            value={dashboard.totalStudents}
          />

          <StatCard
            title="Present Today"
            value={dashboard.presentToday}
          />

          <StatCard
            title="Absent Today"
            value={dashboard.absentToday}
          />

          <StatCard
            title="Defaulters"
            value={dashboard.defaulters}
          />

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

            <h2>
              📚 Recent Sessions
            </h2>

            <button
  className="create-btn"
  onClick={() => navigate("/teacher-sessions")}
>
  + Create Session
</button>

          </div>

          <table className="table">

            <thead>

              <tr>

                <th>ID</th>

                <th>Session Name</th>

                <th>Type</th>

                <th>Date</th>

                <th>Status</th>

              </tr>

            </thead>

            <tbody>

              {sessions.map((session) => (

                <tr key={session.id}>

                  <td>{session.id}</td>

                  <td>{session.sessionName}</td>

                  <td>{session.sessionType}</td>

                  <td>{session.date}</td>

                  <td>

                    <span
                      className={
                        session.status === "ACTIVE"
                          ? "status-badge present"
                          : "status-badge absent"
                      }
                    >
                      {session.status}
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

export default TeacherDashboard;