import React from "react";
import { useNavigate } from "react-router-dom";
import Button from "./Button";

const AdminDashboard = () => {
  const navigate = useNavigate();

  // Handle logout function
  const handleLogout = () => {
    sessionStorage.clear(); // Clear session storage or any other auth data
    navigate("/"); // Redirect to the login page or home page
  };

  return (
    <div style={containerStyle}>
      <h1>Admin Dashboard</h1>
      <div style={buttonContainerStyle}>
        <Button color="primary" onClick={() => navigate("/admin-devices")}>
          Manage Devices
        </Button>
        <Button color="primary" onClick={() => navigate("/admin-clients")}>
          Manage Clients
        </Button>
        <Button color="danger" onClick={handleLogout}>
          Logout
        </Button>
      </div>
    </div>
  );
};

// Styles
const containerStyle: React.CSSProperties = {
  display: "flex",
  flexDirection: "column",
  alignItems: "center",
  justifyContent: "center",
  height: "100vh",
  backgroundColor: "#f5f5f5",
};

const buttonContainerStyle: React.CSSProperties = {
  display: "flex",
  flexDirection: "column",
  gap: "20px",
  marginTop: "20px",
};

export default AdminDashboard;
