import { useState, useEffect } from "react";
import TeacherSidebar from "../components/TeacherSidebar";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

function TeacherSessions() {
  const navigate = useNavigate();

  const [sessionName, setSessionName] = useState("");
  const [batchNo, setBatchNo] = useState("");
  const [sessionType, setSessionType] = useState("MORNING");

  const [sessions, setSessions] = useState([]);

  useEffect(() => {
    loadSessions();
  }, []);

  const loadSessions = async () => {
    try {
      const token = localStorage.getItem("token");

const response = await api.get(
  "/sessions/all",
  {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  }
);

      setSessions(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  const generateQR = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await api.post(
        "/sessions/create",
        {
          sessionName,
          batchNo: Number(batchNo),
          sessionType,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      loadSessions();

      navigate(
        `/session-details/${response.data.sessionId}`
      );
    } catch (error) {
      console.error(error);

      alert(
        error.response?.data ||
          "Failed to create session"
      );
    }
  };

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
          <h1>📚 Teacher Sessions</h1>
          <p>Create and manage attendance sessions.</p>
        </div>

        <div className="history-card">
          <h2>➕ Create New Session</h2>

          <div
            style={{
              display: "grid",
              gap: "20px",
              marginTop: "20px",
            }}
          >
            <input
              type="text"
              placeholder="Session Name"
              value={sessionName}
              onChange={(e) =>
                setSessionName(e.target.value)
              }
              className="form-control"
            />

            <input
              type="number"
              placeholder="Batch No"
              value={batchNo}
              onChange={(e) =>
                setBatchNo(e.target.value)
              }
              className="form-control"
            />

            <select
              value={sessionType}
              onChange={(e) =>
                setSessionType(e.target.value)
              }
              className="form-control"
            >
              <option value="MORNING">
                MORNING
              </option>

              <option value="AFTERNOON">
                AFTERNOON
              </option>
            </select>

            <button
              className="create-btn"
              style={{
                padding: "12px",
              }}
              onClick={generateQR}
            >
              Generate QR
            </button>
          </div>
        </div>

        <div
          className="history-card"
          style={{
            marginTop: "30px",
          }}
        >
          <h2>📋 Previous Sessions</h2>

          <table className="table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Session Name</th>
                <th>Batch</th>
                <th>Type</th>
                <th>Created Time</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {sessions.map((session) => (
                <tr
                  key={session.sessionId}
                >
                  <td>
                    {session.sessionId}
                  </td>

                  <td>
                    {session.sessionName}
                  </td>

                  <td>
                    {session.batchNo}
                  </td>

                  <td>
                    {session.sessionType}
                  </td>

                  <td>
                    {session.createdTime}
                  </td>

                  <td>
                    <span
                      className={
                        session.active
                          ? "status-badge present"
                          : "status-badge absent"
                      }
                    >
                      {session.active
                        ? "ACTIVE"
                        : "CLOSED"}
                    </span>
                  </td>

                  <td>
                    <button
                      className="create-btn"
                      style={{
                        padding: "8px 14px",
                      }}
                      onClick={() =>
                        navigate(
                          `/attendance/${session.sessionId}`
                        )
                      }
                    >
                      View Details
                    </button>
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

export default TeacherSessions;