# Haldia Backend Service Infrastructure

This document provides step-by-step instructions for setting up the Haldia Backend Service infrastructure.

## Prerequisites

- Ubuntu or AlmaLinux server
- Root/sudo access
- Internet connectivity

## Infrastructure Setup

### 1. Create User and Install Dependencies

Run the user creation script to set up the deployment user and install required software:

```bash
# Make the script executable
chmod +x create-user-in-server.sh

# Run the script
sudo ./create-user-in-server.sh
```

This script will:
- Create user: `haldia-backend-service`
- Install Docker and Docker Compose
- Install AWS CLI and unzip
- Set up proper permissions
- Create Docker network: `haldia_network`

### 2. Start Database Services

Navigate to the database directory and start MongoDB and Redis:

```bash
cd shared/db/haldia-backend-service/docker/

# Start database services
docker-compose up -d

# Verify services are running
docker-compose ps
```

**Database Configuration:**
- **MongoDB Port:** `9009:27017`
- **Redis Port:** `9999:6379`
- **MongoDB Database:** `haldia_backend`
- **MongoDB User:** `haldia_backend_user`
- **MongoDB Password:** `Password@**********`

### 3. Configure GitHub Variables

Add the following secrets to your GitHub repository:

#### Required Secrets:
```
AWS_ACCOUNT_ID=209258198235
AWS_ACCESS_KEY_ID=your_aws_access_key
AWS_SECRET_ACCESS_KEY=your_aws_secret_key
SERVER_HOST=103.174.102.93
SERVER_USER=haldia-backend-service
SERVER_PASSWORD=**********
```

#### How to Add Secrets:
1. Go to your GitHub repository
2. Navigate to **Settings** → **Secrets and variables** → **Actions**
3. Click **New repository secret**
4. Add each secret with the exact name and value

## Service Architecture

### Port Allocation (9010-9030)

| **Service** | **Port** | **Description** |
|-------------|----------|-----------------|
| **Core Service** | `9010` | Main application service |
| **Auth Service** | `9011` | Authentication service (future) |
| **Notification Service** | `9012` | Notification service (future) |
| **Payment Service** | `9013` | Payment service (future) |
| **User Service** | `9014` | User management service (future) |
| **Order Service** | `9015` | Order management service (future) |
| **Inventory Service** | `9016` | Inventory service (future) |
| **Report Service** | `9017` | Reporting service (future) |
| **Analytics Service** | `9018` | Analytics service (future) |
| **Integration Service** | `9019` | Third-party integrations (future) |
| **Backup Service** | `9020` | Backup service (future) |

### Database Ports

| **Service** | **Port** | **Description** |
|-------------|----------|-----------------|
| **MongoDB** | `9009` | Primary database |
| **Redis** | `9999` | Cache and session store |

## Docker Structure

### File Organization

```
├── services/
│   ├── core/
│   │   ├── docker/
│   │   │   └── Dockerfile          # Service-specific Dockerfile
│   │   ├── src/
│   │   └── build.gradle.kts
│   └── [other-services]/
│       └── docker/
│           └── Dockerfile
├── docker-compose.yml              # Main compose file
├── docker-compose.core.yml         # Core service compose
├── docker-compose.auth.yml         # Auth service compose (future)
└── docker-compose.[service].yml    # Service-specific compose files
```

### Docker Compose Files

- **`docker-compose.yml`**: Main compose file with all services
- **`docker-compose.{service}.yml`**: Service-specific compose files
- **Service Detection**: CI/CD automatically detects and uses service-specific files

## Deployment Process

### Automatic Deployment (GitHub Actions)

1. **Push to main branch**: Triggers automatic deployment
2. **Manual deployment**: Use GitHub Actions workflow dispatch
3. **Service detection**: Only changed services are deployed

### Manual Deployment

```bash
# Navigate to project directory
cd /home/ubuntu/projects/haldia-backend-service

# Deploy specific service
docker-compose -f docker-compose.core.yml up -d core

# Check service status
docker-compose -f docker-compose.core.yml ps core

# View logs
docker-compose -f docker-compose.core.yml logs -f core
```

## Service Management

### Starting Services

```bash
# Start all services
docker-compose up -d

# Start specific service
docker-compose -f docker-compose.core.yml up -d core
```

### Stopping Services

```bash
# Stop all services
docker-compose down

# Stop specific service
docker-compose -f docker-compose.core.yml down core
```

### Viewing Logs

```bash
# View all logs
docker-compose logs -f

# View specific service logs
docker-compose -f docker-compose.core.yml logs -f core
```

### Health Checks

```bash
# Check service health
curl http://103.174.102.93:9010/actuator/health

# Check all services
for port in {9010..9030}; do
  echo "Checking port $port..."
  curl -s http://103.174.102.93:$port/actuator/health || echo "Service not running on port $port"
done
```

## Network Configuration

### Docker Networks

- **`backend-net`**: Internal service communication
- **`haldia_network`**: External network for database access

### Firewall Rules

Ensure the following ports are open:

```bash
# Application ports
sudo ufw allow 9010:9030/tcp

# Database ports
sudo ufw allow 9009/tcp  # MongoDB
sudo ufw allow 9999/tcp  # Redis

# SSH
sudo ufw allow 22/tcp
```

## Monitoring and Maintenance

### Service Status

```bash
# Check all running containers
docker ps

# Check service-specific containers
docker-compose -f docker-compose.core.yml ps
```

### Resource Usage

```bash
# Check resource usage
docker stats

# Check disk usage
docker system df
```

### Backup

```bash
# Backup MongoDB
docker exec haldia_backend_mongodb mongodump --out /backup

# Backup Redis
docker exec haldia_backend_redis redis-cli BGSAVE
```

## Troubleshooting

### Common Issues

1. **Port conflicts**: Ensure ports 9010-9030 and 9009, 9999 are available
2. **Permission issues**: Run `sudo chown -R haldia-backend-service:haldia-backend-service /home/ubuntu/projects/haldia-backend-service`
3. **Network issues**: Check if `haldia_network` exists: `docker network ls | grep haldia_network`

### Logs Location

- **Application logs**: `./services/docker/logs/`
- **Docker logs**: `docker-compose logs [service-name]`
- **System logs**: `/var/log/syslog`

## Security Considerations

1. **Change default passwords** in production
2. **Use SSL/TLS** for external connections
3. **Regular security updates** for the server
4. **Firewall configuration** to restrict access
5. **Regular backups** of database and configuration

## Support

For issues or questions:
1. Check the logs first
2. Verify all services are running
3. Ensure all GitHub secrets are configured
4. Check network connectivity and firewall rules

---

**Last Updated**: $(date)
**Version**: 1.0
