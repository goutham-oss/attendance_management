import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/Sidebar";

function Profile() {
  const [student, setStudent] = useState(null);

  useEffect(() => {
    const fetchProfile = async () => {
      try {
        const rollNo = localStorage.getItem("rollNo");
        const token = localStorage.getItem("token");

        const response = await api.get(
          `/students/dashboard/${rollNo}`,
          {
            headers: {
              Authorization: `Bearer ${token}`,
            },
          }
        );

        setStudent(response.data);

      } catch (error) {
        console.error(error);
        alert("Failed to load profile");
      }
    };

    fetchProfile();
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
        <div className="profile-hero">

  <div className="avatar-circle">
    {student.name.charAt(0)}
  </div>

  <div>
    <h1>{student.name}</h1>

    <p>{student.rollNo}</p>

    <p>
      {student.branch} • Section {student.section}
    </p>
  </div>

</div>

<div className="profile-card">

  <div className="profile-grid">

            <div className="profile-item">
              <label>Name</label>
              <h3>{student.name}</h3>
            </div>

            <div className="profile-item">
              <label>Roll Number</label>
              <h3>{student.rollNo}</h3>
            </div>

            <div className="profile-item">
              <label>Email</label>
              <h3>{student.email}</h3>
            </div>

            <div className="profile-item">
              <label>Mobile</label>
              <h3>{student.phone}</h3>
            </div>

            <div className="profile-item">
              <label>Batch</label>
              <h3>{student.batchNo}</h3>
            </div>

            <div className="profile-item">
              <label>Branch</label>
              <h3>{student.branch}</h3>
            </div>

            <div className="profile-item">
              <label>Section</label>
              <h3>{student.section}</h3>
            </div>

            <div className="profile-item">
              <label>Attendance</label>
              <h3>{student.attendancePercentage}%</h3>
            </div>

          </div>

        </div>
      </div>

    </div>
  );
}

export default Profile;