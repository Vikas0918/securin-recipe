# Recipe App — Spring Boot + MySQL + React


## 1) Backend Setup
```bash
cd backend
mvn spring-boot:run
```

APIs:
- `GET http://localhost:8080/api/recipes?page=1&limit=15`
- `GET http://localhost:8080/api/recipes/search?title=pie&rating=>=4.5&calories=<=400`


## 2) Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Open `http://localhost:5173`.

## 3) Replace Sample Data
We included a small `US_recipes.json` in `backend/src/main/resources/`. Replace it with your full dataset and restart the backend.
