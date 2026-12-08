<#import "layout.ftlh" as layout>
<@layout.page title="My Profile">
    <section class="card">
        <h2>Edit Customer Profile</h2>
        <#include "messages.ftlh">
        <form action="/profile" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
            <label>First Name <input name="firstName" value="${customer.firstName!''}" maxlength="255" required></label>
            <label>Last Name <input name="lastName" value="${customer.lastName!''}" maxlength="255" required></label>
            <label>Email <input name="email" type="email" value="${customer.email!''}" maxlength="255" required></label>
            <label>Phone <input name="phone" type="tel" value="${customer.phone!''}" maxlength="255"></label>
            <button type="submit">Save Profile</button>
        </form>
    </section>
</@layout.page>
