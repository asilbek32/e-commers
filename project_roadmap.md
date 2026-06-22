# 📋 E-Commerce Loyiha — Texnik Topshiriq (TZ)

---

## 🎯 Loyiha Maqsadi
To'liq funksional E-Commerce platforma qurish.
- **Backend:** Java 17 + Spring Boot 3 + PostgreSQL
- **Frontend:** React + Redux Toolkit + Tailwind CSS
- **Auth:** JWT (Access + Refresh Token)

---

## 🏗️ BOSQICHLAR

---

### ✅ BOSQICH 1 — Loyiha Skeleti (1–2 kun)
> Hech narsa yozmasdan oldin tuzilma tayyor bo'lishi kerak

- [ ] GitHub repo yaratish (`ecommerce-backend`, `ecommerce-frontend`)
- [ ] Spring Boot loyiha yaratish (start.spring.io)
  - Dependencies: Web, JPA, Security, PostgreSQL, Lombok, Validation
- [ ] Papka strukturasini yaratish (entity, dto, repository, service, controller, config, exception, security)
- [ ] `application.properties` sozlash
- [ ] PostgreSQL database yaratish
- [ ] Loyiha ishga tushishini tekshirish (`mvn spring:run`)

---

### ✅ BOSQICH 2 — Database & Entitylar (2–3 kun)
> SQL jadvallarni Java Entity ga o'girish

- [ ] `User` entity + `Role` enum (CUSTOMER, ADMIN)
- [ ] `Category` entity (parent_id bilan — sub-category)
- [ ] `Brand` entity
- [ ] `Product` entity
- [ ] `ProductImage` entity
- [ ] `Cart` + `CartItem` entity
- [ ] `Order` + `OrderItem` entity
- [ ] `Address` entity
- [ ] `Review` entity
- [ ] `Wishlist` entity
- [ ] `Coupon` entity
- [ ] Barcha Repository interfeyslari yaratish (JpaRepository)
- [ ] `ddl-auto=update` bilan jadvallar avtomatik yaratilishini tekshirish

---

### ✅ BOSQICH 3 — Auth (3–4 kun)
> Eng muhim qism — hamma narsa shu ustiga quriladi

- [ ] `UserDetailsService` implementatsiyasi
- [ ] `JwtUtil` — token yaratish, tekshirish, o'qish
- [ ] `JwtFilter` — har so'rovda tokenni tekshirish
- [ ] `SecurityConfig` — qaysi endpointlar ochiq, qaysilari himoyalangan
- [ ] **POST** `/api/auth/register` — ro'yxatdan o'tish
  - Validatsiya (email format, parol uzunligi)
  - BCrypt bilan parolni hash qilish
  - JWT qaytarish
- [ ] **POST** `/api/auth/login` — kirish
  - JWT qaytarish
- [ ] **GET** `/api/auth/me` — joriy foydalanuvchi ma'lumoti
- [ ] Postman bilan test qilish

---

### ✅ BOSQICH 4 — Category & Brand API (1–2 kun)

- [ ] `CategoryService` + `CategoryController`
- [ ] **GET** `/api/categories` — barchasi (daraxat shaklida)
- [ ] **GET** `/api/categories/{slug}`
- [ ] **POST** `/api/admin/categories` — yaratish (ADMIN)
- [ ] **PUT** `/api/admin/categories/{id}` — tahrirlash (ADMIN)
- [ ] **DELETE** `/api/admin/categories/{id}` — o'chirish (ADMIN)
- [ ] Xuddi shunday `BrandController`

---

### ✅ BOSQICH 5 — Product API (3–4 kun)
> Eng katta va muhim qism

- [ ] `ProductService` + `ProductController`
- [ ] **GET** `/api/products` — filtrlash bilan
  - `?category=phones` — kategoriya bo'yicha
  - `?brand=samsung` — brend bo'yicha
  - `?minPrice=100&maxPrice=500` — narx oralig'i
  - `?search=iphone` — qidiruv
  - `?sort=price_asc` — saralash
  - `?page=0&size=12` — pagination
