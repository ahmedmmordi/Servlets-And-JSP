<%@ page contentType="text/html;charset=UTF-8"%>
<html>
    <head>
        <title>Registration Page</title>
        <style>
            /* Page layout */
            html, body {
                height: 100%;
                margin: 0;
            }

            body {
                font-family: system-ui, -apple-system, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
                background: linear-gradient(180deg, #f4f7fb 0%, #eef3fb 100%);
                color: #263238;
                display: flex;
                align-items: center;
                justify-content: center;
                padding: 24px;
                -webkit-font-smoothing: antialiased;
                -moz-osx-font-smoothing: grayscale;
            }

            /* Page title */
            h1 {
                text-align: center;
                margin: 0 0 18px 0;
                font-size: 1.6rem;
                font-weight: 700;
                color: #1f2933;
            }

            /* Form container */
            form {
                background: #ffffff;
                border-radius: 12px;
                box-shadow: 0 10px 30px rgba(33, 47, 61, 0.08);
                padding: 22px;
                width: 480px;
                box-sizing: border-box;
                margin: 0 auto;
            }

            /* Labels and inputs */
            label {
                display: block;
                margin-top: 12px;
                margin-bottom: 6px;
                font-size: 0.9rem;
                font-weight: 600;
                color: #374151;
            }

            input[type="text"],
            input[type="email"],
            input[type="password"],
            input[type="number"] {
                width: 100%;
                padding: 10px 12px;
                font-size: 1rem;
                line-height: 1.25;
                border: 1px solid #d6dbe6;
                border-radius: 8px;
                box-sizing: border-box;
                transition: border-color 160ms ease, box-shadow 160ms ease, transform 160ms ease;
                background: #fafbff;
            }

            input::placeholder {
                color: #9aa5b1;
            }

            input:focus {
                outline: none;
                border-color: #6b9cff;
                box-shadow: 0 6px 18px rgba(107, 156, 255, 0.12);
                background: #fff;
            }

            /* Number input small polish */
            input[type="number"]::-webkit-inner-spin-button,
            input[type="number"]::-webkit-outer-spin-button {
                -webkit-appearance: none;
                margin: 0;
            }

            /* Button */
            button[type="submit"] {
                display: block;
                width: 100%;
                margin-top: 18px;
                padding: 12px 14px;
                font-size: 1rem;
                font-weight: 700;
                border: none;
                border-radius: 10px;
                cursor: pointer;
                background: linear-gradient(90deg, #2b6ef6 0%, #4b79f7 100%);
                color: #ffffff;
                box-shadow: 0 6px 18px rgba(43, 110, 246, 0.18);
                transition: transform 120ms ease, box-shadow 120ms ease, opacity 120ms ease;
            }

            button[type="submit"]:hover {
                transform: translateY(-2px);
                box-shadow: 0 12px 32px rgba(43, 110, 246, 0.22);
            }

            button[type="submit"]:active {
                transform: translateY(0);
                opacity: 0.97;
            }
        </style>
    </head>
    <body>
        <div style="text-align: center;">
            <h1>Register Account</h1>
            <form method="post" action="/RegistrationServlet">
                <label for="email">Email</label>
                <input type="email" id="email" name="theEmail" required>

                <label for="name">Name</label>
                <input type="text" id="name" name="theName" required>

                <label for="age">Age</label>
                <input type="number" id="age" name="theAge" required>

                <label for="password">Password</label>
                <input type="password" id="password" name="thePass" required>

                <label for="confirmPassword">Confirm Password</label>
                <input type="password" id="confirmPassword" name="theConfirmPass" required>

                <button type="submit">Create Account</button>
            </form>
        </div>
    </body>
</html>