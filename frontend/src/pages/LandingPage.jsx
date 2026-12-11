
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams } from 'react-router-dom'

function LandingPage() {
  const { id } = useParams()
  const [loading, setLoading] = useState(false)
  const [message, setMessage] = useState('')

  const [formData, setFormData] = useState({
    heading: '',
    description: '',
    highlights: '',
    bannerImageUrl: '',
    primaryColor: '#0d6efd',
    secondaryColor: '#212529',
    fontFamily: 'Arial'
  })

  useEffect(() => {
    const fetchLandingPage = async () => {
      try {
        const token = localStorage.getItem('token')

        const response = await axios.get(
          `http://localhost:8080/api/events/${id}/landing-page`,
          {
            headers: { Authorization: `Bearer ${token}` }
          }
        )

        setFormData({
          heading: response.data.heading || '',
          description: response.data.description || '',
          highlights: response.data.highlights || '',
          bannerImageUrl: response.data.bannerImageUrl || '',
          primaryColor: response.data.primaryColor || '#0d6efd',
          secondaryColor: response.data.secondaryColor || '#212529',
          fontFamily: response.data.fontFamily || 'Arial'
        })
      } catch (err) {
        // No landing page exists yet; keep the empty form.
      }
    }

    fetchLandingPage()
  }, [id])

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setLoading(true)
    setMessage('')

    try {
      const token = localStorage.getItem('token')

      await axios.put(
        `http://localhost:8080/api/events/${id}/landing-page`,
        formData,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setMessage('Landing page saved successfully!')
    } catch (err) {
      setMessage(
        err.response?.data?.message || 'Unable to save landing page'
      )
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container mt-5 mb-5">
      <h2>Event Landing Page Builder</h2>
      <p className="text-muted">Customize your public event page.</p>

      {message && <div className="alert alert-info">{message}</div>}

      <div className="card shadow p-4 mt-4">
        <form onSubmit={handleSubmit}>
          <div className="mb-3">
            <label className="form-label">Page Heading</label>
            <input
              name="heading"
              className="form-control"
              value={formData.heading}
              onChange={handleChange}
              required
            />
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

          <div className="mb-3">
            <label className="form-label">Event Highlights</label>
            <textarea
              name="highlights"
              className="form-control"
              rows="3"
              value={formData.highlights}
              onChange={handleChange}
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Banner Image URL</label>
            <input
              name="bannerImageUrl"
              type="url"
              className="form-control"
              value={formData.bannerImageUrl}
              onChange={handleChange}
            />
          </div>

          <div className="row">
            <div className="col-md-6 mb-3">
              <label className="form-label">Primary Color</label>
              <input
                name="primaryColor"
                type="color"
                className="form-control form-control-color"
                value={formData.primaryColor}
                onChange={handleChange}
              />
            </div>

            <div className="col-md-6 mb-3">
              <label className="form-label">Secondary Color</label>
              <input
                name="secondaryColor"
                type="color"
                className="form-control form-control-color"
                value={formData.secondaryColor}
                onChange={handleChange}
              />
            </div>
          </div>

          <div className="mb-3">
            <label className="form-label">Font Family</label>
            <select
              name="fontFamily"
              className="form-select"
              value={formData.fontFamily}
              onChange={handleChange}
            >
              <option value="Arial">Arial</option>
              <option value="Georgia">Georgia</option>
              <option value="Verdana">Verdana</option>
              <option value="Tahoma">Tahoma</option>
            </select>
          </div>

          <button className="btn btn-primary" disabled={loading}>
            {loading ? 'Saving...' : 'Save Landing Page'}
          </button>
        </form>
      </div>
    </div>
  )
}

export default LandingPage
