import React, { useEffect, useState } from 'react'
import axios from 'axios'
import SpyTable from './SpyTable'
import './styles.css'
export default function Dashboard()
{
  const [spies,setSpies]=useState([])
  const role=localStorage.getItem('role')
  const token=localStorage.getItem('token')
  const api=axios.create
  ({
    baseURL:'http://localhost:8080',
    headers:{Authorization:`Bearer ${token}`}
  })
  useEffect(()=>
  {
    api.get('/Spy').then(res=>setSpies(res.data)).catch(()=>{})
  }, [])
  const [form,setForm]=useState({ codeName:'', realName:'', nationality:'',clearanceLevel: 1,specialty:'',status:'ACTIVE'})
  const createSpy=async()=>
  {
    await api.post('/Spy', form)
    const res=await api.get('/Spy')
    setSpies(res.data)
  }
  return 
  (
    <div className="dash">
      <header>
        <h2>Welcome,{localStorage.getItem('username')}</h2>
        <button onClick={()=>{localStorage.clear();window.location.href='/login' }}>Logout</button>
      </header>
      <SpyTable spies={spies} isAdmin={role==='ROLE_ADMIN'} refresh={async()=>{const res=await api.get('/Spy');setSpies(res.data)}}api={api} />
      {
	role==='ROLE_ADMIN' && 
      (
        <div className="panel">
          <h3>Create Spy</h3>
          <div className="form-grid">
            <input placeholder="Code Name" onChange={e=>setForm({...form,codeName:e.target.value})} />
            <input placeholder="Real Name" onChange={e=>setForm({...form,realName:e.target.value})} />
            <input placeholder="Nationality" onChange={e=>setForm({...form,nationality:e.target.value})} />
            <input placeholder="Clearance Level" type="number" onChange={e=>setForm({...form,clearanceLevel:parseInt(e.target.value||'0')})} />
            <input placeholder="Specialty" onChange={e=>setForm({...form, specialty:e.target.value})} />
            <input placeholder="Status" onChange={e=>setForm({...form, status:e.target.value})} />
          </div>
          <button onClick={createSpy}>Add Spy</button>
        </div>
      )}
    </div>
  )
}
