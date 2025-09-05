<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm"%>

<h1 style="color:red;text-align:center">Actor Registration page</h1>

<frm:form method="POST" modelAttribute="actor11">
    <table border="1" bgcolor="cyan">
     	<tr>
            <th>Actor Id</th>
            <th><frm:input path="id" readonly="true"/></th>
        </tr>
        <tr>
            <th>Actor Name</th>
            <th><frm:input path="name" /></th>
        </tr>
        <tr>
            <th>Actor Address</th>
            <th><frm:input path="addrs" /></th>
        </tr>
        <tr>
            <th>Actor Category</th>
            <th><frm:input path="category" /></th>
        </tr>
        <tr>
            <th>Actor Category</th>
            <th><frm:input path="fee" /></th>
        </tr>
        <tr>
            <th><input type="submit" value="edit actor" /></th>
            <th><input type="reset" value="cancel" /></th>
        </tr>
    </table>
</frm:form>
