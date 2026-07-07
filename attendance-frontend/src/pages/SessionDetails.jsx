import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import TeacherSidebar from "../components/TeacherSidebar";
import api from "../services/api";
import QRCode from "react-qr-code";

function SessionDetails() {

  const { id } = useParams();

  const [session, setSession] = useState(null);

  useEffect(() => {
    loadSession();
  }, []);

  const loadSession = async () => {

    try {

      const token =
        localStorage.getItem("token");

      const response =
        await api.get(
          `/sessions/${id}`,
          {
            headers: {
              Authorization:
                `Bearer ${token}`,
            },
          }
        );

      setSession(response.data);

    } catch (error) {

      console.error(error);

    }
  };

  if (!session) {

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
          <h1>📷 Session Details</h1>
        </div>

        <div className="history-card">

          <h2>{session.sessionName}</h2>

          <p>
            Batch:
            {" "}
            {session.batchNo}
          </p>

          <p>
            Type:
            {" "}
            {session.sessionType}
          </p>

          <p>
            Session ID:
            {" "}
            {session.sessionId}
          </p>

          <div
  style={{
    marginTop: "30px",
    textAlign: "center",
  }}
>
  <h3>Attendance QR Code</h3>

  <div
    style={{
      background: "white",
      padding: "20px",
      width: "fit-content",
      margin: "20px auto",
      borderRadius: "12px",
    }}
  >
    <QRCode
      value={session.qrToken}
      size={250}
    />
  </div>

  <p>
    Token:
    {" "}
    {session.qrToken}
  </p>
</div>

        </div>

      </div>

    </div>
  );
}

export default SessionDetails;