package com.webmagica;
import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
public class WebMagica extends HttpServlet
{
public void processRequest(HttpServletRequest request,HttpServletResponse response)
{
String requestPath=request.getPathInfo();
System.out.println("Request arrvied : "+requestPath);
ServletContext servletContext=getServletContext(); 
Map<String,WebMagicaServiceMapping> webMagicaServices; 
webMagicaServices=(Map<String,WebMagicaServiceMapping>)servletContext.getAttribute("webMagicaServices");
if(webMagicaServices==null)
{
System.out.println("Severe Issue : WebServices Lookup Failed, Context Listener Not Initialized");
try
{
response.sendError(HttpServletResponse.SC_NOT_FOUND);
}catch(IOException ioException)
{
}
}
System.out.println("Now looking for : "+requestPath);
}
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
processRequest(request,response);
}
}