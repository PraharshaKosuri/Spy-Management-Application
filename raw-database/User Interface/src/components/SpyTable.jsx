import React from 'react'
export default function SpyTable({ spies, isAdmin, refresh, api })
{
  const del=async (id)=> 
  {
    await api.delete(`/Spy/${id}`)
    await refresh()
  }
  return (
    <div className="panel">
      <h3>Agents</h3>
      <table>
        <thead>
          <tr>
            <th>ID</th><th>Code Name</th><th>Real Name</th><th>Nationality</th><th>Clearance</th><th>Specialty</th><th>Status</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {spies.map(s=>(
            <tr key={s.id}>
              <td>{s.id}</td>
              <td>{s.codeName}</td>
              <td>{s.realName}</td>
              <td>{s.nationality}</td>
              <td>{s.clearanceLevel}</td>
              <td>{s.specialty}</td>
              <td>{s.status}</td>
              <td>
                {isAdmin?<button onClick={()=>del(s.id)}>Delete</button>:<span>Read-only</span>}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
