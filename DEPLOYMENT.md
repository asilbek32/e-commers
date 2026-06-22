# DigitalOcean Deployment Guide

## 1. Droplet tayyorlash
- Ubuntu 24.04 LTS, 2GB RAM ($12/oy)
- SSH bilan kiring: `ssh root@YOUR_IP`

## 2. Docker o'rnatish
```bash
curl -fsSL https://get.docker.com | sh
apt-get install -y docker-compose-plugin
```

## 3. Loyihani serverga yuklash
```bash
# Mahalliy kompyuterdan:
scp -r ./backend root@YOUR_IP:/opt/ecommerce

# Yoki GitHub orqali:
git clone https://github.com/yourusername/backend.git /opt/ecommerce
```

## 4. .env fayl yaratish
```bash
cd /opt/ecommerce
cp .env.example .env
nano .env   # <-- o'z qiymatlaringizni kiriting
```

## 5. Ishga tushirish
```bash
docker compose up -d --build
docker compose logs -f app
```

## 6. Firewall
```bash
ufw allow OpenSSH
ufw allow 8080/tcp
ufw enable
```

## 7. Foydali buyruqlar
```bash
docker compose ps              # holat
docker compose logs -f app     # loglar
docker compose restart app     # qayta ishga tushirish
docker compose down            # to'xtatish

# Yangi versiya deploy:
git pull && docker compose up -d --build app
```

## Muhim!
- `.env` faylni hech qachon git ga qo'shmang
- JWT_SECRET kamida 32 belgi bo'lsin
- DB_PASSWORD kuchli parol ishlating
