package com.webmagica;

import java.lang.reflect.*;
import java.io.*;
import java.util.*;
import com.webmagica.*;

class WebMagicaServiceFinder
{
private static void _getWebMagicaServiceClasses(String folderToScan,List<Class> classes,String packageName)
{
File directory=new File(folderToScan);
if(directory.isDirectory()==false) return;
File [] entries=directory.listFiles(new FileFilter(){
public boolean accept(File f)
{
return f.isDirectory() || f.getName().endsWith(".class");
}
});
Class webMagicaService=WebMagicaService.class;
for(File entry:entries)
{
if(entry.isDirectory())
{
_getWebMagicaServiceClasses(entry.getAbsolutePath(),classes,packageName+entry.getName()+".");
}
else // entry represents a class file
{
try
{
Class c=Class.forName(packageName+entry.getName().substring(0,entry.getName().length()-6));
if(c.isAnnotationPresent(webMagicaService))
{
classes.add(c);
}
}catch(Throwable e)
{
//System.out.println(e);
}
}
}
}

public static void getClasses(String folderToScan,List<Class> classes)
{
_getWebMagicaServiceClasses(folderToScan,classes,"");
}

private static List<Class> getWebMagicaServiceClasses(String folderToScan)
{
List<Class> classes=new ArrayList<>();
getClasses(folderToScan,classes);
return classes;
}

public static Map<String,WebMagicaServiceMapping> getWebMagicaServiceMappings(String folderToScan)
{
Map<String,WebMagicaServiceMapping> map=new HashMap<>(); 
List<Class> classes=getWebMagicaServiceClasses(folderToScan);

if(classes.size()==0) return map;
 
WebMagicaServiceMapping webMagicaServiceMapping;
boolean cacheIt;
Class cacheItClass=CacheIt.class;
Map<String,Method> serviceMethodMappings;
String webMagicaServicePath;
Class webMagicaService=WebMagicaService.class;
Class pathClass=Path.class;
WebMagicaService webMagicaServiceAnnotation;
Path pathAnnotation;
Method methods[];
String pathOnMethod;

for(Class c:classes)
{
webMagicaServiceAnnotation=(WebMagicaService)c.getAnnotation(webMagicaService); 
webMagicaServicePath=webMagicaServiceAnnotation.path();
if(webMagicaServicePath.charAt(0)!='/')
{
System.out.println("Ignoring WebMagicaService"+c.getName());
System.out.println("path does not start with a /");
continue;
}
cacheIt=c.isAnnotationPresent(cacheItClass);
methods=c.getMethods();
serviceMethodMappings=new HashMap<>();
for(Method m:methods)
{
pathAnnotation=(Path)m.getAnnotation(pathClass);
if(pathAnnotation!=null)
{
pathOnMethod=pathAnnotation.value();
if(pathOnMethod.charAt(0)!='/')
{
System.out.println("Ignore method of WebMagicaService"+c.getName());
System.out.println("Method : "+m.getName());
System.out.println("path does not start with a /");
continue;
}
serviceMethodMappings.put(pathAnnotation.value(),m);
}
}
if(serviceMethodMappings.size()>0)
{
webMagicaServiceMapping=new WebMagicaServiceMapping(); 
webMagicaServiceMapping.setServiceClass(c);
webMagicaServiceMapping.setCacheIt(cacheIt); 
webMagicaServiceMapping.setWebMagicaServiceMap(serviceMethodMappings); 
webMagicaServiceMapping.setPathLength(webMagicaServicePath.length()); 
for(Map.Entry<String,Method> entry:serviceMethodMappings.entrySet())
{
map.put(webMagicaServicePath+entry.getKey(),webMagicaServiceMapping);
}
}
}
return map;
}
}