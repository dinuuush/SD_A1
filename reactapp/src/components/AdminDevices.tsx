import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

const AdminDevices = () => {
  const [devices, setDevices] = useState<any[]>([]);
  const [users, setUsers] = useState<any[]>([]);
  const [errorMessage, setErrorMessage] = useState<string>("");
  const [showAddDeviceForm, setShowAddDeviceForm] = useState(false);
  const [showUpdateDeviceForm, setShowUpdateDeviceForm] = useState(false);
  const [showLinkDeviceForm, setShowLinkDeviceForm] = useState(false);
  const [selectedDeviceId, setSelectedDeviceId] = useState<number | null>(null);
  const [selectedUserId, setSelectedUserId] = useState<number | null>(null);
  const [newDevice, setNewDevice] = useState({
    description: "",
    address: "",
    maxHourlyConsumption: "",
  });
  const [updatedDevice, setUpdatedDevice] = useState<any>({
    id_device: "",
    description: "",
    address: "",
    maxHourlyConsumption: "",
  });
  const navigate = useNavigate();

  useEffect(() => {
    fetchDevices();
  }, []);

  const fetchDevices = () => {
    axios
      .get("http://localhost:8081/admin/devices/getDevices")
      .then((response) => {
        if (Array.isArray(response.data)) {
          setDevices(response.data);
        } else {
          setDevices([]);
          setErrorMessage("No devices found.");
        }
      })
      .catch((error) => {
        console.error("Error fetching devices:", error);
        setErrorMessage("Error loading devices.");
      });
  };

  const fetchUsers = () => {
    axios
      .get("http://localhost:8082/admin/user/getUsers")
      .then((response) => {
        console.log("Fetched Users:", response.data);
        setUsers(response.data);
      })
      .catch((error) => {
        console.error("Error fetching users:", error);
        setErrorMessage("Error loading users.");
      });
  };

  const handleLogout = () => {
    navigate("/admin-dashboard");
  };

  const handleAddDevice = () => {
    axios
      .post("http://localhost:8081/admin/devices/insertDevice", newDevice)
      .then(() => {
        setShowAddDeviceForm(false);
        fetchDevices();
      })
      .catch((error) => console.error("Error adding device:", error));
  };

  const handleUpdateDevice = (deviceId: number) => {
    const deviceToUpdate = {
      description: updatedDevice.description,
      address: updatedDevice.address,
      maxHourlyConsumption: updatedDevice.maxHourlyConsumption,
    };

    axios
      .put(
        `http://localhost:8081/admin/devices/updateDevice/${deviceId}`,
        deviceToUpdate
      )
      .then(() => {
        setShowUpdateDeviceForm(false); // Hide the form after successful update
        fetchDevices(); // Refresh the device list after the update
      })
      .catch((error) => console.error("Error updating device:", error));
  };

  const deleteDevice = (id: number) => {
    axios
      .delete(`http://localhost:8081/admin/devices/deleteDevice/${id}`)
      .then(() => {
        fetchDevices();
      })
      .catch((error) => console.error("Error deleting device:", error));
  };

  const linkDevice = () => {
    if (selectedDeviceId && selectedUserId) {
      axios
        .put(
          `http://localhost:8081/admin/devices/linkDeviceToUser/${selectedDeviceId}/${selectedUserId}`
        )
        .then(() => {
          setShowLinkDeviceForm(false);
          fetchDevices();
        })
        .catch((error) => console.error("Error linking device:", error));
    }
  };

  const unlinkDevice = (deviceId: number) => {
    axios
      .put(
        `http://localhost:8081/admin/devices/unlinkDeviceFromUser/${deviceId}`
      )
      .then(() => {
        fetchDevices(); // Refresh the device list after unlinking
      })
      .catch((error) => console.error("Error unlinking device:", error));
  };

  const openLinkDeviceForm = (deviceId: number) => {
    setSelectedDeviceId(deviceId);
    setShowLinkDeviceForm(true);
    fetchUsers();
  };

  const openUpdateForm = (device: any) => {
    setUpdatedDevice(device);
    setShowUpdateDeviceForm(true);
  };

  return (
    <div style={containerStyle}>
      <div style={headerStyle}>
        <h1>Hi, Admin!</h1>
        <button onClick={handleLogout} style={logoutButtonStyle}>
          Back
        </button>
      </div>

      {errorMessage && <p style={errorStyle}>{errorMessage}</p>}

      <div>
        <h2>Devices</h2>
        <button
          onClick={() => setShowAddDeviceForm(true)}
          style={addButtonStyle}
        >
          + Add Device
        </button>
        {devices.length > 0 ? (
          <ul style={devicesListStyle}>
            {devices.map((device: any, index: number) => (
              <li key={index} style={deviceItemStyle}>
                <span style={deviceDetailStyle}>
                  <strong>Description:</strong> {device.description}
                </span>
                <span style={deviceDetailStyle}>
                  <strong>Address:</strong> {device.address}
                </span>
                <span style={deviceDetailStyle}>
                  <strong>Max Hourly Consumption:</strong>{" "}
                  {device.maxHourlyConsumption} kWh
                </span>
                <span style={deviceDetailStyle}>
                  <strong>Status:</strong> {device.user ? "Linked" : "Free"}
                </span>
                <button
                  onClick={() => deleteDevice(device.id_device)}
                  style={deleteButtonStyle}
                >
                  Delete
                </button>
                {!device.user ? (
                  <button
                    onClick={() => openLinkDeviceForm(device.id_device)}
                    style={linkButtonStyle}
                  >
                    Link
                  </button>
                ) : (
                  <button
                    onClick={() => unlinkDevice(device.id_device)}
                    style={unlinkButtonStyle}
                  >
                    Unlink
                  </button>
                )}
                <button
                  onClick={() => {
                    setUpdatedDevice({
                      description: device.description,
                      address: device.address,
                      maxHourlyConsumption: device.maxHourlyConsumption,
                      id_device: device.id_device,
                    });
                    setShowUpdateDeviceForm(true);
                  }}
                  style={updateButtonStyle}
                >
                  Update
                </button>
              </li>
            ))}
          </ul>
        ) : (
          <p>No devices found.</p>
        )}
      </div>

      {showUpdateDeviceForm && updatedDevice.id_device && (
        <div style={formStyle}>
          <h3>Update Device</h3>
          <input
            type="text"
            placeholder="Description"
            value={updatedDevice.description}
            onChange={(e) =>
              setUpdatedDevice({
                ...updatedDevice,
                description: e.target.value,
              })
            }
          />
          <input
            type="text"
            placeholder="Address"
            value={updatedDevice.address}
            onChange={(e) =>
              setUpdatedDevice({ ...updatedDevice, address: e.target.value })
            }
          />
          <input
            type="text"
            placeholder="Max Hourly Consumption"
            value={updatedDevice.maxHourlyConsumption}
            onChange={(e) =>
              setUpdatedDevice({
                ...updatedDevice,
                maxHourlyConsumption: e.target.value,
              })
            }
          />
          <button onClick={() => handleUpdateDevice(updatedDevice.id_device)}>
            Update Device
          </button>
          <button onClick={() => setShowUpdateDeviceForm(false)}>Cancel</button>
        </div>
      )}

      {showLinkDeviceForm && (
        <div style={formStyle}>
          <h3>Link Device to User</h3>
          <select
            onChange={(e) => setSelectedUserId(Number(e.target.value))}
            defaultValue=""
          >
            <option value="" disabled>
              Select User
            </option>
            {users.map((user: any) => (
              <option key={user.id_user} value={user.id_user}>
                {user.name}
              </option>
            ))}
          </select>
          <button onClick={linkDevice}>Link Device</button>
          <button onClick={() => setShowLinkDeviceForm(false)}>Cancel</button>
        </div>
      )}

      {showAddDeviceForm && (
        <div style={formStyle}>
          <h3>Add New Device</h3>
          <input
            type="text"
            placeholder="Description"
            value={newDevice.description}
            onChange={(e) =>
              setNewDevice({ ...newDevice, description: e.target.value })
            }
          />
          <input
            type="text"
            placeholder="Address"
            value={newDevice.address}
            onChange={(e) =>
              setNewDevice({ ...newDevice, address: e.target.value })
            }
          />
          <input
            type="text"
            placeholder="Max Hourly Consumption"
            value={newDevice.maxHourlyConsumption}
            onChange={(e) =>
              setNewDevice({
                ...newDevice,
                maxHourlyConsumption: e.target.value,
              })
            }
          />
          <button onClick={handleAddDevice}>Add Device</button>
          <button onClick={() => setShowAddDeviceForm(false)}>Cancel</button>
        </div>
      )}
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
  display: "flex",
  flexWrap: "wrap",
  gap: "10px",
  justifyContent: "flex-start",
  alignItems: "center",
};

const deviceDetailStyle: React.CSSProperties = {
  flex: "1 1 auto",
};

const unlinkButtonStyle: React.CSSProperties = {
  padding: "5px 10px",
  backgroundColor: "#ff4d4f",
  color: "white",
  border: "none",
  borderRadius: "5px",
  cursor: "pointer",
  marginLeft: "10px",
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

const linkButtonStyle: React.CSSProperties = {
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

export default AdminDevices;
