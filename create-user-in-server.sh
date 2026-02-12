#!/bin/bash
# Script to create a user with a password and give access to a folder
# Supports Ubuntu and AlmaLinux distributions

# Variables
USERNAME="haldia-backend-service"
PASSWORD="ChangeThisPassword"   # Replace with your desired password
PROJECT_DIR="/home/ubuntu/projects/haldia-backend-service"

# Detect OS and set package manager
if [ -f /etc/os-release ]; then
    . /etc/os-release
    OS=$ID
else
    echo "❌ Cannot detect OS"
    exit 1
fi

echo "===== Creating user: $USERNAME on $OS ====="

# 1. Create the user
echo "👤 Creating user: $USERNAME on $OS..."

if [ "$OS" = "ubuntu" ]; then
  sudo adduser --disabled-password --gecos "" $USERNAME
elif [ "$OS" = "almalinux" ]; then
  sudo useradd -m -s /bin/bash $USERNAME
else
  echo "❌ Unsupported OS: $OS"
  exit 1
fi

# 2. Set the password
echo "$USERNAME:$PASSWORD" | sudo chpasswd

# 3. Install Docker if not exists
if ! command -v docker &> /dev/null; then
  echo "📦 Installing Docker on $OS..."
  
  if [ "$OS" = "ubuntu" ]; then
    sudo apt-get update
    sudo apt-get install -y apt-transport-https ca-certificates curl gnupg lsb-release
    curl -fsSL https://download.docker.com/linux/ubuntu/gpg | sudo gpg --dearmor -o /usr/share/keyrings/docker-archive-keyring.gpg
    echo "deb [arch=amd64 signed-by=/usr/share/keyrings/docker-archive-keyring.gpg] https://download.docker.com/linux/ubuntu $(lsb_release -cs) stable" | sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
    sudo apt-get update
    sudo apt-get install -y docker-ce docker-ce-cli containerd.io
  elif [ "$OS" = "almalinux" ]; then
    sudo dnf update -y
    sudo dnf install -y dnf-plugins-core
    sudo dnf config-manager --add-repo https://download.docker.com/linux/centos/docker-ce.repo
    sudo dnf install -y docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin
  else
    echo "❌ Unsupported OS: $OS"
    exit 1
  fi
  
  sudo systemctl start docker
  sudo systemctl enable docker
  echo "✅ Docker installed on $OS"
else
  echo "✅ Docker already installed"
fi

# 4. Install unzip if not exists
if ! command -v unzip &> /dev/null; then
  echo "📦 Installing unzip on $OS..."
  
  if [ "$OS" = "ubuntu" ]; then
    sudo apt-get update
    sudo apt-get install -y unzip
  elif [ "$OS" = "almalinux" ]; then
    sudo dnf install -y unzip
  fi
  
  echo "✅ unzip installed on $OS"
else
  echo "✅ unzip already installed"
fi

# 5. Install AWS CLI if not exists
if ! command -v aws &> /dev/null; then
  echo "📦 Installing AWS CLI..."
  curl "https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip" -o "awscliv2.zip"
  unzip awscliv2.zip
  sudo ./aws/install
  rm -rf aws awscliv2.zip
  echo "✅ AWS CLI installed"
else
  echo "✅ AWS CLI already installed"
fi

# 6. Install Docker Compose if not exists
if ! command -v docker-compose &> /dev/null; then
  echo "📦 Installing Docker Compose on $OS..."
  
  if [ "$OS" = "ubuntu" ]; then
    sudo curl -L "https://github.com/docker/compose/releases/download/v2.20.2/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose
    sudo chmod +x /usr/local/bin/docker-compose
  elif [ "$OS" = "almalinux" ]; then
    # Docker Compose plugin should already be installed with Docker
    sudo ln -sf /usr/libexec/docker/cli-plugins/docker-compose /usr/local/bin/docker-compose
  fi
  
  echo "✅ Docker Compose installed on $OS"
else
  echo "✅ Docker Compose already installed"
fi

# 7. Add user to docker group (important for Docker access)
sudo usermod -aG docker $USERNAME

# 8. Configure passwordless sudo for the user
echo "$USERNAME ALL=(ALL) NOPASSWD: ALL" | sudo tee /etc/sudoers.d/$USERNAME
sudo chmod 440 /etc/sudoers.d/$USERNAME

# 9. Create the projects directory structure
sudo mkdir -p /home/ubuntu/projects
sudo chown -R ubuntu:ubuntu /home/ubuntu/projects
sudo chmod 755 /home/ubuntu/projects

# 10. Create the project directory if it doesn't exist
sudo mkdir -p $PROJECT_DIR

# 11. Give ownership of the folder to the new user
sudo chown -R $USERNAME:$USERNAME $PROJECT_DIR

# 12. Set proper permissions
sudo chmod 755 $PROJECT_DIR

# 13. Ensure the user can access the parent directory
sudo chmod 755 /home/ubuntu

# 14. Create Docker network if not exists
if ! docker network ls | grep -q "haldia_network"; then
  echo "🌐 Creating Docker network: haldia_network"
  sudo docker network create haldia_network
  echo "✅ Docker network created"
else
  echo "✅ Docker network already exists"
fi

echo "✅ User $USERNAME created successfully!"
echo "✅ Docker installed and configured"
echo "✅ unzip installed"
echo "✅ AWS CLI installed"
echo "✅ Docker Compose installed and configured"
echo "✅ User added to docker group"
echo "✅ Passwordless sudo configured"
echo "✅ Docker network 'haldia_network' created"
echo "✅ Access granted to folder: $PROJECT_DIR"
echo "✅ Ready for GitHub Actions deployment!"
