<#import "layout.ftlh" as layout>
<@layout.page title="Customer Statistics">
    <section class="card">
        <h2>Customer Statistics</h2>
        <dl>
            <dt>Reservations</dt><dd>${bookingCount?c}</dd>
            <dt>Unique customers</dt><dd>${customerCount?c}</dd>
            <dt>Completed reservations</dt><dd>${completedCount?c}</dd>
            <dt>Reviews</dt><dd>${reviewCount?c}</dd>
            <dt>Average rating</dt><dd><#if averageRating??>${averageRating?string["0.0"]}/5<#else>No ratings yet</#if></dd>
        </dl>
    </section>
</@layout.page>
