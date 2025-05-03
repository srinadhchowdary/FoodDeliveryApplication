import React, { useEffect } from 'react';
import 'leaflet/dist/leaflet.css';
import L from 'leaflet';
import './Contact.css';

const Contact = () => {

  useEffect(() => {
    const map = L.map('map').setView([16.470414569448522, 80.7187184288664], 12);

    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
      attribution: '&copy; OpenStreetMap contributors'
    }).addTo(map);

    L.marker([16.470414569448522, 80.7187184288664]).addTo(map)
      .bindPopup('Our Location')
      .openPopup();
  }, []);

  return (
    <div className="container my-5 contact-container">
      <h1 className="text-center mb-4">Get in Touch</h1>
      <div className="row">
        <div className="col-md-6">
          <div id="map" className="map-container"></div>
        </div>
        <div className="col-md-6">
          <form className="contact-form">
            <div className="mb-3">
              <label htmlFor="name" className="form-label">Name</label>
              <input 
                type="text" 
                className="form-control" 
                id="name" 
                placeholder="Enter your name" 
                required 
              />
            </div>
            <div className="mb-3">
              <label htmlFor="email" className="form-label">Email</label>
              <input 
                type="email" 
                className="form-control" 
                id="email" 
                placeholder="Enter your email" 
                required 
              />
            </div>
            <div className="mb-3">
              <label htmlFor="message" className="form-label">Message</label>
              <textarea 
                className="form-control" 
                id="message" 
                rows="5" 
                placeholder="Enter your message" 
                required
              ></textarea>
            </div>
            <button type="submit" className="btn btn-primary">Submit Message</button>
          </form>
        </div>
      </div>
    </div>
  );
};

export default Contact;
