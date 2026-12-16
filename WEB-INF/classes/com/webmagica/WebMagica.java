
package com.webmagica;
import java.lang.reflect.*;
import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class WebMagica extends HttpServlet
{
public void processRequest(HttpServletRequest request,HttpServletResponse response)
{
String requestPath=request.getPathInfo();
System.out.println("Request arrived : "+requestPath);
ServletContext servletContext=getServletContext(); Map<String,WebMagicaServiceMapping> webMagicaServices; webMagicaServices=(Map<String,WebMagicaServiceMapping>)servletContext.getAttribute("webMagicaServices");
if(webMagicaServices==null)
{
System.out.println("Severe Issue : WebServices Lookup Failed, Context Listener Not Initialized");
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,"WebMagica not configured");
return;
}catch(IOException ioException)
{
}
}
WebMagicaServiceMapping wrapper;
System.out.println("Now looking for : "+requestPath);
wrapper=webMagicaServices.get(requestPath);
if(wrapper==null)
{
try
{
response.sendError(HttpServletResponse.SC_NOT_FOUND);
return;
}catch(IOException ioException)
{
}
}
String methodPath=requestPath.substring(wrapper.pathLength); System.out.println("Now looking for : "+methodPath); Method method=wrapper.webMagicaServiceMap.get(methodPath);
if(method==null)
{
try
{
System.out.println("inside mehtod==null");
response.sendError(HttpServletResponse.SC_NOT_FOUND);
return;
}catch(IOException ioException)
{
}
}
System.out.println("above Object populted");
Object obj=wrapper.serviceObject;
try
{
if(obj==null)
{
System.out.println("inside object==null");
obj=wrapper.serviceClass.newInstance(); if(wrapper.serviceClass.isAnnotationPresent(CacheIt.class))
{
wrapper.serviceObject=obj;
}
}
}catch(Throwable throwable)
{
try
{
System.out.println("inside throwable");
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,throwable.getMessage());
return;
}catch(IOException ioException)
{
}
}
// extract arguments from request, based on RequestParam
Object arguments[];
Parameter parameters[]=method.getParameters();
arguments=new Object[parameters.length];
RequestParam requestParam;
Class requestParamClass=RequestParam.class;
int idx=0;
for(Parameter parameter:parameters)
{
requestParam=(RequestParam)parameter.getAnnotation(requestParamClass);
if(requestParam==null)
{
/*
check if is primitive (wrapper or not wrapper)
    if numeric (integer) 0
    if real (double/float) 0.0 or 0.0f
    if boolean false
    if char (char)0
// else if String ""
// else null
// arguments[idx]=
*/
}
else
{
arguments[idx]=Double.parseDouble(request.getParameter(requestParam.value()));
}
idx++;
}
Object result=null;
try
{
if(arguments.length>0) result=method.invoke(obj,arguments);
else result=method.invoke(obj);
System.out.println(result);
}catch(Throwable throwable)
{
try
{
System.out.println("inside dusra thorwable");
throwable.printStackTrace();
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,throwable.getMessage());
return;
}catch(IOException ioException)
{
System.out.println("insideioexception");
}
}
// call method
Class returnTypeOfMethod=method.getReturnType();
// send response if(returnTypeOfMethod.equals(Void.class) || returnTypeOfMethod.equals(void.class))
{
response.setStatus(HttpServletResponse.SC_OK);
return;
}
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
