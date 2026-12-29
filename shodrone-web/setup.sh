#!/bin/bash

# Install dependencies
echo "Installing dependencies..."
npm install

# Build CSS files
echo "Building CSS..."
npm run build:css

echo "Setup completed successfully!" 