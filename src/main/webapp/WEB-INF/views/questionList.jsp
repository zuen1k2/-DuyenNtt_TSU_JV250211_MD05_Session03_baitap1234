<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Question List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h1 {
            color: #333;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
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
            margin-bottom: 20px;
        }
        input[type="text"] {
            padding: 8px;
            margin-right: 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        button {
            padding: 8px 12px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
<h2> Danh sách câu hỏi</h2>
<h3> Bài thi : ${exam.title}</h3>
<button>
    <a href="/questions/exam/${examId}/add">Thêm mới câu hỏi</a>
</button>
<table>
    <tr>
        <th>ID</th>
        <th>Nội Dung</th>
        <th>Hành Động</th>
    </tr>
    <c:forEach var="q" items="${questions}">
        <tr>
            <td>${q.id}</td>
            <td>${q.content}</td>
            <td>
                <button> <a href="/answers/questions/${q.id}"> Xem chi tiết</a></button>
            </td>
        </tr>
    </c:forEach>

</table>
</body>
</html>