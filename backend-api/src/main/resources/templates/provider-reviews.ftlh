<#import "layout.ftlh" as layout>
<@layout.page title="Customer Reviews">
    <h2>Customer Reviews</h2>
    <#include "messages.ftlh">
    <#list reviews as review>
        <article class="card">
            <h3>${review.booking.service.title}</h3>
            <p>${review.rating?c}/5</p>
            <p>${review.comment}</p>
            <form action="/provider/reviews/${review.id?c}/reply" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
                <label>Public Reply <textarea name="reply" maxlength="1000" required>${review.reply!''}</textarea></label>
                <button type="submit">Save Reply</button>
            </form>
        </article>
    <#else>
        <p>Your listings have no reviews yet.</p>
    </#list>
</@layout.page>