- [ ] **GET** `/api/products/{slug}` — bitta mahsulot (to'liq)
- [ ] **POST** `/api/admin/products` — mahsulot qo'shish (ADMIN)
- [ ] **PUT** `/api/admin/products/{id}` — tahrirlash (ADMIN)
- [ ] **DELETE** `/api/admin/products/{id}` — o'chirish (ADMIN)
- [ ] Rasm yuklash (Multipart)
- [ ] `ProductResponseDTO` — faqat kerakli maydonlar qaytsin

---

### ✅ BOSQICH 6 — Cart API (1–2 kun)

- [ ] **GET** `/api/cart` — savatchani ko'rish (JWT kerak)
- [ ] **POST** `/api/cart/add` — mahsulot qo'shish `{ productId, quantity }`
- [ ] **PUT** `/api/cart/update` — miqdorni o'zgartirish
- [ ] **DELETE** `/api/cart/remove/{productId}` — o'chirish
- [ ] **DELETE** `/api/cart/clear` — savatchani tozalash
- [ ] Narxni avtomatik hisoblash (service ichida)

---

### ✅ BOSQICH 7 — Order API (2–3 kun)

- [ ] **POST** `/api/orders` — buyurtma berish
  - Cart itemlarni Order itemlarga ko'chirish
  - Stock miqdorini kamaytirish
  - Cartni tozalash
- [ ] **GET** `/api/orders/my` — mening buyurtmalarim
- [ ] **GET** `/api/orders/{orderNumber}` — bitta buyurtma
- [ ] **PUT** `/api/admin/orders/{id}/status` — statusni o'zgartirish (ADMIN)
- [ ] **GET** `/api/admin/orders` — barcha buyurtmalar (ADMIN)

---

### ✅ BOSQICH 8 — Qo'shimcha Funksiyalar (2–3 kun)

- [ ] **Review API**
  - POST `/api/reviews` — sharh qoldirish
  - GET `/api/products/{id}/reviews`
  - Sharh qo'shilganda product.rating_avg yangilansin
- [ ] **Wishlist API**
  - POST `/api/wishlist/toggle/{productId}`
  - GET `/api/wishlist`
- [ ] **Coupon API**
  - POST `/api/coupons/apply` — kupon tekshirish

---

### ✅ BOSQICH 9 — Global Sozlamalar (1–2 kun)

- [ ] `GlobalExceptionHandler` — barcha xatolar bir joyda
  - `ResourceNotFoundException` → 404
  - `ValidationException` → 400
  - `UnauthorizedException` → 401
- [ ] Barcha Response lar bir xil formatda:
```json
{
  "success": true,
  "message": "Mahsulotlar ro'yxati",
  "data": [...],
  "timestamp": "2024-05-13T10:00:00"
}
```
- [ ] CORS sozlash (React uchun localhost:3000 ga ruxsat)
- [ ] Swagger / OpenAPI qo'shish (API dokumentatsiya)

---

### ✅ BOSQICH 10 — Frontend: React (2–3 hafta)

- [ ] Loyiha yaratish: `npm create vite@latest`
- [ ] Routing (React Router v6)
- [ ] Redux Toolkit + Axios sozlash
- [ ] JWT token saqlash va har so'rovga qo'shish (interceptor)

**Sahifalar:**
- [ ] `/` — Bosh sahifa (featured mahsulotlar)
- [ ] `/products` — Katalog (filter, qidiruv, pagination)
- [ ] `/products/:slug` — Mahsulot sahifasi
- [ ] `/cart` — Savatcha
- [ ] `/checkout` — Buyurtma berish
- [ ] `/orders` — Buyurtmalarim
- [ ] `/login` `/register` — Auth sahifalari
- [ ] `/admin` — Admin panel (mahsulot qo'shish, buyurtmalar)

---

## 📌 Professional Qoidalar

1. **Har bir bosqich tugagach** — GitHub ga commit qiling
   - `feat: add user authentication`
   - `feat: add product filter api`
   - `fix: cart item quantity bug`

2. **Hech qachon** `main` ga to'g'ridan-to'g'ri push qilmang
   - `main` — production
   - `develop` — ish branch
   - `feature/auth` — yangi feature uchun

3. **DTO ishlatish** — Entity ni to'g'ridan-to'g'ri qaytarmang

4. **Service layerda** biznes logika bo'lsin, Controllerda faqat HTTP

5. **Har bir API** Postman da testdan o'tsin, keyin keyingisiga o'ting

---

## 🚀 Boshlash Tartibi (Xulosa)

```
1. Skeleti       →  2. Entitylar  →  3. Auth
4. Category/Brand →  5. Product   →  6. Cart
7. Order         →  8. Extras    →  9. Global sozlamalar
10. Frontend
```
