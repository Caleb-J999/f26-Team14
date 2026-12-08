<#import "layout.ftlh" as layout>
<@layout.page title="Space Details">
    <article class="card">
        <h2>${listing.title}</h2>
        <p>${listing.location!"Location unavailable"}</p>
        <#if listing.spaceType?has_content><p>${listing.spaceType}</p></#if>
        <p>${listing.description}</p>
        <p>$${listing.pricePerHour?string["0.00"]} per hour</p>
        <#if listing.capacity??><p>Capacity ${listing.capacity?c}</p></#if>
        <a class="button" href="/spaces/${listing.serviceId?c}/book">View Availability and Book</a>
    </article>
    <h2>Reviews</h2>
    <#list reviews as review>
        <article class="card">
            <p>${review.rating?c}/5</p>
            <p>${review.comment}</p>
            <#if review.reply?has_content><p><strong>Provider Reply</strong> ${review.reply}</p></#if>
        </article>
    <#else>
        <p>No reviews yet.</p>
    </#list>
</@layout.page>
