<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<link href="/css/common.css" rel="stylesheet" />

<style>
   td {
      text-align: center;      
   }
   td:nth-of-type(1) {  width:200px;  }
   tr:last-of-type > td {background: #fff;}
   input { width : 100%; }
   input[type=submit] { width : 100px; }
   
   .tdUserId{
      text-align : left;
      input[type="text"]{
         width : 300px;
      }
      input[type="button"]{
         width : 100px;
      }
   }

</style>

</head>
<body>
  <main>
    <h2>사용자 추가</h2>
    <form  action="/Users/Write" method="POST" >
      <table>
        <tr>
          <td>사용자 아이디</td>
          <td class="tdUserId">
              <input type="text" name="userid" />
              <input type="button" value="중복확인" id="dubIdCheck"/>
          </td>
        </tr>
        <tr>
          <td>비밀번호</td>
          <td><input type="password" name="passwd" id="pwd1" /></td>
        </tr>
        <tr>
          <td>비밀번호확인</td>
          <td><input type="password" id="pwd2"/></td>
        </tr>
        <tr>
          <td>이름</td>
          <td><input type="text" name="username" /></td>
        </tr>
        <tr>
          <td>이메일</td>
          <td><input type="text" name="email" /></td>
        </tr>
        <tr>
          <td>포인트</td>
          <td>1000</td>
        </tr>
        <tr>
          <td>가입일</td>
          <td id = "regdate" ></td>
        </tr>
        <tr>
          <td colspan="2">
             <input type="submit" value="등록" />
          </td>          
        </tr>
    
      </table>  
    </form>
  </main>
  <script>
   // 날짜를 조회 출력-페이지 시작후
   const regdateEl = document.querySelector('#regdate')
   regdateEl.innerHTML = (new Date()).toLocaleString();
   // 비밀번호가 일치해야 db에 저장가능 - 등록버튼 눌렀을때
   
   const formEl = document.querySelector('form')
   formEl.addEventListener('submit', function(e){
	   const pwd1El = document.querySelector('#pwd1')
	   const pwd2El = document.querySelector('#pwd2')
	   if(pwd1El.value.trim()) == pwd2El.value.trim()){
	     e.preventDefault()
	     alert('비밀번호가 일치하지 않습니다.')
   }
	   
   })
  </script>
</body>
</html>







