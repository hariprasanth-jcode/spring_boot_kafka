#!/bin/bash
# Exit on error
set -e

echo "=========================================================="
echo "🚀 1. Building all services locally (using Maven cache)..."
echo "=========================================================="

SERVICES=("eureka-server" "api-gateway 2" "order-services" "email-services" "notification-services")

for SERVICE in "${SERVICES[@]}"; do
    echo "📦 Packaging: $SERVICE..."
    cd "/Users/hariprasanth/Documents/kafka-practice-service/$SERVICE"
    mvn clean package -DskipTests
done

echo "=========================================================="
echo "🐳 2. Launching Docker containers..."
echo "=========================================================="
cd "/Users/hariprasanth/Documents/kafka-practice-service"
docker-compose up --build -d

echo "=========================================================="
echo "✨ Setup complete! Services are spinning up."
echo "=========================================================="
