import React from 'react';
import { useState } from 'react';
import axios from "axios";

const UserPage = () => {
    const [devices, setDevices] = React.useState([]);
    const [error, setError] = useState('');
    const userId = localStorage.getItem('userId');
    useEffect(() => {
        const fetchUserDevices = async () => {
            try {
                const response = await axios.get(`http://localhost:8081/user/devices/${userId}`);
                if (response.status === 200) {
                    setDevices(response.data);
                } else {
                    setDevices([]);
                }
            } catch (err) {
                setError('Failed to fetch devices.');
            }
        };
        fetchUserDevices();
    }, [userId]);

    return (
        <div>
            <h1>User Devices</h1>
            {error && <p className="error">{error}</p>}
            {devices.length === 0 ? (
                <p>No devices found.</p>
            ) : (
                <ul>
                    {devices.map((device) => (
                        <li key={device.id_device}>
                            <h3>{device.description}</h3>
                            <p>Address: {device.address}</p>
                            <p>Max Hourly Consumption: {device.maxHourlyConsumption}</p>
                        </li>
                    ))}
                </ul>
            )}
        </div>
    );
};

export default UserPage;