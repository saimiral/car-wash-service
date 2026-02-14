const BASE_URL = "http://localhost:8080/api";

const getAuthHeader = () => {
    const token = localStorage.getItem("auth");

    return {
        Authorization: "Basic " + token
    };
};

export const getServices = () => {
    return fetch(`${BASE_URL}/services`, {
        headers: getAuthHeader()
    }).then(res => res.json());
};

export const bookService = (serviceId, date, time) => {
    return fetch(`${BASE_URL}/appointments`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            ...getAuthHeader()
        },
        body: JSON.stringify({
            serviceId,
            date,
            time
        })
    });
};

export const getMyAppointments = () => {
  return fetch(`${BASE_URL}/appointments/my`, {
    headers: {
      ...getAuthHeader()
    }
  }).then(res => res.json());
};
