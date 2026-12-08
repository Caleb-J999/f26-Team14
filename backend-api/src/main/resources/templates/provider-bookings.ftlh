<#import "layout.ftlh" as layout>
<@layout.page title="Manage Bookings">
    <h2>Manage Bookings</h2>
    <#include "messages.ftlh">
    <#list bookings as booking>
        <article class="card">
            <h3>${booking.title}</h3>
            <p>Booking #${booking.id?c} · Customer #${booking.customerId?c}</p>
            <p>${booking.start} to ${booking.end}</p>
            <p>Status <strong>${booking.status!"Unknown"}</strong></p>
            <#assign upcoming = booking.upcoming>
            <#if (booking.status!"") == "CONFIRMED" || ((booking.status!"") == "PENDING" && upcoming)>
                <form action="/provider/bookings/${booking.id?c}/status" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
                    <#if booking.status == "PENDING">
                        <button name="status" value="CONFIRMED">Confirm</button>
                        <button name="status" value="REJECTED">Reject</button>
                    <#elseif upcoming>
                        <button name="status" value="CANCELLED">Cancel</button>
                    <#else>
                        <button name="status" value="COMPLETED">Mark Completed</button>
                    </#if>
                </form>
            </#if>
        </article>
    <#else>
        <p>No reservations yet.</p>
    </#list>
</@layout.page>
