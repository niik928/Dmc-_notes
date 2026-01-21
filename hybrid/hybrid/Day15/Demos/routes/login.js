const express = require('express');
const app =  express.Router();
const jwt = require('jsonwebtoken');
const config = require('config');

//LOGIN POST
app.post("/", (request, response)=>{
    //Request.BODY contains username & password
   
    var userNameEncoded = request.body.userName;
    var passwordEncoded = request.body.password;

    var userName = atob(userNameEncoded);
    var password = atob(passwordEncoded);

    
    var reply = {token : null};

     //Check it here with DB .. that you will do as sunbeam students
    if(userName == "mahesh" && password == "mahesh@123")
    {
        var tokenPayLoad  = 
        {
            name : userName,
            createdAt : 101220241241,
            category : "jwtoken",
            role: "user",
            isUserValid : true
        };
        var key = config.get("jwtKey");

        var tokenValue = jwt.sign(tokenPayLoad, key);
        reply.token =  tokenValue;
    }
   
    response.setHeader("Content-Type", "application/json")
    response.write(JSON.stringify(reply));
    response.end();
})

module.exports = app;