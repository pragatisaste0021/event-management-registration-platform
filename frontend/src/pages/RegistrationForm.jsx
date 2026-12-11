
import { useEffect, useState } from 'react'
import axios from 'axios'
import { useParams } from 'react-router-dom'

const API = 'http://localhost:8080/api'

function RegistrationForm() {
  const { id } = useParams()

  const [fields, setFields] = useState([])
  const [error, setError] = useState('')
  const [editingFieldId, setEditingFieldId] = useState(null)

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
        `${API}/events/${id}/registration-form/fields`,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      setFields(response.data)
      setError('')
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

  const resetForm = () => {
    setFormData({
      label: '',
      fieldName: '',
      fieldType: 'TEXT',
      required: true,
      options: '',
      displayOrder: fields.length + 1
    })

    setEditingFieldId(null)
  }

  const handleEdit = (field) => {
    setEditingFieldId(field.id)

    setFormData({
      label: field.label,
      fieldName: field.fieldName,
      fieldType: field.fieldType,
      required: field.required,
      options: field.options || '',
      displayOrder: field.displayOrder
    })

    window.scrollTo({ top: 0, behavior: 'smooth' })
  }

  const handleDelete = async (fieldId) => {
    const confirmed = window.confirm(
      'Are you sure you want to delete this registration field?'
    )

    if (!confirmed) return

    try {
      const token = localStorage.getItem('token')

      await axios.delete(
        `${API}/events/${id}/registration-form/fields/${fieldId}`,
        {
          headers: { Authorization: `Bearer ${token}` }
        }
      )

      if (editingFieldId === fieldId) {
        resetForm()
      }

      await fetchFields()

      alert('Registration field deleted successfully!')
    } catch (err) {
      setError(
        err.response?.data?.message || 'Unable to delete registration field'
      )
    }
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')

    try {
      const token = localStorage.getItem('token')
      const wasEditing = Boolean(editingFieldId)

      const requestData = {
        ...formData,
        displayOrder: Number(formData.displayOrder)
      }

      if (wasEditing) {
        await axios.put(
          `${API}/events/${id}/registration-form/fields/${editingFieldId}`,
          requestData,
          {
            headers: { Authorization: `Bearer ${token}` }
          }
        )
      } else {
        await axios.post(
          `${API}/events/${id}/registration-form/fields`,
          requestData,
          {
            headers: { Authorization: `Bearer ${token}` }
          }
        )
      }

      resetForm()
      await fetchFields()

      alert(
        wasEditing
          ? 'Registration field updated successfully!'
          : 'Registration field added successfully!'
      )
    } catch (err) {
      setError(
        err.response?.data?.message || 'Unable to save registration field'
      )
    }
  }

  return (
    <div className="container mt-5 mb-5">
      <h2>Registration Form Builder</h2>

      <p className="text-muted">
        Add and manage custom fields that attendees must complete
        when registering.
      </p>

      {error && <div className="alert alert-danger">{error}</div>}

      <div className="card shadow p-4 mt-4">
        <h4>
          {editingFieldId ? 'Edit Registration Field' : 'Add Registration Field'}
        </h4>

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
              <label className="form-label">
                Options (comma separated)
              </label>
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
            <label className="form-check-label">
              Required Field
            </label>
          </div>

          <button type="submit" className="btn btn-primary me-2">
            {editingFieldId ? 'Update Field' : 'Add Field'}
          </button>

          {editingFieldId && (
            <button
              type="button"
              className="btn btn-secondary"
              onClick={resetForm}
            >
              Cancel
            </button>
          )}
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

          <p className="mb-1">
            Display Order: {field.displayOrder}
          </p>

          {field.options && (
            <p className="mb-2">Options: {field.options}</p>
          )}

          <div>
            <button
              className="btn btn-warning btn-sm me-2"
              onClick={() => handleEdit(field)}
            >
              Edit
            </button>

            <button
              className="btn btn-danger btn-sm"
              onClick={() => handleDelete(field.id)}
            >
              Delete
            </button>
          </div>
        </div>
      ))}

      {fields.length === 0 && (
        <p>No custom fields added yet.</p>
      )}
    </div>
  )
}

export default RegistrationForm
