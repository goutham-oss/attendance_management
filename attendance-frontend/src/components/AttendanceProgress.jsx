import { CircularProgressbar } from "react-circular-progressbar";
import "react-circular-progressbar/dist/styles.css";

function AttendanceProgress({ percentage }) {

  let progressColor = "#22c55e"; // Green

  if (percentage < 60) {
    progressColor = "#ef4444"; // Red
  } else if (percentage < 75) {
    progressColor = "#f59e0b"; // Orange
  }

  return (
    <div className="progress-card">

      <h3>Attendance Progress</h3>

      <div
        style={{
          width: "220px",
          height: "220px",
          margin: "20px auto",
        }}
      >
        <CircularProgressbar
          value={percentage}
          text={`${percentage}%`}
          styles={{
            path: {
              stroke: progressColor,
              strokeLinecap: "round",
            },
            trail: {
              stroke: "#ecebff",
            },
            text: {
              fill: progressColor,
              fontSize: "16px",
              fontWeight: "bold",
            },
          }}
        />
      </div>

      <p className="progress-text">
        Current Attendance
      </p>

    </div>
  );
}

export default AttendanceProgress;