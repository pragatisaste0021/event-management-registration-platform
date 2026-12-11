
import { useEffect, useState } from 'react'
import axios from 'axios'
import { Link } from 'react-router-dom'

function Events() {
  const [events, setEvents] = useState([])
  const [error, setError] = useState('')

  useEffect(() => {
    fetchEvents()
  }, [])

  const fetchEvents = async () => {
    try {
      const token = localStorage.getItem('token')

      const response = await axios.get(
        'http://localhost:8080/api/events',
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      )

      setEvents(response.data)
    } catch (err) {
      setError('Unable to fetch events')
    }
  }

  return (
    <div className="container mt-5">
      <div className="d-flex justify-content-between align-items-center mb-4">
        <h2>My Events</h2>
        <Link to="/events/create" className="btn btn-primary">
          Create Event
        </Link>
      </div>

      {error && <div className="alert alert-danger">{error}</div>}

      <div className="row">
        {events.length === 0 && !error && (
          <p>No events created yet.</p>
        )}

        {events.map((event) => (
          <div className="col-md-6 col-lg-4 mb-4" key={event.id}>
            <div className="card shadow h-100">
              {event.bannerUrl && (
                <img
                  src={event.bannerUrl}
                  className="card-img-top"
                  alt={event.name}
                  style={{ height: '180px', objectFit: 'cover' }}
                />
              )}

              <div className="card-body">
                <h5>
                <Link to={`/events/${event.id}`} className="text-decoration-none">
                    {event.name}
                </Link>
                </h5>
                <p>{event.description}</p>
                <p><strong>Category:</strong> {event.category}</p>
                <p><strong>Status:</strong> {event.status}</p>
                <p><strong>Location:</strong> {event.location}</p>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default Events
