import { useState, useEffect } from "react";
import Login from "./pages/Login";
import { getServices} from "./services/api";
import { bookService } from "./services/api";
import { getMyAppointments } from "./services/api";

function App() {

    const [loggedIn, setLoggedIn] = useState(
        localStorage.getItem("auth") !== null
    );

    const [services, setServices] = useState([]);

    useEffect(() => {

        if (loggedIn) {
            getServices().then(data => setServices(data));
        }

    }, [loggedIn]);


    if (!loggedIn) {
        return <Login onLogin={() => setLoggedIn(true)} />;
    }

  const [time, setTime] = useState("");
  const [appointments, setAppointments] = useState([]);

  const handleBook = (serviceId) => {
    const date = prompt("Enter date (YYYY-MM-DD)");
    const time = prompt("Enter time (HH:MM)");

    if (!date || !time) return;

    bookService(serviceId, date, time)
        .then(() => {
            alert("BOOKED SUCCESSFULLY");
        })
        .catch(() => {
            alert("Timeslot not available");
        });
  };


return (
  <div>

    <h1>Car Wash App</h1>

    <h2>Services</h2>

    {services.map(service => (
      <div key={service.id} style={{marginBottom: "10px"}}>

        {service.name} - {service.price}€

        <button onClick={() => {

          const date = prompt("Give date (YYYY-MM-DD)");
          if (!date) return;

          const time = prompt("Give time (HH:mm)");
          if (!time) return;

          bookService(service.id, date, time)
            .then(() => alert("BOOKED SUCCESSFULLY"))
            .catch(() => alert("Timeslot not available"));

        }}>
          Book
        </button>

      </div>
    ))}

    <hr/>

    <button onClick={() => {
        getMyAppointments().then(data => setAppointments(data));
    }}>
      Get My Appointments
    </button>

    <h2>My Appointments</h2>

    {appointments.length === 0 ? (
        <p>No appointments yet</p>
    ) : (
        appointments.map(a => (
            <div key={a.id}>
                 {a.carWashService?.name} - {a.appointmentDate} - {a.appointmentTime}
            </div>
        ))
    )}

  </div>
);
}
export default App;