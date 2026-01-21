const express = require('express');
// console.log(express);

const app = express();

app.get("/employees", (request, response)=>{
    response.write("GET request received for /employees");
    response.end();
});

app.post("/employees", (request, response)=>{
    response.write("POST request received for /employees");
    response.end();
});

app.put("/employees", (request, response)=>{
    response.write("PUT request received for /employees");
    response.end();
});

app.delete("/employees", (request, response)=>{
    response.write("DELETE request received for /employees");
    response.end();
});

app.listen(9898,()=>{console.log("Server started at PORT No 9898 ")})