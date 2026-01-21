const express = require('express');
const cors = require('cors');
const config = require('config');
const jwt = require('jsonwebtoken');

const employeeRoutesAddedApp = require('./routes/employees');
const adminRoutesAddedApp = require('./routes/admin');
const loginRoutesAddedApp = require('./routes/login');


const port = config.get("httpport");
const app = express();

app.use(cors());
app.use(express.json());

app.use((request, response, next)=>{
    if(request.url.includes("login"))
    {
        next();
    }
    else
    {
        var reply = {message : ""};

        if(request.headers.authorization!=null || request.headers.authorization!=undefined)
        {
            var key = config.get("jwtKey");

            var token = request.headers.authorization;
            var payLoad = jwt.verify(token, key);
            console.log(payLoad);
            if(payLoad.isUserValid)
            {
                next();
            }
            else
            {
                reply.message = "User / Token is invalid!";
                response.setHeader("content-type", "application/json");
                response.write(JSON.stringify(reply));
                response.end();
            }
        }
        else
        {
            reply.message = "Token is required.";
            response.setHeader("content-type", "application/json");
            response.write(JSON.stringify(reply));
            response.end();
        }
    }
})


app.use('/login', loginRoutesAddedApp);
app.use('/employees', employeeRoutesAddedApp);
app.use('/admin', adminRoutesAddedApp);

app.listen(port,()=>{ console.log(`Server started at PORT No  ${port} `)})