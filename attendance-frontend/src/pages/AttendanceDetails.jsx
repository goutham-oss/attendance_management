import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import TeacherSidebar from "../components/TeacherSidebar";
import api from "../services/api";

function AttendanceDetails() {
  const { sessionId } = useParams();

  const [students, setStudents] = useState([]);
  const [session, setSession] = useState(null);

  useEffect(() => {
    loadAttendance();
    loadSession();
  }, []);

  const loadAttendance = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await api.get(
        `/attendance/session/${sessionId}`,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setStudents(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  const loadSession = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await api.get(
        `/sessions/${sessionId}`,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setSession(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  const totalStudents = students.length;

  const presentStudents = students.filter(
    (student) => student.status === "PRESENT"
  ).length;

  const absentStudents = students.filter(
    (student) => student.status === "ABSENT"
  ).length;

  const attendancePercentage =
    totalStudents === 0
      ? 0
      : Math.round(
          (presentStudents / totalStudents) * 100
        );

  return (
    <div className="dashboard-layout">
      <TeacherSidebar />

      <div
  style={{
    marginLeft: "270px",
    padding: "30px",
    width: "calc(100vw - 270px)",
    minHeight: "100vh"
  }}
>
        <div
  className="history-card"
  style={{
    width: "100%",
    maxWidth: "100%",
    padding: "40px"
  }}
>
          {/* HERO SECTION */}

          <div className="hero-card">
  <div>
    <h1>Attendance Analytics</h1>
    <p>
      View attendance records and statistics
      for this session.
    </p>
  </div>
</div>

          {/* SESSION INFO */}

          {session && (
            <div
              style={{
                display: "grid",
                gridTemplateColumns:
                  "repeat(auto-fit,minmax(220px,1fr))",
                gap: "20px",
                marginTop: "30px",
                marginBottom: "35px",
              }}
            >
              <div className="stat-card">
                <h3>Session Name</h3>
                <p>{session.sessionName}</p>
              </div>

              <div className="stat-card">
                <h3>Batch</h3>
                <p>{session.batchNo}</p>
              </div>

              <div className="stat-card">
                <h3>Type</h3>
                <p>{session.sessionType}</p>
              </div>

              <div className="stat-card">
                <h3>Status</h3>

                <span className="status-badge present">
                  ACTIVE
                </span>
              </div>
            </div>
          )}

          {/* HEADER */}

          <div
            style={{
              display: "flex",
              justifyContent:
                "space-between",
              alignItems: "center",
              marginBottom: "20px",
            }}
          >
            <h2>Attendance Details</h2>

            <button
              className="create-btn"
              onClick={loadAttendance}
            >
              🔄 Refresh
            </button>
          </div>

          {/* STATISTICS */}

          <div
            style={{
              display: "grid",
              gridTemplateColumns:
                "repeat(auto-fit,minmax(220px,1fr))",
              gap: "25px",
              marginBottom: "40px",
            }}
          >
            <div
              className="stat-card"
              style={{
                borderLeft:
                  "6px solid #4f46e5",
              }}
            >
              <h3>{totalStudents}</h3>
              <p>Total Students</p>
            </div>

            <div
              className="stat-card"
              style={{
                borderLeft:
                  "6px solid #10b981",
              }}
            >
              <h3>{presentStudents}</h3>
              <p>Present</p>
            </div>

            <div
              className="stat-card"
              style={{
                borderLeft:
                  "6px solid #ef4444",
              }}
            >
              <h3>{absentStudents}</h3>
              <p>Absent</p>
            </div>

            <div
              className="stat-card"
              style={{
                borderLeft:
                  "6px solid #f59e0b",
              }}
            >
              <h3>
                {attendancePercentage}%
              </h3>

              <p>Attendance Rate</p>
            </div>
          </div>

          {/* TABLE */}

          <table className="table">
            <thead>
              <tr>
                <th>Roll No</th>
                <th>Name</th>
                <th>Status</th>
              </tr>
            </thead>

            <tbody>
              {students.length > 0 ? (
                students.map(
                  (student, index) => (
                    <tr key={index}>
                      <td>
                        {student.rollNo}
                      </td>

                      <td>
                        {
                          student.studentName
                        }
                      </td>

                      <td>
                        <span
                          className={
                            student.status ===
                            "PRESENT"
                              ? "status-badge present"
                              : "status-badge absent"
                          }
                        >
                          {student.status}
                        </span>
                      </td>
                    </tr>
                  )
                )
              ) : (
                <tr>
                  <td
                    colSpan="3"
                    style={{
                      textAlign:
                        "center",
                      padding:
                        "30px",
                    }}
                  >
                    No attendance
                    records found.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default AttendanceDetails;