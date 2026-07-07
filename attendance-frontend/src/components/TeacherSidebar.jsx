import { Link, useLocation, useNavigate } from "react-router-dom";
import {
  FaHome,
  FaClipboardList,
  FaUser,
  FaSignOutAlt,
  FaThLarge
} from "react-icons/fa";

function TeacherSidebar() {

  const location = useLocation();
  const navigate = useNavigate();

  const logout = () => {

    localStorage.clear();
    navigate("/");

  };

  const menuItems = [

    {
      name: "Dashboard",
      icon: <FaHome />,
      path: "/teacher-dashboard",
    },

    {
  name: "Sessions",
  path: "/teacher-sessions",
  icon: <FaThLarge />
},

    {
      name: "Attendance",
      icon: <FaClipboardList />,
      path: "/teacher-attendance",
    },

    {
      name: "Profile",
      icon: <FaUser />,
      path: "/teacher-profile",
    },

  ];

  return (

    <div className="sidebar">

      <div className="logo-section">

        <h1>AMS</h1>

        <p>Attendance System</p>

      </div>

      <div className="menu-section">

        {menuItems.map((item) => (

          <Link
            key={item.name}
            to={item.path}
            className={
              location.pathname === item.path
                ? "menu-item active"
                : "menu-item"
            }
          >

            {item.icon}

            <span>{item.name}</span>

          </Link>

        ))}

      </div>

      <button
        className="logout-btn"
        onClick={logout}
      >

        <FaSignOutAlt />

        Logout

      </button>

    </div>

  );
}

export default TeacherSidebar;