package com.webmagica;
import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)

public @interface WebMagicaService{
	public String path();
}