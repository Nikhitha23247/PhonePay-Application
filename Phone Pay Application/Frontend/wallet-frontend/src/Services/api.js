import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080/api"
});

// USER APIs
export const registerUser = (data) => API.post("/users/register", data);
export const loginUser = (data) => API.post("/users/login", data);

// WALLET APIs
export const addMoney = (data) => API.post("/wallet/add-money", data);
export const sendMoney = (data) => API.post("/wallet/send", data);
export const getBalance = (upiId) => API.get(`/wallet/balance/${upiId}`);
export const getTransactions = (upiId) => API.get(`/wallet/transactions/${upiId}`);