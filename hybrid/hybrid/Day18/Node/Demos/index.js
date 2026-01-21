const express = require('express');
const cors = require('cors');
const config = require('config');
const employeeRoutesAddedApp = require('./routes/employees');
const adminRoutesAddedApp = require('./routes/admin');
const loginRoutesAddedApp = require('./routes/login');
const jwt = require('jsonwebtoken');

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
        var authHeaderDetails = request.headers.authorization ;
       
        if(authHeaderDetails!=null && authHeaderDetails!=undefined)
        {
            var key = config.get("jwtKey");

            var payLoadData  = jwt.verify(authHeaderDetails,key)
          
            var isTokenCorrect = payLoadData.isUserValid;
            //Check token validity here .. may be against DB or so..

            if(isTokenCorrect)
            {
                next()
            }
            else
            {
                response.write("Token Incorrect!");
                response.end();
            }
        }
        else
        {
                response.write("Token required. Pls Login!");
                response.end();
        }
    }
})

app.use('/login', loginRoutesAddedApp);
app.use('/employees', employeeRoutesAddedApp);
app.use('/admin', adminRoutesAddedApp);

app.listen(port,()=>{ console.log(`Server started at PORT No  ${port} `)})