
import { useState } from 'react'
import axios from 'axios'
import { Link, useNavigate } from 'react-router-dom'

function Signup() {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    phone: '',
    password: '',
    logoUrl: '',
    description: ''
  })

  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)
  const navigate = useNavigate()

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSignup = async (e) => {
    e.preventDefault()
    setError('')
    setLoading(true)

    try {
      await axios.post(
        'http://localhost:8080/api/auth/signup',
        formData
      )

      alert('Organization registered successfully!')
      navigate('/login')
    } catch (err) {
      setError(err.response?.data?.message || 'Signup failed')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container d-flex justify-content-center align-items-center min-vh-100 py-4">
      <div className="card shadow p-4" style={{ width: '450px' }}>
        <h2 className="text-center mb-4">Organization Signup</h2>

        {error && <div className="alert alert-danger">{error}</div>}

        <form onSubmit={handleSignup}>
          {[
            { name: 'name', label: 'Organization Name', type: 'text' },
            { name: 'email', label: 'Email', type: 'email' },
            { name: 'phone', label: 'Phone', type: 'tel' },
            { name: 'password', label: 'Password', type: 'password' },
            { name: 'logoUrl', label: 'Logo URL', type: 'url' }
          ].map((field) => (
            <div className="mb-3" key={field.name}>
              <label className="form-label">{field.label}</label>
              <input
                type={field.type}
                name={field.name}
                className="form-control"
                value={formData[field.name]}
                onChange={handleChange}
                required={field.name !== 'logoUrl'}
              />
            </div>
          ))}

          <div className="mb-3">
            <label className="form-label">Description</label>
            <textarea
              name="description"
              className="form-control"
              rows="3"
              value={formData.description}
              onChange={handleChange}
            />
          </div>

          <button className="btn btn-primary w-100" disabled={loading}>
            {loading ? 'Creating Account...' : 'Create Account'}
          </button>
        </form>

        <p className="text-center mt-3 mb-0">
          Already registered? <Link to="/login">Login</Link>
        </p>
      </div>
    </div>
  )
}

export default Signup
