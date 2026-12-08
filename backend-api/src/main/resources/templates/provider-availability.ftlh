<#import "layout.ftlh" as layout>
<@layout.page title="Availability">
    <section class="card">
        <h2>Availability for ${listing.title}</h2>
        <#include "messages.ftlh">
        <ul>
            <#list windows as window>
                <li>${window.start} to ${window.end}</li>
            <#else>
                <li>No availability windows yet.</li>
            </#list>
        </ul>
        <form action="/provider/listings/${listing.serviceId?c}/availability" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
            <label>Start <input type="datetime-local" name="start" required></label>
            <label>End <input type="datetime-local" name="end" required></label>
            <button type="submit">Add Availability</button>
        </form>
        <a href="/provider/listings">My Listings</a>
    </section>
</@layout.page>
