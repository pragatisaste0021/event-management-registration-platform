
import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import axios from 'axios'

function ExploreEvents() {
  const [events, setEvents] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    const fetchEvents = async () => {
      try {
        const response = await axios.get(
          'http://localhost:8080/api/events/public'
        )
        setEvents(response.data)
      } catch (err) {
        setError('Unable to load events. Please try again later.')
      } finally {
        setLoading(false)
      }
    }

    fetchEvents()
  }, [])

  return (
    <div className="container py-5">
      
      <div className="d-flex justify-content-between align-items-center mb-5 flex-wrap gap-3">
        <div>
            <h1 className="fw-bold">Explore Events</h1>
            <p className="text-muted">
            Discover upcoming events and register for the ones you love.
            </p>
        </div>

        <div className="d-flex gap-2">
            <Link to="/login" className="btn btn-outline-primary">
            Organization Login
            </Link>

            <Link to="/signup" className="btn btn-primary">
            Organization Sign Up
            </Link>
        </div>
     </div>

      {loading && <p className="text-center">Loading events...</p>}

      {error && <div className="alert alert-danger">{error}</div>}

      {!loading && !error && events.length === 0 && (
        <p className="text-center text-muted">
          No published events are available right now.
        </p>
      )}

      <div className="row g-4">
        {events.map((event) => (
          <div className="col-md-6 col-lg-4" key={event.id}>
            <div className="card h-100 shadow-sm">
              {event.bannerUrl && (
                <img
                  src={event.bannerUrl}
                  className="card-img-top"
                  alt={event.name}
                  style={{ height: '200px', objectFit: 'cover' }}
                />
              )}

              <div className="card-body d-flex flex-column">
                <span className="badge bg-success align-self-start mb-2">
                  Published
                </span>

                <h5 className="card-title">{event.name}</h5>

                <p className="text-muted mb-2">
                  {event.category}
                </p>

                <p className="card-text">
                  {event.description?.length > 110
                    ? `${event.description.substring(0, 110)}...`
                    : event.description}
                </p>

                <p className="small mb-1">
                  <strong>Date:</strong>{' '}
                  {event.startDateTime
                    ? new Date(event.startDateTime).toLocaleString()
                    : 'Not specified'}
                </p>

                <p className="small mb-3">
                  <strong>Venue:</strong>{' '}
                  {event.venue || event.location || 'Not specified'}
                </p>

                <Link
                  to={`/event/${event.slug}`}
                  className="btn btn-primary mt-auto"
                >
                  View Details & Register
                </Link>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default ExploreEvents
