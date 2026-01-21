const mysql = require('mysql');
//console.log(mysql);

//------------------------------------------Select * Code
// var connectionDetails = {
//                               host     : 'localhost',
//                               user     : 'root',
//                               password : 'manager',
//                               database : 'dmcdb',
//                               port: 3306
//                         };

// const connection = mysql.createConnection(connectionDetails);
// connection.connect();

// var queryText = `select * from employee`;

// connection.query(queryText, (error, result)=>{
//     if(error == null)
//     {
//         var dataInJSON = JSON.stringify(result); 
//         console.log(dataInJSON);
//     }
//     else
//     {
//         console.log("Something went wrong!");
//         console.log("Technical Details are:");
//         console.log(error);
//     }
// })

// connection.end();



//---------------------------------------------------Insert Code

// var connectionDetails = {
//                               host     : 'localhost',
//                               user     : 'root',
//                               password : 'manager',
//                               database : 'dmcdb',
//                               port: 3306
//                         };

// const connection = mysql.createConnection(connectionDetails);
// connection.connect();

// var queryText = `insert into employee(Name, Address) values("Yogesh","Nasik")`;

// connection.query(queryText, (error, result)=>{
//     if(error == null)
//     {
//         var dataInJSON = JSON.stringify(result); 
//         console.log(dataInJSON);
//     }
//     else
//     {
//         console.log("Something went wrong!");
//         console.log("Technical Details are:");
//         console.log(error);
//     }
// })

// connection.end();




//---------------------------------------------------update Code

// var connectionDetails = {
//                               host     : 'localhost',
//                               user     : 'root',
//                               password : 'manager',
//                               database : 'dmcdb',
//                               port: 3306
//                         };

// const connection = mysql.createConnection(connectionDetails);
// connection.connect();

// var queryText = 
//     `update employee set Name = "Yogeshwari", Address="Bhopal" where No = 5`;

// connection.query(queryText, (error, result)=>{
//     if(error == null)
//     {
//         var dataInJSON = JSON.stringify(result); 
//         console.log(dataInJSON);
//     }
//     else
//     {
//         console.log("Something went wrong!");
//         console.log("Technical Details are:");
//         console.log(error);
//     }
// })

// connection.end();




//---------------------------------------------------delete Code

// var connectionDetails = {
//                               host     : 'localhost',
//                               user     : 'root',
//                               password : 'manager',
//                               database : 'dmcdb',
//                               port: 3306
//                         };

// const connection = mysql.createConnection(connectionDetails);
// connection.connect();

// var queryText = 
//     `delete from employee where No = 5`;

// connection.query(queryText, (error, result)=>{
//     if(error == null)
//     {
//         var dataInJSON = JSON.stringify(result); 
//         console.log(dataInJSON);
//     }
//     else
//     {
//         console.log("Something went wrong!");
//         console.log("Technical Details are:");
//         console.log(error);
//     }
// })

// connection.end();
