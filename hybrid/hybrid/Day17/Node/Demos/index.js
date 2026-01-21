const express = require('express');
const cors = require('cors');
const config = require('config');
const employeeRoutesAddedApp = require('./routes/employees');
const adminRoutesAddedApp = require('./routes/admin');


const port = config.get("httpport");
const app = express();

app.use(cors());
app.use(express.json());
app.use('/employees', employeeRoutesAddedApp);
app.use('/admin', adminRoutesAddedApp);

app.listen(port,()=>{ console.log(`Server started at PORT No  ${port} `)})