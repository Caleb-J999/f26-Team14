<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>StudioShare - Provider Dashboard</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            color: #222;
        }

        header {
            background-color: white;
            padding: 20px 60px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #ddd;
        }

        header h1 {
            margin: 0;
        }

        nav {
            display: flex;
            align-items: center;
            gap: 25px;
        }

        nav a {
            text-decoration: none;
            color: #222;
        }

        .hero {
            background-color: #123d2b;
            color: white;
            padding: 70px 60px;
        }

        .hero h2 {
            font-size: 36px;
            margin-bottom: 10px;
        }

        .dashboard {
            padding: 50px 60px;
        }

        .dashboard h2 {
            text-align: center;
            margin-bottom: 35px;
        }

        .cards {
            display: flex;
            gap: 25px;
            justify-content: center;
            flex-wrap: wrap;
        }

        .card {
            background-color: white;
            border: 1px solid #ddd;
            width: 280px;
            padding: 25px;
        }

        .card h3 {
            margin-top: 0;
        }

        .button {
            display: inline-block;
            margin-top: 15px;
            padding: 10px 18px;
            background-color: #2f8f4e;
            color: white;
            text-decoration: none;
            border-radius: 3px;
        }

        footer {
            background-color: #123d2b;
            color: white;
            text-align: center;
            padding: 25px;
            margin-top: 50px;
        }
    </style>
</head>

<body>

    <header>
        <h1>StudioShare</h1>

        <nav>
            <a href="/provider/dashboard">Home</a>
            <a href="/provider/listings">My Listings</a>
            <a href="/provider/listings/create">List Your Space</a>
            <a href="/provider/profile">Profile</a>
            <a href="/provider/bookings">Bookings</a>
            <a href="/provider/reviews">Reviews</a>
            <a href="/provider/statistics">Statistics</a>
        </nav>
    </header>

    <section class="hero">
        <h2>Manage Your Creative Spaces</h2>
        <p>Create listings, update your spaces, and manage your bookings.</p>
    </section>

    <main class="dashboard">

        <h2>Provider Dashboard</h2>

        <div class="cards">

            <div class="card">
                <h3>Create a Listing</h3>
                <p>Add a new creative space for customers to discover and book.</p>
                <a class="button" href="/provider/listings/create">
                    Create Listing
                </a>
            </div>

            <div class="card">
                <h3>Edit a Listing</h3>
                <p>Choose an existing creative space to update its information.</p>
                <a class="button" href="/provider/listings">
                    View My Listings
                </a>
            </div>

        </div>

    </main>

    <footer>
        <p>StudioShare - Find your space, create your vision.</p>
        <form action="/logout" method="post">
            <input type="hidden" name="formToken" value="${formToken}"><button type="submit">Log Out</button></form>
    </footer>

</body>
</html>