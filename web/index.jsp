<%@page import="util.Escape"%>
<%@page import="org.apache.tomcat.jakartaee.commons.lang3.StringEscapeUtils"%>
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<%
String a = StringEscapeUtils.escapeHtml4("a");
String b = Escape.escape(StringEscapeUtils.escapeHtml4("b"));
String c = Escape.escape("c");
%>