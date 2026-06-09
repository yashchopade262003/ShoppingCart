# ShoppingKart — Layered Architecture with Hibernate ORM

A professional Java EE web application rebuilt with a clean **4-layer architecture**
and **Hibernate ORM** replacing all manual JDBC connections.

---

## Project Architecture

```
src/main/java/com/shoppingkart/
├── model/           ← JPA Entities  (Customer, Employee, Product)
├── dao/             ← Data Access   (Hibernate Session — DB only)
├── service/         ← Business Logic (validation, orchestration)
├── servlet/
│   ├── customer/    ← Customer Servlets (register, login, home, logout, forgot)
│   ├── employee/    ← Employee Servlets (register, login, dashboard, logout, forgot)
│   └── product/     ← ProductServlet   (add, list, update, delete via action param)
└── util/            ← HibernateUtil (SessionFactory singleton), AppContextListener

src/main/resources/
├── hibernate.cfg.xml   ← DB config + C3P0 pool + entity mappings
└── logback.xml         ← Logging config (console + rolling file)

src/main/webapp/
├── index.jsp
└── WEB-INF/
    ├── web.xml
    └── views/
        ├── customer/   ← portal, signup, signin, forgot, home, success pages
        ├── employee/   ← portal, register, login, dashboard, forgot, success pages
        └── product/    ← add, update, delete, list
```

---

## Tech Stack

| Layer       | Technology                          |
|-------------|-------------------------------------|
| ORM         | Hibernate 5.6 + JPA annotations     |
| Connection Pool | C3P0 (via hibernate-c3p0)       |
| Database    | PostgreSQL 16                        |
| Backend     | Java 11, Servlet 4.0, JSP           |
| Frontend    | JSP + JSTL + plain CSS              |
| Logging     | SLF4J + Logback                     |
| Build       | Maven 3                             |
| Server      | Apache Tomcat 9+                    |

---

## Setup Instructions

### 1. Database Setup

Create the PostgreSQL database:

```sql
CREATE DATABASE shoppingkart;
```

> Hibernate will auto-create all tables on first run (`hbm2ddl.auto=update`).

### 2. Configure Database Credentials

Edit `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">jdbc:postgresql://localhost:5432/shoppingkart</property>
<property name="hibernate.connection.username">YOUR_USERNAME</property>
<property name="hibernate.connection.password">YOUR_PASSWORD</property>
```

### 3. Build the WAR

```bash
mvn clean package
```

The WAR will be created at `target/ShoppingKart.war`.

### 4. Deploy

Copy `ShoppingKart.war` into Tomcat's `webapps/` directory and start Tomcat:

```bash
cp target/ShoppingKart.war $TOMCAT_HOME/webapps/
$TOMCAT_HOME/bin/startup.sh
```

### 5. Access the Application

Open: [http://localhost:8080/ShoppingKart](http://localhost:8080/ShoppingKart)

---

## URL Map

| URL                        | Description                     |
|----------------------------|---------------------------------|
| `/`                        | Landing page                    |
| `/customer/register`       | Customer registration (POST)    |
| `/customer/login`          | Customer login (POST)           |
| `/customer/home`           | Customer shop (GET, protected)  |
| `/customer/logout`         | Customer logout                 |
| `/customer/forgot`         | Customer forgot password        |
| `/customer/reset-password` | Customer password reset (POST)  |
| `/employee/register`       | Employee registration (POST)    |
| `/employee/login`          | Employee login (POST)           |
| `/employee/dashboard`      | Employee dashboard (protected)  |
| `/employee/logout`         | Employee logout                 |
| `/employee/forgot`         | Employee forgot password        |
| `/product?action=list`     | List all products               |
| `/product?action=showAdd`  | Show add product form           |
| `/product?action=add`      | Add product (POST)              |
| `/product?action=showUpdate` | Show update form              |
| `/product?action=update`   | Update product (POST)           |
| `/product?action=delete&id=X` | Delete product (GET)         |

---

## Key Design Decisions

- **No manual JDBC** — all DB access goes through Hibernate Sessions
- **C3P0 connection pool** — efficient connection management
- **Views in WEB-INF** — JSPs are not directly accessible via URL
- **Session-secured routes** — `/customer/home` and `/employee/dashboard` redirect to login if no session
- **Single ProductServlet** — action-dispatch pattern keeps product management in one place
- **AppContextListener** — SessionFactory initialized once at startup, closed on shutdown
