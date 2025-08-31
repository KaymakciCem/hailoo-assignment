#!/bin/bash

echo "Starting Supermarket Checkout System..."
echo

echo "Starting PostgreSQL database..."
docker-compose up -d postgres

echo "Starting Redis database..."
docker-compose up -d redis

echo "Waiting for databases to be ready..."
sleep 8

echo "Starting Spring Boot application..."
echo
echo "The application will be available at: http://localhost:8080"
echo
echo "Press Ctrl+C to stop the application"
echo

./gradlew bootRun

echo
echo "Stopping PostgreSQL..."
docker-compose down
echo "Done."
