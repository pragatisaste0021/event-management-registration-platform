
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams } from 'react-router-dom'

function Tickets() {
  const { id } = useParams()
  const [tickets, setTickets] = useState([])
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)

  const [formData, setFormData] = useState({
    name: '',
    description: '',
    price: '',
    totalQuantity: '',
    registrationStartDate: '',
    registrationEndDate: ''
  })

  const fetchTickets = async () => {
    try {
      const token = localStorage.getItem('token')

      const response = await axios.get(
        `http://localhost:8080/api/events/${id}/tickets`,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setTickets(response.data)
    } catch (err) {
      setError('Unable to load ticket categories')
    }
  }

  useEffect(() => {
    fetchTickets()
  }, [id])

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')
    setLoading(true)

    try {
      const token = localStorage.getItem('token')

      await axios.post(
        `http://localhost:8080/api/events/${id}/tickets`,
        {
          ...formData,
          price: Number(formData.price),
          totalQuantity: Number(formData.totalQuantity)
        },
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setFormData({
        name: '',
        description: '',
        price: '',
        totalQuantity: '',
        registrationStartDate: '',
        registrationEndDate: ''
      })

      await fetchTickets()
      alert('Ticket category created successfully!')
    } catch (err) {
      setError(err.response?.data?.message || 'Unable to create ticket category')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container mt-5 mb-5">
      <h2>Ticket Categories</h2>

      {error && <div className="alert alert-danger">{error}</div>}

      <div className="card shadow p-4 mt-4">
        <h4>Create Ticket Category</h4>

        <form onSubmit={handleSubmit}>
          <div className="row">
            {[
              { name: 'name', label: 'Ticket Name', type: 'text' },
              { name: 'price', label: 'Price', type: 'number' },
              { name: 'totalQuantity', label: 'Total Quantity', type: 'number' },
              { name: 'registrationStartDate', label: 'Registration Start', type: 'datetime-local' },
              { name: 'registrationEndDate', label: 'Registration End', type: 'datetime-local' }
            ].map((field) => (
              <div className="col-md-6 mb-3" key={field.name}>
                <label className="form-label">{field.label}</label>
                <input
                  type={field.type}
                  name={field.name}
                  className="form-control"
                  value={formData[field.name]}
                  onChange={handleChange}
                  required
                  min={field.name === 'price' ? '0' : field.name === 'totalQuantity' ? '1' : undefined}
                />
              </div>
            ))}
          </div>

          <div className="mb-3">
            <label className="form-label">Description</label>
            <textarea
              name="description"
              className="form-control"
              value={formData.description}
              onChange={handleChange}
            />
          </div>

          <button className="btn btn-primary" disabled={loading}>
            {loading ? 'Creating...' : 'Create Ticket Category'}
          </button>
        </form>
      </div>

      <h4 className="mt-5 mb-3">Existing Ticket Categories</h4>

      <div className="row">
        {tickets.map((ticket) => (
          <div className="col-md-4 mb-3" key={ticket.id}>
            <div className="card shadow p-3 h-100">
              <h5>{ticket.name}</h5>
              <p>{ticket.description}</p>
              <p><strong>Price:</strong> ₹{ticket.price}</p>
              <p><strong>Total:</strong> {ticket.totalQuantity}</p>
              <p><strong>Available:</strong> {ticket.availableQuantity}</p>
            </div>
          </div>
        ))}

        {tickets.length === 0 && <p>No ticket categories created yet.</p>}
      </div>
    </div>
  )
}

export default Tickets
