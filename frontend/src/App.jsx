import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import Login from './pages/Login'
import Signup from './pages/Signup'
import Dashboard from './pages/Dashboard'
import Events from './pages/Events'
import CreateEvent from './pages/CreateEvent'
import EventDetails from './pages/EventDetails'
import Tickets from './pages/Tickets'
import LandingPage from './pages/LandingPage'
import RegistrationForm from './pages/RegistrationForm'
import PublicEvent from './pages/PublicEvent'
import Participants from './pages/Participants'
import ExploreEvents from './pages/ExploreEvents'

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/explore-events" />} />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/events" element={<Events />} />
        <Route path="/events/create" element={<CreateEvent />} />
        <Route path="/events/:id" element={<EventDetails />} />
        <Route path="/events/:id/tickets" element={<Tickets />} />
        <Route path="/events/:id/landing-page" element={<LandingPage />} />
        <Route path="/events/:id/registration-form" element={<RegistrationForm />} />
        <Route path="/event/:slug" element={<PublicEvent />} />
        <Route path="/events/:id/participants" element={<Participants />} />

        {/* Public event discovery */}
        <Route path="/explore-events" element={<ExploreEvents />} />
      </Routes>
    </BrowserRouter>
  )
}

export default App