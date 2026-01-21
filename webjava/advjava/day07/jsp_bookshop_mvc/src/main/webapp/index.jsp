<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Page</title>
</head>
<body>

    <h2>Login</h2>
    
    <form action="ctl?page=login" method="post">
        <label for="email">Email:</label><br>
        <input type="email" id="email" name="email" placeholder="Enter your email" required><br><br>

        <label for="password">Password:</label><br>
        <input type="password" id="password" name="passwd" placeholder="Enter your password" required><br><br>

        <input type="submit" value="Login">
    </form>

    <p>Don't have an account? <a href="ctl?page=newuser">Sign up</a></p>

</body>
</html>
