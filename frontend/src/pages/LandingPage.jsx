
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams } from 'react-router-dom'

const sectionTypes = [
  'About the Event',
  'Event Schedule',
  'Speakers / Guests',
  'Sponsors',
  'Venue Details',
  'FAQs',
  'Contact Information'
]

function LandingPage() {
  const { id } = useParams()

  const [loading, setLoading] = useState(false)
  const [fetching, setFetching] = useState(true)
  const [message, setMessage] = useState('')
  const [preview, setPreview] = useState(false)

  const [formData, setFormData] = useState({
    heading: '',
    description: '',
    highlights: '',
    bannerImageUrl: '',
    primaryColor: '#0d6efd',
    secondaryColor: '#212529',
    fontFamily: 'Arial',
    sections: []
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
          fontFamily: response.data.fontFamily || 'Arial',
          sections: response.data.sections || []
        })
      } catch (err) {
        // No landing page exists yet.
      } finally {
        setFetching(false)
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

  const addSection = (type) => {
    const newSection = {
      id: `${Date.now()}-${Math.random()}`,
      type,
      title: type,
      content: ''
    }

    setFormData({
      ...formData,
      sections: [...formData.sections, newSection]
    })
  }

  const updateSection = (index, field, value) => {
    const updatedSections = [...formData.sections]

    updatedSections[index] = {
      ...updatedSections[index],
      [field]: value
    }

    setFormData({
      ...formData,
      sections: updatedSections
    })
  }

  const removeSection = (index) => {
    setFormData({
      ...formData,
      sections: formData.sections.filter((_, i) => i !== index)
    })
  }

  const moveSection = (index, direction) => {
    const updatedSections = [...formData.sections]
    const newIndex = index + direction

    if (newIndex < 0 || newIndex >= updatedSections.length) return

    ;[updatedSections[index], updatedSections[newIndex]] =
      [updatedSections[newIndex], updatedSections[index]]

    setFormData({
      ...formData,
      sections: updatedSections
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

  if (fetching) {
    return <div className="container mt-5">Loading landing page...</div>
  }

  if (preview) {
    return (
      <div
        className="container mt-5 mb-5"
        style={{
          fontFamily: formData.fontFamily,
          color: formData.secondaryColor
        }}
      >
        <button
          className="btn btn-secondary mb-4"
          onClick={() => setPreview(false)}
        >
          Back to Editor
        </button>

        <div
          className="p-5 rounded text-center mb-4"
          style={{
            backgroundColor: formData.primaryColor,
            color: '#ffffff'
          }}
        >
          {formData.bannerImageUrl && (
            <img
              src={formData.bannerImageUrl}
              alt="Event banner"
              className="img-fluid mb-3 rounded"
              style={{ maxHeight: '300px', objectFit: 'cover' }}
            />
          )}

          <h1>{formData.heading || 'Your Event Heading'}</h1>
          <p>{formData.description}</p>
        </div>

        {formData.highlights && (
          <section className="card p-4 mb-4">
            <h3 style={{ color: formData.primaryColor }}>Highlights</h3>
            <p>{formData.highlights}</p>
          </section>
        )}

        {formData.sections.map((section, index) => (
          <section className="card p-4 mb-3" key={section.id || index}>
            <h3 style={{ color: formData.primaryColor }}>
              {section.title}
            </h3>
            <p style={{ whiteSpace: 'pre-wrap' }}>{section.content}</p>
          </section>
        ))}
      </div>
    )
  }

  return (
    <div className="container mt-5 mb-5">
      <h2>Event Landing Page Builder</h2>
      <p className="text-muted">
        Customize your event page and organize its sections.
      </p>

      {message && <div className="alert alert-info">{message}</div>}

      <div className="card shadow p-4 mt-4">
        <form onSubmit={handleSubmit}>
          <h4 className="mb-3">Page Appearance</h4>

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

          <div className="mb-4">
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

          <hr />

          <h4 className="mb-3">Landing Page Sections</h4>

          <div className="mb-4">
            <label className="form-label">Add a section</label>
            <div className="d-flex flex-wrap gap-2">
              {sectionTypes.map((type) => (
                <button
                  key={type}
                  type="button"
                  className="btn btn-outline-primary btn-sm"
                  onClick={() => addSection(type)}
                >
                  + {type}
                </button>
              ))}
            </div>
          </div>

          {formData.sections.map((section, index) => (
            <div className="card p-3 mb-3" key={section.id || index}>
              <div className="d-flex justify-content-between align-items-center mb-3">
                <h5 className="mb-0">{section.type}</h5>

                <div className="d-flex gap-2">
                  <button
                    type="button"
                    className="btn btn-outline-secondary btn-sm"
                    disabled={index === 0}
                    onClick={() => moveSection(index, -1)}
                  >
                    ↑
                  </button>

                  <button
                    type="button"
                    className="btn btn-outline-secondary btn-sm"
                    disabled={index === formData.sections.length - 1}
                    onClick={() => moveSection(index, 1)}
                  >
                    ↓
                  </button>

                  <button
                    type="button"
                    className="btn btn-outline-danger btn-sm"
                    onClick={() => removeSection(index)}
                  >
                    Remove
                  </button>
                </div>
              </div>

              <div className="mb-3">
                <label className="form-label">Section Heading</label>
                <input
                  className="form-control"
                  value={section.title || ''}
                  onChange={(e) =>
                    updateSection(index, 'title', e.target.value)
                  }
                />
              </div>

              <div>
                <label className="form-label">Section Content</label>
                <textarea
                  className="form-control"
                  rows="4"
                  value={section.content || ''}
                  onChange={(e) =>
                    updateSection(index, 'content', e.target.value)
                  }
                />
              </div>
            </div>
          ))}

          <div className="d-flex flex-wrap gap-2 mt-4">
            <button
              type="button"
              className="btn btn-outline-dark"
              onClick={() => setPreview(true)}
            >
              Preview Landing Page
            </button>

            <button className="btn btn-primary" disabled={loading}>
              {loading ? 'Saving...' : 'Save Landing Page'}
            </button>
          </div>
        </form>
      </div>
    </div>
  )
}

export default LandingPage
