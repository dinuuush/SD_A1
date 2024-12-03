import React from "react";
import { Navigate } from "react-router-dom";

interface ProtectedRouteProps {
  children: JSX.Element;
  allowedRoles: string[];
}

const ProtectedRoute = ({ children, allowedRoles }: ProtectedRouteProps) => {
  const role = sessionStorage.getItem("role");

  if (!role || !allowedRoles.includes(role)) {
    // Redirect to login if the role is not allowed
    return <Navigate to="/" />;
  }

  return children;
};

export default ProtectedRoute;
