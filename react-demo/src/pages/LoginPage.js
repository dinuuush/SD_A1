import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import {HOSTUSER} from "../commons/hosts";

const LoginPage = () => {
    const [name, setName] = useState('');
    const [password, setPassword] = useState('');
    const [errorMessage, setErrorMessage] = useState('');
    const navigate = useNavigate();

    const handleLogin = async (event) => {
        event.preventDefault();
        try {
            const response = await axios.post(HOSTUSER+'/login', {
                name,
                password
            });

            if (response.status === 200) {
                const { userRole, userId } = response.data;
                localStorage.setItem('userId', userId);
                if (userRole === 'ADMIN') {
                    navigate('/admin');
                } else if (userRole === 'CLIENT') {
                    navigate('/user');
                }
            }
        } catch (error) {
            if (error.response && error.response.status === 404) {
                setErrorMessage('Invalid credentials');
            } else {
                setErrorMessage('An error occurred. Please try again later.');
            }
        }
    };

    return (
        <div className="login-container">
            <h2>Login</h2>
            {errorMessage && <p className="error">{errorMessage}</p>}
            <form onSubmit={handleLogin}>
                <label>
                    Username:
                    <input
                        type="text"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        required
                    />
                </label>
                <label>
                    Password:
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                </label>
                <button type="submit">Login</button>
            </form>
        </div>
    );
};

export default LoginPage;
