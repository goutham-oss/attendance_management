import { useEffect, useState } from "react";
import api from "../services/api";
import Sidebar from "../components/Sidebar";

function StudentProfile() {

  const [student, setStudent] = useState(null);

  useEffect(() => {

    const fetchProfile = async () => {

      try {

        const rollNo =
          localStorage.getItem("rollNo");

        const token =
          localStorage.getItem("token");

        const response = await api.get(
          `/students/profile/${rollNo}`,
          {
            headers: {
              Authorization:
                `Bearer ${token}`
            }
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
          padding: "40px"
        }}
      >

        <div className="hero-card">

          <h1>
            Student Profile
          </h1>

          <p>
            Personal Information
          </p>

        </div>

        <div
          className="history-card"
          style={{
            marginTop: "30px"
          }}
        >

          <div className="row">

            <div className="col-md-6 mb-4">
              <strong>Name</strong>
              <p>{student.name}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>Roll Number</strong>
              <p>{student.rollNo}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>Email</strong>
              <p>{student.email}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>mobile</strong>
              <p>{student.mobile}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>Batch</strong>
              <p>{student.batchNo}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>Branch</strong>
              <p>{student.branch}</p>
            </div>

            <div className="col-md-6 mb-4">
              <strong>Section</strong>
              <p>{student.section}</p>
            </div>

          </div>

        </div>

      </div>

    </div>
  );
}

export default StudentProfile;