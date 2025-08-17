import React, { useState } from 'react'
import axios from 'axios'
import './styles.css'
export default function Login()
{
  const [username,setUsername]=useState('')
  const [password,setPassword]=useState('')
  const [error,setError]=useState('')

  const handleSubmit=async(e)=> 
  {
    e.preventDefault()
    setError('')
    try 
    {
      const res=await axios.post('http://localhost:8080/auth/login',{username,password})
      localStorage.setItem('token',res.data.token)
      localStorage.setItem('role',res.data.role)
      localStorage.setItem('username',res.data.username)
      window.location.href='/'
    } catch(err) 
    {
      setError('Invalid credentials')
    }
  }
  return 
  (
    <div className="login-wrapper">
      <div className="login-card">
        <img src="/logo.webp" alt="RAW Logo" className="logo" />
        <h2>RAW Database</h2>
        <form onSubmit={handleSubmit}>
          <input placeholder="Username" value={username} onChange={e=>setUsername(e.target.value)} />
          <input type="password" placeholder="Password" value={password} onChange={e=>setPassword(e.target.value)} />
          <button type="submit">Login</button>
          {error && <div className="error">{error}</div>}
        </form>
      </div>
    </div>
  )
}
