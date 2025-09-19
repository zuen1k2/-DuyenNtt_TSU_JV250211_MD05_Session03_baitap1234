<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Exam List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h1 {
            color: #333;
            text-align: center;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background-color: white;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: left;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
        form {
            margin: 0 auto;
            width: 500px;
            margin-bottom: 20px;
            background-color: #e9f5e9;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }
        input[type="text"] {
            padding: 8px;
            margin-right: 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            width: calc(100% - 22px);
        }
        button {
            margin: 0 auto;
            padding: 8px 12px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        button:hover {
            background-color: #45a049;
        }
        .pagination {
            text-align: center;
            margin-top: 20px;
        }
        .pagination button {
            margin: 0 5px;
        }
        .active {
            background-color: #4CAF50;
            color: white;
        }
        .error {
            color: red;
        }
    </style>
</head>
<body>
<h2> Danh sách bài thi</h2>
<form:form action="/exams/add" modelAttribute="exam" method="post">
    <form:label path="title"/>Tiêu đề
    <form:input path="title"/>
    <form:errors path="title" cssClass="error"/>

    <form:label path="description"/>Mô tả
    <form:input path="description"/>
    <form:errors path="description" cssClass="error"/>
   <button type="submit"> Lưu</button>
</form:form>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Tiêu Đề</th>
        <th>Mô Tả</th>
        <th>Hành Động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${exams}" var="e">
        <tr>
            <td>${e.id}</td>
            <td>${e.title}</td>
            <td>${e.description}</td>
            <td>
             <button>
                 <a href="/questions/exam/${e.id}"> Xem chi tiết </a>
             </button>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<div class="pagination">
    <c:forEach var="p" items="${pages}">
        <button class="${page == p ? 'active' : ''}">
            <a href="/exams?page=${p-1}" style="color: white; text-decoration: none;">${p}</a>
        </button>
    </c:forEach>
</div>
</body>
</html>