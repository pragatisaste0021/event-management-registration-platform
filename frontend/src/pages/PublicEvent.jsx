
import { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import axios from 'axios'

const API = 'http://localhost:8080/api'

function PublicEvent() {
  const { slug } = useParams()

  const [event, setEvent] = useState(null)
  const [landingPage, setLandingPage] = useState(null)
  const [tickets, setTickets] = useState([])
  const [fields, setFields] = useState([])
  const [ticketCategoryId, setTicketCategoryId] = useState('')
  const [attendeeName, setAttendeeName] = useState('')
  const [attendeeEmail, setAttendeeEmail] = useState('')
  const [attendeePhone, setAttendeePhone] = useState('')
  const [customResponses, setCustomResponses] = useState({})
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    const loadPage = async () => {
      try {
        const [eventRes, landingRes, ticketRes, fieldRes] =
          await Promise.all([
            axios.get(`${API}/events/public/${slug}`),
            axios.get(`${API}/public/events/${slug}/landing-page`),
            axios.get(`${API}/public/events/${slug}/tickets`),
            axios.get(`${API}/public/events/${slug}/registration-form`)
          ])

        setEvent(eventRes.data)
        setLandingPage(landingRes.data)
        setTickets(ticketRes.data)
        setFields(fieldRes.data)
      } catch (err) {
        setError(err.response?.data?.message || 'Unable to load event.')
      } finally {
        setLoading(false)
      }
    }

    loadPage()
  }, [slug])

  const handleSubmit = async (e) => {
    e.preventDefault()
    setMessage('')
    setError('')

    try {
      const response = await axios.post(
        `${API}/public/events/${slug}/tickets/${ticketCategoryId}/registrations`,
        {
          attendeeName,
          attendeeEmail,
          attendeePhone,
          customFieldResponses: customResponses
        }
      )

      setMessage(
        `Registration successful! Your registration number is ${response.data.registrationNumber}`
      )
    } catch (err) {
      setError(err.response?.data?.message || 'Registration failed.')
    }
  }

  if (loading) return <div className="container mt-5">Loading event...</div>
  if (error && !event) return <div className="container mt-5 text-danger">{error}</div>
  if (!event) return <div className="container mt-5">Event not found.</div>

  return (
    <div className="container mt-5 mb-5">
      <div
        className="p-4 rounded mb-4"
        style={{
          backgroundColor: landingPage?.primaryColor || '#f1f3f5',
          color: landingPage?.secondaryColor || '#212529'
        }}
      >
        <h1>{landingPage?.heading || event.name}</h1>
        <p>{landingPage?.description || event.description}</p>
        {landingPage?.highlights && <p>{landingPage.highlights}</p>}
        {(landingPage?.bannerImageUrl || event.bannerUrl) && (
          <img
            src={landingPage?.bannerImageUrl || event.bannerUrl}
            alt="Event banner"
            className="img-fluid rounded"
          />
        )}
      </div>

        {landingPage?.sections?.map((section, index) => (
        <div className="card mb-4" key={section.id || `${section.type}-${index}`}>
          <div className="card-body">
            <h3>{section.title}</h3>
            <p style={{ whiteSpace: 'pre-line' }}>{section.content}</p>
          </div>
        </div>
      ))}

      <h3>Event Details</h3>
      <p><strong>Category:</strong> {event.category}</p>
      <p><strong>Date:</strong> {event.startDateTime}</p>
      <p><strong>Venue:</strong> {event.venue || event.location}</p>
      <p><strong>Mode:</strong> {event.eventMode}</p>

      <hr />

      <h3>Register for this Event</h3>

      {message && <div className="alert alert-success">{message}</div>}
      {error && <div className="alert alert-danger">{error}</div>}

      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label className="form-label">Full Name</label>
          <input
            className="form-control"
            value={attendeeName}
            onChange={(e) => setAttendeeName(e.target.value)}
            required
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Email</label>
          <input
            type="email"
            className="form-control"
            value={attendeeEmail}
            onChange={(e) => setAttendeeEmail(e.target.value)}
            required
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Phone</label>
          <input
            className="form-control"
            value={attendeePhone}
            onChange={(e) => setAttendeePhone(e.target.value)}
          />
        </div>

        
        {fields.map((field) => {
            const options = field.options
                ?.split(',')
                .map((option) => option.trim())
                .filter(Boolean) || []

            const value = customResponses[field.fieldName] ?? ''

            const handleFieldChange = (newValue) => {
                setCustomResponses((previous) => ({
                ...previous,
                [field.fieldName]: newValue
                }))
            }

            return (
                <div className="mb-3" key={field.id}>
                <label className="form-label d-block">
                    {field.label}
                    {field.required && <span className="text-danger"> *</span>}
                </label>

                {field.fieldType === 'TEXTAREA' ? (
                    <textarea
                    className="form-control"
                    required={field.required}
                    value={value}
                    onChange={(e) => handleFieldChange(e.target.value)}
                    rows="4"
                    />
                ) : field.fieldType === 'DROPDOWN' ? (
                    <select
                    className="form-select"
                    required={field.required}
                    value={value}
                    onChange={(e) => handleFieldChange(e.target.value)}
                    >
                    <option value="">Select an option</option>
                    {options.map((option) => (
                        <option key={option} value={option}>
                        {option}
                        </option>
                    ))}
                    </select>
                ) : field.fieldType === 'RADIO' ? (
                    options.map((option) => (
                    <div className="form-check" key={option}>
                        <input
                        className="form-check-input"
                        type="radio"
                        name={field.fieldName}
                        value={option}
                        checked={value === option}
                        required={field.required && !value}
                        onChange={(e) => handleFieldChange(e.target.value)}
                        />
                        <label className="form-check-label">{option}</label>
                    </div>
                    ))
                ) : field.fieldType === 'CHECKBOX' ? (
                    options.map((option) => {
                    const selected = Array.isArray(value) ? value : []

                    return (
                        <div className="form-check" key={option}>
                        <input
                            className="form-check-input"
                            type="checkbox"
                            checked={selected.includes(option)}
                            onChange={(e) => {
                            const updated = e.target.checked
                                ? [...selected, option]
                                : selected.filter((item) => item !== option)

                            handleFieldChange(updated)
                            }}
                        />
                        <label className="form-check-label">{option}</label>
                        </div>
                    )
                    })
                ) : (
                    <input
                    type={{
                        EMAIL: 'email',
                        PHONE: 'tel',
                        NUMBER: 'number',
                        DATE: 'date'
                    }[field.fieldType] || 'text'}
                    className="form-control"
                    required={field.required}
                    value={value}
                    onChange={(e) => handleFieldChange(e.target.value)}
                    />
                )}
                </div>
            )
        })}

        <div className="mb-3">
          <label className="form-label">Ticket Category</label>
          <select
            className="form-select"
            value={ticketCategoryId}
            onChange={(e) => setTicketCategoryId(e.target.value)}
            required
          >
            <option value="">Select a ticket</option>
            {tickets.map((ticket) => (
              <option
                key={ticket.id}
                value={ticket.id}
                disabled={ticket.availableQuantity <= 0}
              >
                {ticket.name} - ₹{ticket.price} ({ticket.availableQuantity} left)
              </option>
            ))}
          </select>
        </div>

        <button type="submit" className="btn btn-primary">
          Register Now
        </button>
      </form>
    </div>
  )
}

export default PublicEvent
