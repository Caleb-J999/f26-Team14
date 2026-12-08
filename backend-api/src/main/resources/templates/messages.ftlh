<#if notice??><p class="success" role="status">${notice}</p></#if>
<#if error??><p class="error" role="alert">${error}</p></#if>
<#if errorMessage??><p class="error" role="alert">${errorMessage}</p></#if>
<#if errors?has_content>
    <ul class="error" role="alert">
        <#list errors as item><li>${item.defaultMessage!"Invalid input"}</li></#list>
    </ul>
</#if>
