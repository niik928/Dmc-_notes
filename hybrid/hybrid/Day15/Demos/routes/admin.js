const express = require('express');
const app =  express.Router();

app.get("/", (request, response)=>{
    response.write("GET received for ADMIN");
    response.end();
})

app.post("/", (request, response)=>{
    response.write("POST received for ADMIN");
    response.end();
})

app.put("/", (request, response)=>{
    response.write("PUT received for ADMIN");
    response.end();
})

app.delete("/", (request, response)=>{
    response.write("DELETE received for ADMIN");
    response.end();
})

module.exports = app;