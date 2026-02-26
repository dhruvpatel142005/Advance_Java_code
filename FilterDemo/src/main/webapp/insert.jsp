<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Extreme UI - Modern Registration</title>
    <style>
        /* --- CSS VARIABLES --- */
        :root {
            --primary: #00f2fe;
            --secondary: #4facfe;
            --accent: #ff0080;
            --glass: rgba(255, 255, 255, 0.05);
            --glass-border: rgba(255, 255, 255, 0.2);
            --text: #ffffff;
        }

        /* --- RESET & BASE --- */
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
            font-family: 'Inter', 'Segoe UI', sans-serif;
        }

        body {
            background: #050505;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            overflow: hidden;
            color: var(--text);
        }

        /* --- ANIMATED BACKGROUND --- */
        .bg-wrapper {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            z-index: -1;
            background: radial-gradient(circle at 50% 50%, #1a1a2e, #050505);
        }

        .blob {
            position: absolute;
            width: 500px;
            height: 500px;
            background: linear-gradient(135deg, var(--secondary), var(--accent));
            filter: blur(120px);
            border-radius: 50%;
            opacity: 0.4;
            animation: move 20s infinite alternate ease-in-out;
        }

        .blob-2 {
            right: -100px;
            bottom: -100px;
            background: var(--primary);
            animation-delay: -10s;
            width: 400px;
            height: 400px;
        }

        @keyframes move {
            from { transform: translate(-20%, -20%) rotate(0deg); }
            to { transform: translate(20%, 20%) rotate(360deg); }
        }

        /* --- THE GLASS CARD --- */
        .form-container {
            position: relative;
            background: var(--glass);
            backdrop-filter: blur(25px) saturate(180%);
            -webkit-backdrop-filter: blur(25px) saturate(180%);
            border: 1px solid var(--glass-border);
            padding: 40px;
            border-radius: 30px;
            box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
            width: 100%;
            max-width: 450px;
            transition: transform 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275), border 0.3s;
        }

        .form-container:hover {
            border: 1px solid rgba(255, 255, 255, 0.4);
            transform: scale(1.02);
        }

        h2 {
            font-size: 2.2rem;
            font-weight: 800;
            margin-bottom: 8px;
            background: linear-gradient(to right, #fff, var(--primary));
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        .subtitle {
            color: rgba(255, 255, 255, 0.6);
            margin-bottom: 35px;
            font-size: 0.9rem;
            letter-spacing: 1px;
        }

        /* --- INPUT STYLING --- */
        .input-row {
            display: flex;
            gap: 20px;
        }

        .input-group {
            position: relative;
            margin-bottom: 30px;
            width: 100%;
        }

        .input-group input {
            width: 100%;
            padding: 12px 0;
            font-size: 1rem;
            color: white;
            background: transparent;
            border: none;
            border-bottom: 2px solid rgba(255, 255, 255, 0.2);
            outline: none;
            transition: 0.3s;
        }

        .input-group label {
            position: absolute;
            top: 12px;
            left: 0;
            color: rgba(255, 255, 255, 0.5);
            pointer-events: none;
            transition: 0.3s all ease;
        }

        /* Input Interaction */
        .input-group input:focus ~ label,
        .input-group input:valid ~ label {
            top: -18px;
            font-size: 0.75rem;
            color: var(--primary);
            font-weight: bold;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .input-group input:focus {
            border-bottom: 2px solid var(--primary);
            filter: drop-shadow(0 0 5px var(--primary));
        }

        /* --- BUTTON --- */
        .submit-btn {
            width: 100%;
            padding: 15px;
            border: none;
            border-radius: 15px;
            background: linear-gradient(45deg, var(--secondary), var(--primary));
            color: #000;
            font-weight: 800;
            font-size: 1rem;
            text-transform: uppercase;
            cursor: pointer;
            transition: 0.4s;
            box-shadow: 0 10px 20px rgba(0, 242, 254, 0.2);
            margin-top: 10px;
        }

        .submit-btn:hover {
            letter-spacing: 2px;
            box-shadow: 0 0 30px rgba(0, 242, 254, 0.6);
            transform: translateY(-3px);
        }

        .submit-btn:active {
            transform: translateY(0);
        }

        /* --- FOOTER --- */
        .footer {
            margin-top: 25px;
            font-size: 0.85rem;
            color: rgba(255, 255, 255, 0.4);
            text-align: center;
        }

        .footer a {
            color: var(--primary);
            text-decoration: none;
            font-weight: bold;
        }

        .footer a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<%if(request.getAttribute("msg")!=null)
	{
		out.println(request.getAttribute("msg"));
	}
	%>
    <div class="bg-wrapper">
        <div class="blob"></div>
        <div class="blob blob-2"></div>
    </div>

    <div class="form-container">
        <form autocomplete="off" method="post" action="UserServlet">
            <h2>Sign Up</h2>
            <p class="subtitle">Welcome to Login Page</p>

            <div class="input-row">
                <div class="input-group">
                    <input type="text" name="fname" >
                    <label for="fname">First Name</label>
                </div>
                <div class="input-group">
                    <input type="text" name="lname" >
                    <label for="lname">Last Name</label>
                </div>
            </div>

            <div class="input-group">
                <input type="text" name="uname" >
                <label for="uname">Username</label>
            </div>

            <div class="input-group">
                <input type="password" name="password" >
                <label for="pass">Password</label>
            </div>

            
            <input type="submit" class="submit-btn" name="action" value="Login">

            <div class="footer">
                Already a member? <a href="#">LogIn</a>
            </div>
        </form>
    </div>

</body>
</html>