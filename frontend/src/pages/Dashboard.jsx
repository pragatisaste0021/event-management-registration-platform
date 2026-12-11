
import { useEffect, useState } from 'react'
import axios from 'axios'
import { Link, useNavigate } from 'react-router-dom'

function Dashboard() {
  const [organization, setOrganization] = useState(null)
  const [error, setError] = useState('')

  const navigate = useNavigate()

  const handleLogout = () => {
    localStorage.clear()
    navigate('/login')
  }

  useEffect(() => {
    const fetchOrganization = async () => {
      try {
        const token = localStorage.getItem('token')

        const response = await axios.get(
          'http://localhost:8080/api/organizations/me',
          {
            headers: {
              Authorization: `Bearer ${token}`
            }
          }
        )

        setOrganization(response.data)
      } catch (err) {
        setError('Unable to load organization details')
      }
    }

    fetchOrganization()
  }, [])

  if (error) return <div className="alert alert-danger">{error}</div>
  if (!organization) return <p className="text-center mt-5">Loading...</p>

  return (
    <div className="container mt-5">
      <h2>Organization Dashboard</h2>
      <hr />

      <div className="d-flex gap-2 my-3">
        <Link to="/events" className="btn btn-primary">
            My Events
        </Link>

        <Link to="/events/create" className="btn btn-success">
            Create Event
        </Link>

        <button onClick={handleLogout} className="btn btn-danger">
            Logout
        </button>
      </div>

      <div className="card shadow p-4 mt-4">
        <h4>{organization.name}</h4>
        <p><strong>Email:</strong> {organization.email}</p>
        <p><strong>Phone:</strong> {organization.phone}</p>
        <p><strong>Description:</strong> {organization.description}</p>
      </div>
    </div>
  )
}

export default Dashboard
