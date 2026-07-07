import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../services/api";

function Login() {

  const navigate = useNavigate();

  const [role, setRole] = useState("STUDENT");
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const handleLogin = async (e) => {

    e.preventDefault();

    try {

      let response;

      if (role === "STUDENT") {

        response = await api.post(
          "/students/login",
          {
            rollNo: username,
            password: password
          }
        );

      } else if (role === "TEACHER") {

        response = await api.post(
          "/teachers/login",
          {
            email: username,
            password: password
          }
        );

      } else {

        response = await api.post(
          "/admin/login",
          {
            username: username,
            password: password
          }
        );

      }

      localStorage.setItem(
  "token",
  response.data.token
);

localStorage.setItem(
  "rollNo",
  username
);

localStorage.setItem(
  "role",
  response.data.role
);

      if (response.data.role === "STUDENT") {

        navigate("/student-dashboard");

      } else if (
        response.data.role === "TEACHER"
      ) {

        navigate("/teacher-dashboard");

      } else {

        navigate("/admin-dashboard");
      }

    } catch (error) {

  console.log("FULL ERROR:", error);

  if (error.response) {

    console.log("STATUS:", error.response.status);
    console.log("DATA:", error.response.data);

    alert(
      "Error " +
      error.response.status +
      " : " +
      JSON.stringify(error.response.data)
    );

  } else {

    alert(error.message);
  }
}
  };

  return (

    <div
      className="container mt-5"
      style={{ maxWidth: "600px" }}
    >

      <div className="card p-4 shadow">

        <h2 className="text-center mb-4">
          Attendance Management System
        </h2>

        <form onSubmit={handleLogin}>

          <div className="mb-3">

            <label className="form-label">
              Role
            </label>

            <select
              className="form-control"
              value={role}
              onChange={(e) =>
                setRole(e.target.value)
              }
            >

              <option value="STUDENT">
                Student
              </option>

              <option value="TEACHER">
                Teacher
              </option>

              <option value="ADMIN">
                Admin
              </option>

            </select>

          </div>

          <div className="mb-3">

            <label className="form-label">

                {
                role === "STUDENT"
                    ? "Roll Number"
                    : role === "TEACHER"
                    ? "Email"
                    : "Username"
                }

            </label>

           <input
                type="text"
                className="form-control"
                placeholder={
                    role === "STUDENT"
                    ? "Enter Roll Number"
                    : role === "TEACHER"
                    ? "Enter Email"
                    : "Enter Username"
                }
                value={username}
                onChange={(e) =>
                    setUsername(e.target.value)
                }
                required
            />

          </div>

          <div className="mb-3">

            <label className="form-label">
              Password
            </label>

            <input
              type="password"
              className="form-control"
              value={password}
              onChange={(e) =>
                setPassword(e.target.value)
              }
              required
            />

          </div>

          <button
            type="submit"
            className="btn btn-primary w-100"
          >
            Login
          </button>

        </form>

      </div>

    </div>
  );
}

export default Login;