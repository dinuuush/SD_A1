import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import { HOSTUSER, HOSTDEVICE } from '../hosts.js';


const AdminClients = () => {
  const [clients, setClients] = useState<any[]>([]);
  const [errorMessage, setErrorMessage] = useState<string>("");
  const [showAddClientForm, setShowAddClientForm] = useState(false);
  const [newClient, setNewClient] = useState({
    name: "",
    role: "",
    password: "",
  });
  const [updatedClient, setUpdatedClient] = useState<any>({
    name: "",
    role: "",
    password: "",
  });
  const navigate = useNavigate();

  useEffect(() => {
    fetchClients();
  }, []);

  const fetchClients = () => {
    const apiUrl = `${HOSTUSER.backend_api}/admin/user/getUsers`;

    axios
      .get(apiUrl)
      .then((response) => {
        if (Array.isArray(response.data)) {
          setClients(response.data);
        } else {
          setClients([]);
          setErrorMessage("No clients found.");
        }
      })
      .catch((error) => {
        console.error("Error fetching clients:", error);
        setErrorMessage("Error loading clients.");
      });
  };

  const handleLogout = () => {
    navigate("/admin-dashboard");
  };

  const handleAddClient = () => {
    const userCreateDTO = {
      name: newClient.name,
      role: newClient.role,
      password: newClient.password,
    };

    const apiUrl = `${HOSTUSER.backend_api}/admin/user/addUser`;

    axios
      .post(apiUrl, userCreateDTO)
      .then(() => {
        setShowAddClientForm(false);
        fetchClients();
      })
      .catch((error) => {
        console.error("Error adding client:", error);
        setErrorMessage("Error adding client.");
      });
  };

  const handleUpdateClient = (clientId: number) => {
    const clientToUpdate = {
      name: updatedClient.name,
      role: updatedClient.role,
      password: updatedClient.password,
    };

    const apiUrl = `${HOSTUSER.backend_api}/admin/user/updateUser/${clientId}`;

    axios
      .put(
        apiUrl,
        clientToUpdate
      )
      .then(() => {
        setShowAddClientForm(false);
        fetchClients();
      })
      .catch((error) => console.error("Error updating client:", error));
  };

  const deleteClient = (id: number) => {
    const apiUrl = `${HOSTUSER.backend_api}/admin/user/deleteUser/${id}`;

    axios
      .delete(apiUrl)
      .then(() => {
        fetchClients();
      })
      .catch((error) => {
        console.error("Error deleting client:", error);
        setErrorMessage("Error deleting client.");
      });
  };

  return (
    <div style={containerStyle}>
      <div style={headerStyle}>
        <h1>Admin Clients</h1>
        <button onClick={handleLogout} style={logoutButtonStyle}>
          Back
        </button>
      </div>

      {errorMessage && <p style={errorStyle}>{errorMessage}</p>}

      <div>
        <h2>Clients</h2>
        <button
  onClick={() => {
    setUpdatedClient({ name: "", role: "", password: "" }); 
    setNewClient({ name: "", role: "", password: "" }); 
    setShowAddClientForm(true); 
  }}
  style={addButtonStyle}
>
  + Add Client
</button>

        {clients.length > 0 ? (
          <ul style={clientsListStyle}>
            {clients.map((client: any, index: number) => (
              <li key={index} style={clientItemStyle}>
                <span style={clientDetailStyle}>
                  <strong>Name:</strong> {client.name}
                </span>
                <span style={clientDetailStyle}>
                  <strong>Role:</strong> {client.role}
                </span>
                <button
                  onClick={() => deleteClient(client.id_user)}
                  style={deleteButtonStyle}
                >
                  Delete
                </button>
                <button
                  onClick={() => {
                    setUpdatedClient({
                      name: client.name,
                      role: client.role,
                      password: client.password,
                      id_user: client.id_user,
                    });
                    setShowAddClientForm(true);
                  }}
                  style={updateButtonStyle}
                >
                  Update
                </button>
              </li>
            ))}
          </ul>
        ) : (
          <p>No clients found.</p>
        )}
      </div>

      {showAddClientForm && (
        <div style={formStyle}>
          <h3>{updatedClient.id_user ? "Update Client" : "Add New Client"}</h3>
          <input
            type="text"
            placeholder="Name"
            value={updatedClient.name || newClient.name}
            onChange={(e) =>
              updatedClient.id_user
                ? setUpdatedClient({
                    ...updatedClient,
                    name: e.target.value,
                  })
                : setNewClient({ ...newClient, name: e.target.value })
            }
          />
          <input
            type="text"
            placeholder="Role"
            value={updatedClient.role || newClient.role}
            onChange={(e) =>
              updatedClient.id_user
                ? setUpdatedClient({
                    ...updatedClient,
                    role: e.target.value,
                  })
                : setNewClient({ ...newClient, role: e.target.value })
            }
          />
          <input
            type="password"
            placeholder="Password"
            value={updatedClient.password || newClient.password}
            onChange={(e) =>
              updatedClient.id_user
                ? setUpdatedClient({
                    ...updatedClient,
                    password: e.target.value,
                  })
                : setNewClient({ ...newClient, password: e.target.value })
            }
          />
          <button
            onClick={() =>
              updatedClient.id_user
                ? handleUpdateClient(updatedClient.id_user)
                : handleAddClient()
            }
          >
            {updatedClient.id_user ? "Update Client" : "Add Client"}
          </button>
          <button onClick={() => setShowAddClientForm(false)}>Cancel</button>
        </div>
      )}
    </div>
  );
};

// Styles for the buttons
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

const clientsListStyle: React.CSSProperties = {
  listStyleType: "none",
  paddingLeft: "0",
};

const clientItemStyle: React.CSSProperties = {
  padding: "10px",
  border: "1px solid #ddd",
  margin: "5px 0",
  borderRadius: "5px",
  display: "flex",
  flexWrap: "wrap",
  gap: "10px",
  justifyContent: "flex-start",
  alignItems: "center",
};

const clientDetailStyle: React.CSSProperties = {
  flex: "1 1 auto",
};

const addButtonStyle: React.CSSProperties = {
  padding: "10px",
  backgroundColor: "#28a745",
  color: "white",
  border: "none",
  borderRadius: "5px",
  cursor: "pointer",
  marginBottom: "10px",
};

const deleteButtonStyle: React.CSSProperties = {
  padding: "5px 10px",
  backgroundColor: "#ff4d4f",
  color: "white",
  border: "none",
  borderRadius: "5px",
  cursor: "pointer",
  marginLeft: "10px",
};

const updateButtonStyle: React.CSSProperties = {
  padding: "5px 10px",
  backgroundColor: "#007bff",
  color: "white",
  border: "none",
  borderRadius: "5px",
  cursor: "pointer",
  marginLeft: "10px",
};

const formStyle: React.CSSProperties = {
  display: "flex",
  flexDirection: "column",
  gap: "10px",
  padding: "10px",
  border: "1px solid #ddd",
  marginTop: "10px",
  borderRadius: "5px",
};

export default AdminClients;
