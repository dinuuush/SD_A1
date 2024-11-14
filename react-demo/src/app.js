import React from 'react';

import LoginPage from './pages/LoginPage';
import AdminPage from './pages/AdminPage';
import UserPage from './pages/UserPage';
import {Route, Router} from "react-router-dom";

function App() {
    return (
        <Router>
            <Routes>
                <Route path="/" element={<Navigate to="/login"/>}/>
                <Route path="/login" element={<LoginPage />}/>
                <Route path="/admin-page" element={<AdminPage />}/>
                <Route path="/user-page" element={<UserPage />}/>
            </Routes>
        </Router>
    )
}

export default App;
