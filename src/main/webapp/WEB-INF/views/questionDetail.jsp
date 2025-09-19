<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title> Question Detail</title>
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

        h2 {
            color: #555;
        }

        form {
            margin-bottom: 20px;
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            width: 400px;
        }

        input[type="text"], select {
            margin: 10px 0;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            width: calc(100% - 22px);
            box-sizing: border-box;
        }

        button {
            padding: 10px 15px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s;
            width: 100%;
        }

        button:hover {
            background-color: #45a049;
        }

        .error {
            color: red;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>
<h2> Chi Tiết Câu Hỏi</h2>
<h3>${question.content}</h3>
<p>Nội Dung: ${question.content}</p>
<h3> Danh sách đáp án</h3>
<div class="answer-list">
    <c:forEach var="a" items="${answers}">
        <div class="answer-item">
            <p>
                    ${a.content}
                <strong>
                        ${a.isCorrect ? '(Đáp án đúng)' : ''}
                </strong>
            </p>
        </div>
    </c:forEach>
</div>
<form:form modelAttribute="answerDTO" action="/answers/questions/${id}/add" method="post">
    <h2 style="text-align: center">Thêm đáp án</h2>
    <form:label path="content"/>Nội Dung
    <form:input path="content"/>
    <form:errors path="content" cssClass="error"/>

    <form:label path="isCorrect"/>Đáp án đúng ?
   <form:select path="isCorrect">
       <form:option value="true"/>Đúng
       <form:option value="false"/>Sai
   </form:select>
    <form:errors path="isCorrect" cssClass="error"/>
    <button type="submit">Thêm</button>

</form:form>
</body>
</html>