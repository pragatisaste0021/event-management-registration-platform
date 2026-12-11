
import { useState } from 'react'
import axios from 'axios'
import { useNavigate } from 'react-router-dom'

function CreateEvent() {
  const navigate = useNavigate()
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const [formData, setFormData] = useState({
    name: '',
    description: '',
    category: '',
    startDateTime: '',
    endDateTime: '',
    venue: '',
    location: '',
    eventMode: 'OFFLINE',
    organizerName: '',
    contactEmail: '',
    bannerUrl: ''
  })

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')
    setLoading(true)

    try {
      const token = localStorage.getItem('token')

      await axios.post(
        'http://localhost:8080/api/events',
        formData,
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      )

      alert('Event created successfully!')
      navigate('/events')
    } catch (err) {
      setError(err.response?.data?.message || 'Unable to create event')
    } finally {
      setLoading(false)
    }
  }

  const fields = [
    { name: 'name', label: 'Event Name', type: 'text', required: true },
    { name: 'category', label: 'Category', type: 'text', required: true },
    { name: 'startDateTime', label: 'Start Date & Time', type: 'datetime-local', required: true },
    { name: 'endDateTime', label: 'End Date & Time', type: 'datetime-local' },
    { name: 'venue', label: 'Venue', type: 'text' },
    { name: 'location', label: 'Location', type: 'text' },
    { name: 'organizerName', label: 'Organizer Name', type: 'text' },
    { name: 'contactEmail', label: 'Contact Email', type: 'email' },
    { name: 'bannerUrl', label: 'Banner Image URL', type: 'url' }
  ]

  return (
    <div className="container mt-5 mb-5">
      <h2>Create New Event</h2>
      <p className="text-muted">Enter your event details below.</p>

      <div className="card shadow p-4 mt-4">
        {error && <div className="alert alert-danger">{error}</div>}

        <form onSubmit={handleSubmit}>
          <div className="row">
            {fields.map((field) => (
              <div className="col-md-6 mb-3" key={field.name}>
                <label className="form-label">{field.label}</label>
                <input
                  type={field.type}
                  name={field.name}
                  className="form-control"
                  value={formData[field.name]}
                  onChange={handleChange}
                  required={field.required}
                />
              </div>
            ))}
          </div>

          <div className="mb-3">
            <label className="form-label">Event Mode</label>
            <select
              name="eventMode"
              className="form-select"
              value={formData.eventMode}
              onChange={handleChange}
              required
            >
              <option value="OFFLINE">Offline</option>
              <option value="ONLINE">Online</option>
              <option value="HYBRID">Hybrid</option>
            </select>
          </div>

          <div className="mb-3">
            <label className="form-label">Description</label>
            <textarea
              name="description"
              className="form-control"
              rows="4"
              value={formData.description}
              onChange={handleChange}
            />
          </div>

          <button className="btn btn-primary" disabled={loading}>
            {loading ? 'Creating...' : 'Create Event'}
          </button>

          <button
            type="button"
            className="btn btn-secondary ms-2"
            onClick={() => navigate('/events')}
          >
            Cancel
          </button>
        </form>
      </div>
    </div>
  )
}

export default CreateEvent
