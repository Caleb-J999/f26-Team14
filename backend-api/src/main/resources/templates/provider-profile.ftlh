<#import "layout.ftlh" as layout>
<#assign isEditing = editing!false>
<@layout.page title="Provider Profile">
    <section class="card">
        <h2><#if isEditing>Edit Provider Profile<#else>Create a Provider Account</#if></h2>
        <#include "messages.ftlh">
        <form action="<#if isEditing>/provider/profile<#else>/provider/signup</#if>" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
            <label>First Name <input name="firstName" value="${provider.firstName!''}" maxlength="255" required></label>
            <label>Last Name <input name="lastName" value="${provider.lastName!''}" maxlength="255" required></label>
            <label>Email <input type="email" name="email" value="${provider.email!''}" maxlength="255" required></label>
            <label>Phone <input type="tel" name="phone" value="${provider.phone!''}" maxlength="255"></label>
            <label>Bio <textarea name="bio" maxlength="255">${provider.bio!''}</textarea></label>
            <#if !isEditing>
                <label>Password <input name="password" type="password" autocomplete="new-password" minlength="8" required></label>
            </#if>
            <button type="submit">Save Profile</button>
        </form>
        <#if isEditing>
            <form action="/provider/profile/remove" method="post">
            <input type="hidden" name="formToken" value="${formToken}">
                <label><input type="checkbox" required> Deactivate my account and hide my active listings.</label>
                <button type="submit">Remove Profile</button>
            </form>
        </#if>
    </section>
</@layout.page>
