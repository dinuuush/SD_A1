import React, { useState } from "react";
import Button from "./Button";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import { HOSTUSER, HOSTDEVICE } from '../hosts.js';

const Login = () => {
  const [name, setName] = useState("");
  const [password, setPassword] = useState("");
  const [errorMessages, setErrorMessages] = useState("");
  const [successMessage, setSuccessMessage] = useState("");

  const navigate = useNavigate();

  const handleLogin = async () => {
    setErrorMessages("");
    setSuccessMessage("");

    if (name && password) {
      console.log("Attempting to send login request:", { name, password });

      const apiUrl = `${HOSTUSER.backend_api}/login`;

      try {
        const response = await axios.post(apiUrl, {
          name,
          password,
        });

        console.log("Response received from backend:", response.data);

        const responseText: string = response.data;
        const [clientId, role] = responseText.split(":");

        sessionStorage.setItem("clientId", clientId);
        sessionStorage.setItem("role", role);

        if (role === "ADMIN") {
          navigate("/admin-dashboard");
        } else if (role === "CLIENT") {
          navigate("/client-dashboard");
        }

        // If login is successful
        setSuccessMessage(`Login Successful: ${response.data}`);
      } catch (error) {
        if (axios.isAxiosError(error)) {
          if (error.response && error.response.status === 404) {
            setErrorMessages("Invalid credentials. Please try again.");
          } else {
            setErrorMessages(
              "An unexpected error occurred. Please try again later."
            );
          }
        }
      }
    } else {
      alert("Please enter both name and password.");
    }
  };

  return (
    <div style={containerStyle}>
      <h2 style={headerStyle}>Login</h2>
      <form style={formStyle} onSubmit={(e) => e.preventDefault()}>
        <label style={labelStyle}>Name:</label>
        <input
          type="text"
          value={name}
          onChange={(e) => setName(e.target.value)}
          style={inputStyle}
          placeholder="Enter your name"
        />

        <label style={labelStyle}>Password:</label>
        <input
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          style={inputStyle}
          placeholder="Enter your password"
        />

        <Button color="primary" onClick={handleLogin}>
          Login
        </Button>
      </form>
    </div>
  );
};

const containerStyle: React.CSSProperties = {
  display: "flex",
  flexDirection: "column",
  alignItems: "center",
  justifyContent: "center",
  height: "100vh",
  backgroundColor: "#f5f5f5",
};

const headerStyle: React.CSSProperties = {
  fontSize: "2rem",
  marginBottom: "1rem",
};

const formStyle: React.CSSProperties = {
  display: "flex",
  flexDirection: "column",
  width: "300px",
};

const labelStyle: React.CSSProperties = {
  marginBottom: "0.5rem",
  fontSize: "1rem",
};

const inputStyle: React.CSSProperties = {
  padding: "0.5rem",
  marginBottom: "1rem",
  fontSize: "1rem",
  borderRadius: "4px",
  border: "1px solid #ccc",
};

export default Login;
