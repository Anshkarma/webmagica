package com.webmagica;
import jakarta.servlet.*;
import java.lang.reflect.*;
import java.io.*;
import java.util.*; 

public class WebMagicaContextListener implements ServletContextListener
{
public void contextInitialized(ServletContextEvent servletContextEvent)
{
ServletContext servletContext=servletContextEvent.getServletContext();
String folderToScan=servletContext.getRealPath("."); 
folderToScan+=(File.separator+"WEB-INF"+File.separator+"classes"); 
Map<String,WebMagicaServiceMapping> webMagicaServicesMap; webMagicaServicesMap=WebMagicaServiceFinder.getWebMagicaServiceMappings(folderToScan); 

/*
for(Map.Entry<String,WebMagicaServiceMapping> entry:webMagicaServicesMap.entrySet())
{
System.out.println("Key : "+entry.getKey()); 
System.out.println("Value is of type : "+entry.getValue().getClass().getName());
}
*/ 
servletContext.setAttribute("webMagicaServices",webMagicaServicesMap);
}
public void contextDestroyed(ServletContextEvent servletContextEvent)
{
// do nothing
}
}