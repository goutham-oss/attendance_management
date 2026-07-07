import {
  ResponsiveContainer,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  CartesianGrid,
} from "recharts";

function AttendanceChart() {

  const data = [
    { day: "Mon", sessions: 2 },
    { day: "Tue", sessions: 1 },
    { day: "Wed", sessions: 0 },
    { day: "Thu", sessions: 2 },
    { day: "Fri", sessions: 1 },
  ];

  return (
    <div className="chart-card">

      <h3>Weekly Attendance</h3>

      <ResponsiveContainer
        width="100%"
        height={300}
      >
        <BarChart data={data}>

          <CartesianGrid
            strokeDasharray="3 3"
          />

          <XAxis dataKey="day" />

          <YAxis
            domain={[0, 2]}
            ticks={[0, 1, 2]}
          />

          <Tooltip />

          <Bar
            dataKey="sessions"
            fill="#6c63ff"
            radius={[8, 8, 0, 0]}
          />

        </BarChart>
      </ResponsiveContainer>

    </div>
  );
}

export default AttendanceChart;