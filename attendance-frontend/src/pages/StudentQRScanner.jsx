import { useEffect, useRef, useState } from "react";
import { Html5QrcodeScanner } from "html5-qrcode";
import Sidebar from "../components/Sidebar";
import api from "../services/api";

function StudentQRScanner() {
  const [message, setMessage] = useState("");
  const scannerRef = useRef(null);

  const onScanSuccess = async (decodedText) => {
    try {
      const rollNo = localStorage.getItem("rollNo");

      const response = await api.post("/attendance/scan", {
        rollNo,
        token: decodedText,
      });

      setMessage("✅ " + response.data);

      if (scannerRef.current) {
        scannerRef.current.clear().catch(() => {});
      }
    } catch (error) {
      if (error.response) {
        setMessage("❌ " + error.response.data);
      } else {
        setMessage("❌ Server Error");
      }
    }
  };

  const onScanFailure = (error) => {
    // ignore scan failures
  };

  useEffect(() => {
    console.log("Scanner Page Loaded");

    if (!document.getElementById("reader")) {
      console.log("Reader div not found");
      return;
    }

    try {
      scannerRef.current = new Html5QrcodeScanner(
        "reader",
        {
          fps: 10,
          qrbox: 250,
          rememberLastUsedCamera: true,
        },
        false
      );

      console.log("Scanner Created");

      scannerRef.current.render(
        onScanSuccess,
        onScanFailure
      );

      console.log("Render Called");
    } catch (err) {
      console.error("Scanner Error:", err);
    }

    return () => {
      if (scannerRef.current) {
        scannerRef.current
          .clear()
          .catch(() => {});
      }
    };
  }, []);

  return (
    <div className="dashboard-layout">
      <Sidebar />

      <div
        style={{
          marginLeft: "300px",
          padding: "40px",
        }}
      >
        <div className="history-card">
          <h1>📷 QR Attendance Scanner</h1>

          <p>
            Scan the QR code shown by your
            teacher.
          </p>

          <div
            id="reader"
            style={{
              width: "500px",
              maxWidth: "100%",
              marginTop: "20px",
            }}
          ></div>

          {message && (
            <div
              style={{
                marginTop: "20px",
                padding: "15px",
                borderRadius: "10px",
                background: "#f4f4f4",
                fontWeight: "600",
              }}
            >
              {message}
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default StudentQRScanner;