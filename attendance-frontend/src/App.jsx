import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./pages/Login";
import StudentDashboard from "./pages/StudentDashboard";
import TeacherDashboard from "./pages/TeacherDashboard";
import AdminDashboard from "./pages/AdminDashboard";
import StudentProfile from "./pages/StudentProfile";
import Profile from "./pages/Profile";
import Attendance from "./pages/Attendance";
import TeacherSessions from "./pages/TeacherSessions";
import TeacherAttendance from "./pages/TeacherAttendance";
import TeacherProfile from "./pages/TeacherProfile";
import SessionDetails from "./pages/SessionDetails";
import AttendanceDetails from "./pages/AttendanceDetails";
import StudentAttendanceHistory
from "./pages/StudentAttendanceHistory";
import StudentQRScanner
from "./pages/StudentQRScanner";
function App() {
  return (
    <BrowserRouter>
      <Routes>

        <Route
          path="/"
          element={<Login />}
        />

        <Route
          path="/student-dashboard"
          element={<StudentDashboard />}
        />

        <Route
          path="/teacher-dashboard"
          element={<TeacherDashboard />}
        />

        <Route
          path="/admin-dashboard"
          element={<AdminDashboard />}
        />

        <Route
  path="/student-profile"
  element={<StudentProfile />}
/>

<Route
  path="/profile"
  element={<Profile />}
/>

<Route
  path="/student-attendance"
  element={<Attendance />}
/>

<Route
  path="/teacher-sessions"
  element={<TeacherSessions />}
/>

<Route
  path="/teacher-attendance"
  element={<TeacherAttendance />}
/>

<Route
  path="/teacher-profile"
  element={<TeacherProfile />}
/>

<Route
  path="/session-details/:id"
  element={<SessionDetails />}
/>

<Route
  path="/attendance/:sessionId"
  element={<AttendanceDetails />}
/>

<Route
  path="/student-attendance"
  element={<StudentAttendanceHistory />}
/>

<Route
  path="/scan-qr"
  element={<StudentQRScanner />}
/>
      </Routes>
    </BrowserRouter>
  );
}

export default App;