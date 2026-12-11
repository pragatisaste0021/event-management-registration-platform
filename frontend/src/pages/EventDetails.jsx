
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams, Link } from 'react-router-dom'

function EventDetails() {
  const { id } = useParams()
  const [event, setEvent] = useState(null)
  const [error, setError] = useState('')

  const fetchEvent = async () => {
    try {
      const token = localStorage.getItem('token')

      const response = await axios.get(
        `http://localhost:8080/api/events/${id}`,
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      )

      setEvent(response.data)
    } catch (err) {
      setError('Unable to load event details')
    }
  }

  const handleStatusChange = async (action) => {
    try {
        const token = localStorage.getItem('token')

        await axios.patch(
        `http://localhost:8080/api/events/${id}/${action}`,
        {},
        {
            headers: {
            Authorization: `Bearer ${token}`
            }
        }
        )

        await fetchEvent()
        alert(`Event ${action === 'publish' ? 'published' : 'unpublished'} successfully!`)
    } catch (err) {
        alert(err.response?.data?.message || 'Unable to update event status')
    }
}

  useEffect(() => {
    fetchEvent()
  }, [id])

  if (error) {
    return <div className="alert alert-danger">{error}</div>
  }

  if (!event) {
    return <p className="text-center mt-5">Loading event...</p>
  }

  return (
    <div className="container mt-5">
      <Link to="/events" className="btn btn-secondary mb-3">
        Back to Events
      </Link>

      <div className="card shadow p-4">
        <h2>{event.name}</h2>
        <hr />

        <p><strong>Description:</strong> {event.description}</p>
        <p><strong>Category:</strong> {event.category}</p>
        <p><strong>Location:</strong> {event.location}</p>
        <p><strong>Venue:</strong> {event.venue}</p>
        <p><strong>Mode:</strong> {event.eventMode}</p>
        <p><strong>Status:</strong> {event.status}</p>
        {event.status === 'PUBLISHED' ? (
            <button
                className="btn btn-warning mt-3"
                onClick={() => handleStatusChange('unpublish')}
            >
                Unpublish Event
            </button>
            ) : (
            <button
                className="btn btn-success mt-3"
                onClick={() => handleStatusChange('publish')}
            >
                Publish Event
            </button>
        )}

        <Link
            to={`/events/${id}/tickets`}
            className="btn btn-primary mt-3 ms-2"
            >
            Manage Tickets
        </Link>

        <Link
            to={`/events/${id}/landing-page`}
            className="btn btn-info mt-3 ms-2"
            >
            Build Landing Page
        </Link>

        <Link
            to={`/events/${id}/registration-form`}
            className="btn btn-dark mt-3 ms-2"
            >
            Build Registration Form
        </Link>

        <Link
            to={`/events/${id}/participants`}
            className="btn btn-success mt-3 ms-2"
            >
            View Participants
        </Link>

        <p><strong>Public URL slug:</strong> {event.slug}</p>

      </div>
    </div>
  )
}

export default EventDetails
