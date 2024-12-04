import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import { HOSTUSER, HOSTDEVICE } from '../hosts.js';

const ClientDashboard = () => {
  const [devices, setDevices] = useState<any[]>([]);
  const [errorMessage, setErrorMessage] = useState<string>("");
  const navigate = useNavigate();

  const userId = sessionStorage.getItem("clientId");

  useEffect(() => {
    if (userId) {
      console.log("Fetching devices for userId:", userId);

      const apiUrl = `${HOSTDEVICE.backend_api}/user/devices/${userId}`;

      axios
        .get(apiUrl)
        .then((response) => {
          console.log("Response from backend:", response);
          if (Array.isArray(response.data)) {
            setDevices(response.data);
          } else {
            setErrorMessage("No devices found.");
          }
        })
        .catch((error) => {
          console.error("Error fetching devices:", error);
          setErrorMessage("Error loading devices.");
        });
    }
  }, [userId]);

  const handleLogout = () => {
    sessionStorage.clear();
    navigate("/");
  };

  return (
    <div style={containerStyle}>
      <div style={headerStyle}>
        <h1>Welcome to the Client Dashboard</h1>
        <button onClick={handleLogout} style={logoutButtonStyle}>
          Logout
        </button>
      </div>

      {errorMessage && <p style={errorStyle}>{errorMessage}</p>}

      <div>
        <h2>Your Devices</h2>
        {devices.length > 0 ? (
          <ul style={devicesListStyle}>
            {devices.map((device: any, index: number) => (
              <li key={index} style={deviceItemStyle}>
                <strong>{device.description}</strong>
                <p>{device.address}</p>
                <p>Max Hourly Consumption: {device.maxHourlyConsumption} kWh</p>
              </li>
            ))}
          </ul>
        ) : (
          <p>No devices found.</p>
        )}
      </div>
    </div>
  );
};

const containerStyle: React.CSSProperties = {
  padding: "20px",
};

const headerStyle: React.CSSProperties = {
  display: "flex",
  justifyContent: "space-between",
  alignItems: "center",
  marginBottom: "20px",
};

const logoutButtonStyle: React.CSSProperties = {
  padding: "10px 20px",
  fontSize: "16px",
  cursor: "pointer",
  backgroundColor: "#ff4d4f",
  border: "none",
  color: "white",
  borderRadius: "5px",
};

const errorStyle: React.CSSProperties = {
  color: "red",
};

const devicesListStyle: React.CSSProperties = {
  listStyleType: "none",
  paddingLeft: "0",
};

const deviceItemStyle: React.CSSProperties = {
  padding: "10px",
  border: "1px solid #ddd",
  margin: "5px 0",
  borderRadius: "5px",
};

export default ClientDashboard;
