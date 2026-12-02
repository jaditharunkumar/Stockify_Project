# Smart Inventory Backend Starter
## Requirements
Java 17, Maven, MySQL 8. Create database `smart_inventory`. Configure DB_URL, DB_USER, DB_PASSWORD and OPENAI_API_KEY environment variables.
## Run
`mvn spring-boot:run`
## APIs
Auth: POST `/api/auth/register`, POST `/api/auth/login`
Products: GET/POST `/api/products`, GET `/api/products/{id}`, PUT/DELETE `/api/products/{id}`, GET `/api/products/low-stock`
Suppliers: GET/POST `/api/suppliers`, PUT/DELETE `/api/suppliers/{id}`
Orders: GET/POST `/api/orders`, PUT `/api/orders/{id}/receive`
Transactions: GET/POST `/api/transactions`
Dashboard: GET `/api/dashboard`
Reports: GET `/api/reports/inventory`, GET `/api/reports/transactions`
AI: POST `/api/ai/ask`, GET `/api/ai/recommendations`, GET `/api/ai/forecast`
## Starter limitations
SecurityConfig currently permits requests; JWT classes are TODO and not wired in. The forecast endpoint is explicitly a placeholder, not a trained/statistical forecast. Enable authentication, authorization, robust validation and real dated sales data forecasting before deployment/submission.
