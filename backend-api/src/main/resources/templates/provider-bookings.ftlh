
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>StudioShare - Manage Bookings</title>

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
            font-size: 34px;
            margin: 0 0 10px;
        }

        .container {
            max-width: 900px;
            margin: 45px auto;
            padding: 35px;
            background-color: white;
            border: 1px solid #ddd;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
        }

        input, select {
            padding: 12px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            font-family: Arial, sans-serif;
        }

        input {
            width: 100%;
            box-sizing: border-box;
        }

        .booking {
            border: 1px solid #ddd;
            padding: 25px;
            margin-top: 20px;
            background-color: #fafafa;
        }

        .booking h3 {
            margin-top: 0;
        }

        .button {
            display: inline-block;
            padding: 11px 20px;
            background-color: #2f8f4e;
            color: white;
            border: none;
            border-radius: 3px;
            text-decoration: none;
            font-size: 16px;
            cursor: pointer;
        }

        .back-button {
            background-color: #e4e4e4;
            color: #222;
            margin-left: 8px;
        }

        .success {
            background-color: #e4f5e9;
            color: #2f8f4e;
            padding: 12px;
            margin-bottom: 20px;
        }

        .error {
            background-color: #ffe5e5;
            color: #9b1c1c;
            padding: 12px;
            margin-bottom: 20px;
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
            <a href="/provider/bookings">Manage Bookings</a>
        </nav>
    </header>

    <section class="hero">
        <h2>Manage Your Bookings</h2>
        <p>View bookings and update their statuses.</p>
    </section>

    <main class="container">

        <h2>Provider Bookings</h2>

        <#if error??>
            <div class="error">${error}</div>
        </#if>

        <#if success??>
            <div class="success">${success}</div>
        </#if>

        <form action="/provider/bookings" method="get">

            <label for="providerId">Provider ID</label>

            <input
                type="number"
                id="providerId"
                name="providerId"
                min="1"
                value="${(providerId?c)!''}"
                required
            >

            <button class="button" type="submit">
                View Bookings
            </button>

        </form>

        <#if bookings??>

            <#if bookings?size == 0>

                <p>No bookings found for this provider.</p>

            <#else>

                <#list bookings as booking>

                    <div class="booking">

                        <h3>
                            Booking #${booking.bookingId?c}
                        </h3>

                        <p>
                            <strong>Studio:</strong>
                            ${booking.service.title}
                        </p>

                        <p>
                            <strong>Customer ID:</strong>
                            ${booking.customerId?c}
                        </p>

                        <p>
                            <strong>Start Time:</strong>
                            ${booking.startTime?string}
                        </p>

                        <p>
                            <strong>End Time:</strong>
                            ${booking.endTime?string}
                        </p>

                        <p>
                            <strong>Total Price:</strong>
                            $${(booking.totalPrice?c)!'0.00'}
                        </p>

                        <p>
                            <strong>Status:</strong>
                            ${booking.status!'PENDING'}
                        </p>

                        <form
                            action="/provider/bookings/${booking.bookingId?c}/status"
                            method="post"
                        >

                            <input
                                type="hidden"
                                name="providerId"
                                value="${providerId?c}"
                            >

                            <label for="status-${booking.bookingId?c}">
                                Update Booking Status
                            </label>

                            <select
                                id="status-${booking.bookingId?c}"
                                name="status"
                                required
                            >

                                <option value="CONFIRMED">
                                    Confirm Booking
                                </option>

                                <option value="CANCELLED">
                                    Cancel Booking
                                </option>

                            </select>

                            <button class="button" type="submit">
                                Update Status
                            </button>

                        </form>

                    </div>

                </#list>

            </#if>

        </#if>

        <br>

        <a class="button back-button"
           href="/provider/dashboard">
            Back to Dashboard
        </a>

    </main>

    <footer>
        <p>StudioShare - Find your space, create your vision.</p>
    </footer>

</body>
</html>
