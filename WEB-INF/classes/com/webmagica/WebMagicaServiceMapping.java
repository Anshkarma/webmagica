package com.webmagica;

import java.util.*;
import java.lang.reflect.*;
public class WebMagicaServiceMapping{

private Class serviceClass;
private Object serviceObject;
private boolean cacheIt;
private Map<String,Method> webMagicaServiceMap;
private int pathLength;

public WebMagicaServiceMapping()
{
this.serviceClass=null;
this.serviceObject=null;
this.cacheIt=false;
this.webMagicaServiceMap=null;
this.pathLength=0;
}

public void setServiceClass(java.lang.Class serviceClass)
{
this.serviceClass=serviceClass;
}
public java.lang.Class getServiceClass()
{
return this.serviceClass;
}

public void setServiceObject(java.lang.Object serviceObject)
{
this.serviceObject=serviceObject;
}
public java.lang.Object getServiceObject()
{
return this.serviceObject;
}

public void setCacheIt(boolean cacheIt)
{
this.cacheIt=cacheIt;
}
public boolean getCacheIt()
{
return this.cacheIt;
}

public void setWebMagicaServiceMap(java.util.Map webMagicaServiceMap)
{
this.webMagicaServiceMap=webMagicaServiceMap;
}
public java.util.Map getWebMagicaServiceMap()
{
return this.webMagicaServiceMap;
}

public void setPathLength(int pathLength)
{
this.pathLength=pathLength;
}
public int getPathLength()
{
return this.pathLength;
}

}