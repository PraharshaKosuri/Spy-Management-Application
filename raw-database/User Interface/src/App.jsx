import React from 'react'
import { Routes, Route, Navigate } from 'react-router-dom'
import Login from './components/Login'
import Dashboard from './components/Dashboard'
const PrivateRoute=({ children })=>
{
  const token=localStorage.getItem('token')
  return token?children:<Navigate to="/login" />
}
export default function App() 
{
  return 
  (
    <Routes>
      <Route path="/login" element={<Login />} />
      <Route path="/" element={<PrivateRoute><Dashboard /></PrivateRoute>} />
    </Routes>
  )
}
