const express = require('express');
const path = require('path');
const app = express();
const PORT = process.env.PORT || 3000;

// Set view engine to EJS
app.set('view engine', 'ejs');
app.set('views', path.join(__dirname, 'views'));

// Static files
app.use(express.static(path.join(__dirname, 'public')));

// Parse JSON and URL-encoded data
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

// Import routes
const authRoutes = require('./routes/auth');
const dashboardRoutes = require('./routes/dashboard');
const droneRoutes = require('./routes/drones');
const showRequestRoutes = require('./routes/showRequests');
const figureRoutes = require('./routes/figures');
const customerRoutes = require('./routes/customers');

// Use routes
app.use('/auth', authRoutes);
app.use('/dashboard', dashboardRoutes);
app.use('/drones', droneRoutes);
app.use('/show-requests', showRequestRoutes);
app.use('/figures', figureRoutes);
app.use('/customers', customerRoutes);

// Home route
app.get('/', (req, res) => {
  res.render('index', {
    title: 'ShoDrone - Drone Show Management',
    version: '0.1.0'
  });
});

// 404 handler
app.use((req, res) => {
  res.status(404).render('error', {
    title: 'Page Not Found',
    error: { status: 404, message: 'The page you requested was not found.' }
  });
});

// Start the server
app.listen(PORT, () => {
  console.log(`ShoDrone web application is running on http://localhost:${PORT}`);
}); 