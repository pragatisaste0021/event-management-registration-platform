
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams } from 'react-router-dom'

function RegistrationForm() {
  const { id } = useParams()
  const [fields, setFields] = useState([])
  const [error, setError] = useState('')

  const [formData, setFormData] = useState({
    label: '',
    fieldName: '',
    fieldType: 'TEXT',
    required: true,
    options: '',
    displayOrder: 1
  })

  const fetchFields = async () => {
    try {
      const token = localStorage.getItem('token')

      const response = await axios.get(
        `http://localhost:8080/api/events/${id}/registration-form/fields`,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setFields(response.data)
    } catch (err) {
      setError('Unable to load registration fields')
    }
  }

  useEffect(() => {
    fetchFields()
  }, [id])

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target

    setFormData({
      ...formData,
      [name]: type === 'checkbox' ? checked : value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')

    try {
      const token = localStorage.getItem('token')

      await axios.post(
        `http://localhost:8080/api/events/${id}/registration-form/fields`,
        {
          ...formData,
          displayOrder: Number(formData.displayOrder)
        },
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setFormData({
        label: '',
        fieldName: '',
        fieldType: 'TEXT',
        required: true,
        options: '',
        displayOrder: fields.length + 2
      })

      await fetchFields()
      alert('Registration field added successfully!')
    } catch (err) {
      setError(
        err.response?.data?.message || 'Unable to add registration field'
      )
    }
  }

  return (
    <div className="container mt-5 mb-5">
      <h2>Registration Form Builder</h2>
      <p className="text-muted">
        Add custom fields that attendees must complete when registering.
      </p>

      {error && <div className="alert alert-danger">{error}</div>}

      <div className="card shadow p-4 mt-4">
        <h4>Add Registration Field</h4>

        <form onSubmit={handleSubmit}>
          <div className="mb-3">
            <label className="form-label">Field Label</label>
            <input
              name="label"
              className="form-control"
              value={formData.label}
              onChange={handleChange}
              placeholder="e.g. Company Name"
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Field Name (Unique)</label>
            <input
              name="fieldName"
              className="form-control"
              value={formData.fieldName}
              onChange={handleChange}
              placeholder="e.g. companyName"
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Field Type</label>
            <select
              name="fieldType"
              className="form-select"
              value={formData.fieldType}
              onChange={handleChange}
            >
              <option value="TEXT">Short Text</option>
              <option value="TEXTAREA">Long Text</option>
              <option value="EMAIL">Email</option>
              <option value="PHONE">Phone</option>
              <option value="NUMBER">Number</option>
              <option value="DROPDOWN">Dropdown</option>
              <option value="RADIO">Radio</option>
              <option value="CHECKBOX">Checkbox</option>
              <option value="DATE">Date</option>
            </select>
          </div>

          {['DROPDOWN', 'RADIO', 'CHECKBOX'].includes(formData.fieldType) && (
            <div className="mb-3">
              <label className="form-label">Options (comma separated)</label>
              <input
                name="options"
                className="form-control"
                value={formData.options}
                onChange={handleChange}
                placeholder="Male,Female,Other"
                required
              />
            </div>
          )}

          <div className="mb-3">
            <label className="form-label">Display Order</label>
            <input
              type="number"
              name="displayOrder"
              className="form-control"
              min="1"
              value={formData.displayOrder}
              onChange={handleChange}
              required
            />
          </div>

          <div className="form-check mb-3">
            <input
              type="checkbox"
              name="required"
              className="form-check-input"
              checked={formData.required}
              onChange={handleChange}
            />
            <label className="form-check-label">Required Field</label>
          </div>

          <button className="btn btn-primary">
            Add Field
          </button>
        </form>
      </div>

      <h4 className="mt-5">Existing Registration Fields</h4>

      {fields.map((field) => (
        <div className="card p-3 mt-3" key={field.id}>
          <h5>{field.label}</h5>
          <p className="mb-1">Name: {field.fieldName}</p>
          <p className="mb-1">Type: {field.fieldType}</p>
          <p className="mb-1">
            Required: {field.required ? 'Yes' : 'No'}
          </p>
          {field.options && <p className="mb-0">Options: {field.options}</p>}
        </div>
      ))}

      {fields.length === 0 && <p>No custom fields added yet.</p>}
    </div>
  )
}

export default RegistrationForm
