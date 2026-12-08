<#import "layout.ftlh" as layout>
<@layout.page title="Provider Login">
    <section class="card">
        <h2>Provider Login</h2>
        <#include "messages.ftlh">
        <form action="/provider/login" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
            <label>Email <input type="email" name="email" autocomplete="username" required></label>
            <label>Password <input type="password" name="password" autocomplete="current-password" required></label>
            <button type="submit">Log In</button>
        </form>
        <p><a href="/provider/signup">Create a Provider Account</a></p>
    </section>
</@layout.page>
