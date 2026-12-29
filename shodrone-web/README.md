# ShoDrone Web Application

A web-based implementation of the ShoDrone drone show management system, converted from the original Java console application.

## Features

- **User Management**: Create, update, and manage user accounts with different roles (Admin, CRM Collaborator, CRM Manager, Drone Tech, Show Designer)
- **Authentication System**: Secure login with role-based access control
- **Customer Management**: Track customers and their representatives
- **Drone Management**: Manage drone inventory and models
- **Figure Management**: Create and organize drone show figures
- **Show Request Handling**: Process and track customer show requests

## Technologies Used

- Node.js
- Express.js
- TypeScript
- EJS Templates
- TailwindCSS
- Alpine.js for client-side interactions

## Getting Started

### Prerequisites

- Node.js (v14+)
- npm or yarn

### Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/shodrone-web.git
cd shodrone-web
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

4. Build for production:
```bash
npm run build
```

5. Start production server:
```bash
npm start
```

## Default User Accounts

The application comes with the following demo accounts:

| Username   | Password | Role            |
|------------|----------|-----------------|
| admin      | password | ADMIN           |
| droneTech  | password | DRONE_TECH      |
| designer   | password | SHOW_DESIGNER   |
| crm        | password | CRM_COLLABORATOR|
| crmManager | password | CRM_MANAGER     |

## Project Structure

```
shodrone-web/
├── public/             # Static assets
├── src/                # TypeScript source code
│   ├── controllers/    # Request handlers
│   ├── interfaces/     # TypeScript interfaces
│   ├── middleware/     # Express middleware
│   ├── routes/         # Express routes
│   └── utils/          # Utility functions
├── views/              # EJS templates
│   ├── auth/           # Authentication views
│   ├── dashboard/      # Dashboard views
│   ├── layouts/        # Layout templates
│   └── partials/       # Reusable view components
└── index.js            # Entry point
```

## License

This project is licensed under the MIT License. 