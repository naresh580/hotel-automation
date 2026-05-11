# Hotel Automation

A comprehensive hotel automation system designed to optimize electricity costs and improve operational efficiency in hotel management.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Getting Started](#getting-started)
- [Installation](#installation)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [License](#license)

## 🏨 Overview

Hotel Automation is a smart energy management system built to help hotels reduce electricity consumption and operational costs. By automating key systems and providing real-time monitoring, this project enables hotels to make data-driven decisions about their energy usage.

### Key Benefits

- **Cost Reduction**: Optimize electricity usage and reduce utility bills
- **Automation**: Automate lighting, HVAC, and other systems based on occupancy and schedules
- **Monitoring**: Real-time tracking of energy consumption across the facility
- **Sustainability**: Reduce environmental impact through efficient energy management

## ⚡ Features

- **Occupancy Detection**: Automatically detect room occupancy to control lighting and climate
- **Smart Scheduling**: Set energy profiles for different times of day and seasons
- **Real-time Monitoring**: Dashboard for tracking electricity consumption in real-time
- **Alerting System**: Get notified when consumption exceeds thresholds
- **Historical Analytics**: Analyze trends and identify optimization opportunities
- **Device Control**: Central control of lights, HVAC, and other automated systems
- **Report Generation**: Generate detailed reports on energy usage and cost savings

## 🚀 Getting Started

### Prerequisites

- Node.js (v14 or higher)
- Python (v3.8 or higher)
- Database system (PostgreSQL/MySQL)
- Smart sensors/IoT devices (optional but recommended)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/naresh580/hotel-automation.git
   cd hotel-automation
   ```

2. **Install dependencies**
   ```bash
   npm install
   # or
   pip install -r requirements.txt
   ```

3. **Configure environment variables**
   ```bash
   cp .env.example .env
   # Edit .env with your configuration
   ```

4. **Initialize the database**
   ```bash
   npm run db:migrate
   # or
   python manage.py migrate
   ```

5. **Start the application**
   ```bash
   npm start
   # or
   python manage.py runserver
   ```

## 💡 Usage

### Basic Configuration

1. Access the admin dashboard at `http://localhost:3000`
2. Add hotel locations and room details
3. Configure sensor locations and device connections
4. Set energy optimization schedules
5. Monitor real-time consumption on the dashboard

### API Endpoints

The system provides REST APIs for integration with other systems:

```bash
GET /api/energy/consumption     # Get current consumption
GET /api/rooms/status           # Get room occupancy status
POST /api/devices/control       # Control devices
GET /api/reports/daily          # Get daily energy reports
```

## 📁 Project Structure

```
hotel-automation/
├── backend/                    # Backend services
│   ├── controllers/           # API controllers
│   ├── models/                # Database models
│   ├── services/              # Business logic
│   └── routes/                # API routes
├── frontend/                  # Web dashboard
│   ├── components/            # React components
│   ├── pages/                 # Page components
│   └── services/              # API services
├── sensors/                   # IoT sensor integration
├── config/                    # Configuration files
├── database/                  # Database migrations
└── docs/                      # Documentation
```

## 🤝 Contributing

We welcome contributions! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📧 Support

For questions or issues, please open an issue on the GitHub repository or contact the project maintainers.

---

**Last Updated**: May 2026
