import React,{useState,useEffect} from "react";
import { addMoney,sendMoney,getBalance,getTransactions } from "../Services/api";
import { useNavigate } from "react-router-dom";
import "./Dashboard.css";

function Dashboard(){

const navigate = useNavigate();

const [upiId,setUpiId] = useState("");
const [receiver,setReceiver] = useState("");

const [addAmount,setAddAmount] = useState("");
const [sendAmount,setSendAmount] = useState("");

const [balance,setBalance] = useState(0);
const [transactions,setTransactions] = useState([]);

const [section,setSection] = useState("wallet"); 
// wallet | pay | history

/* -------------------- API CALLS -------------------- */

const fetchBalance = async()=>{
if(!upiId) return;
const res = await getBalance(upiId);
setBalance(res.data.data);
};

const fetchTransactions = async()=>{
if(!upiId) return;
const res = await getTransactions(upiId);
setTransactions(res.data.data);
};

/* -------------------- ADD MONEY -------------------- */

const handleAddMoney = async()=>{

if(!upiId || !addAmount){
alert("Enter UPI and Amount");
return;
}

await addMoney({
upiId:upiId,
amount:addAmount
});

setAddAmount("");

fetchBalance();
fetchTransactions();
alert("Money Added Successfully");
};

/* -------------------- SEND MONEY -------------------- */

const handleSendMoney = async()=>{

if(!upiId || !receiver || !sendAmount){
alert("Enter all fields");
return;
}

try{

await sendMoney({
senderUpi:upiId,
receiverUpi:receiver,
amount:sendAmount
});

alert("Money Sent Successfully");

}catch{

alert("Transaction Failed");

}

setReceiver("");
setSendAmount("");

fetchBalance();
fetchTransactions();

};

/* -------------------- AUTO LOAD -------------------- */

useEffect(()=>{
fetchBalance();
fetchTransactions();
},[upiId]);

return(

<div className="dashboard">

{/* HEADER */}

<div className="topbar">

<h1>PhonePe</h1>

<p>{upiId || "Enter UPI ID"}</p>

<div className="menu">

<button
className={section==="wallet"?"active":""}
onClick={()=>setSection("wallet")}
>
💰 Wallet
</button>

<button
className={section==="pay"?"active":""}
onClick={()=>setSection("pay")}
>
💸 Pay
</button>

<button
className={section==="history"?"active":""}
onClick={()=>setSection("history")}
>
📜 History
</button>

<button
onClick={()=>{
localStorage.clear();
navigate("/");
}}
>
🚪 Logout
</button>

</div>

</div>


{/* WALLET SECTION */}

{section==="wallet" && (

<div className="balance-card">

<h3>Wallet Balance</h3>

<h1>₹{balance}</h1>

<input
placeholder="Enter UPI ID"
value={upiId}
onChange={(e)=>setUpiId(e.target.value)}
/>

<button
className="check-btn"
onClick={fetchBalance}
>
Check Balance
</button>

</div>

)}


{/* PAY SECTION */}

{section==="pay" && (

<div className="cards">

{/* ADD MONEY */}

<div className="card">

<h3>💰 Add Money</h3>

<input
placeholder="Amount"
value={addAmount}
onChange={(e)=>setAddAmount(e.target.value)}
/>

<button onClick={handleAddMoney}>
Add Money
</button>

</div>


{/* SEND MONEY */}

<div className="card">

<h3>💸 Send Money</h3>

<input
placeholder="Receiver UPI"
value={receiver}
onChange={(e)=>setReceiver(e.target.value)}
/>

<input
placeholder="Amount"
value={sendAmount}
onChange={(e)=>setSendAmount(e.target.value)}
/>

<button onClick={handleSendMoney}>
Send Money
</button>

</div>

</div>

)}


{/* HISTORY SECTION */}

{section==="history" && (

<div className="transactions">

<h3>Transaction History</h3>

{transactions.length===0 ? (

<p>No Transactions Found</p>

):(transactions.map((t)=>(

<div key={t.id} className="transaction">

<div>

<p>{t.senderUpi} ➜ {t.receiverUpi}</p>

<p style={{fontSize:"12px",color:"#777"}}>
{t.status || "Success"}
</p>

</div>

<div className="amount">

₹{t.amount}

</div>

</div>

)))}

</div>

)}

</div>

);

}

export default Dashboard;