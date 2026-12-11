
import { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import axios from 'axios'

function Participants() {
  const { id } = useParams()
  const token = localStorage.getItem('token')

  const [registrations, setRegistrations] = useState([])
  const [search, setSearch] = useState('')
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const fetchRegistrations = async () => {
    try {
      const response = await axios.get(
        `http://localhost:8080/api/events/${id}/registrations`,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )
      setRegistrations(response.data)
      setError('')
    } catch (err) {
      setError(err.response?.data?.message || 'Unable to load participants.')
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchRegistrations()
  }, [id])

  const filteredRegistrations = registrations.filter((registration) =>
    [
      registration.attendeeName,
      registration.attendeeEmail,
      registration.registrationNumber
    ].some((value) =>
      value?.toLowerCase().includes(search.toLowerCase())
    )
  )

  const exportCSV = () => {
    const headers = [
      'Registration Number',
      'Attendee Name',
      'Email',
      'Event',
      'Ticket Category',
      'Registered At'
    ]

    const rows = filteredRegistrations.map((r) => [
      r.registrationNumber,
      r.attendeeName,
      r.attendeeEmail,
      r.eventName,
      r.ticketCategoryName,
      r.registeredAt
    ])

    const csv = [headers, ...rows]
      .map((row) =>
        row.map((value) =>
          `"${String(value ?? '').replace(/"/g, '""')}"`
        ).join(',')
      )
      .join('\n')

    const blob = new Blob([csv], { type: 'text/csv;charset=utf-8;' })
    const url = URL.createObjectURL(blob)
    const link = document.createElement('a')
    link.href = url
    link.download = `event-${id}-participants.csv`
    link.click()
    URL.revokeObjectURL(url)
  }

  if (loading) return <div className="container mt-5">Loading participants...</div>

  return (
    <div className="container mt-5">
      <h2>Event Participants</h2>
      <p>Total registrations: <strong>{registrations.length}</strong></p>

      {error && <div className="alert alert-danger">{error}</div>}

      <div className="d-flex gap-2 mb-3">
        <input
          className="form-control"
          placeholder="Search by name, email or registration number"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />

        <button
          className="btn btn-success"
          onClick={exportCSV}
          disabled={filteredRegistrations.length === 0}
        >
          Export CSV
        </button>
      </div>

      {filteredRegistrations.length === 0 ? (
        <p>No participants found.</p>
      ) : (
        <div className="table-responsive">
          <table className="table table-bordered table-striped">
            <thead>
              <tr>
                <th>Registration Number</th>
                <th>Name</th>
                <th>Email</th>
                <th>Ticket</th>
                <th>Registered At</th>
              </tr>
            </thead>
            <tbody>
              {filteredRegistrations.map((r) => (
                <tr key={r.id}>
                  <td>{r.registrationNumber}</td>
                  <td>{r.attendeeName}</td>
                  <td>{r.attendeeEmail}</td>
                  <td>{r.ticketCategoryName}</td>
                  <td>{r.registeredAt}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}

export default Participants
