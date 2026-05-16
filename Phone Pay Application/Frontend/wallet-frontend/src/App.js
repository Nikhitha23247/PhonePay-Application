import React from "react";
import { BrowserRouter,Routes,Route } from "react-router-dom";

import Login from "./Components/login";
import Register from "./Components/register";
import Dashboard from "./Components/Dashboard";

function App(){

return(

<BrowserRouter>

<Routes>

<Route path="/" element={<Login/>}/>
<Route path="/register" element={<Register/>}/>
<Route path="/dashboard" element={<Dashboard/>}/>

</Routes>

</BrowserRouter>

);

}

export default App;