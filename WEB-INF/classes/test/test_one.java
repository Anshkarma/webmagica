/*
for testing use the following url's curl "http://localhost:8080/webmagica/magic/mymy/math/simple-calc/add?x=10.0&y=20.0" curl "http://localhost:8080/webmagica/magic/mymy/math/simple-calc/divide?x=10.0&y=2.0"
*/
package test;
import com.webmagica.*;
@CacheIt
@WebMagicaService(path="/mymy/math")
public class test_one
{
@Path("/simple-calc/add") public double add(@RequestParam("x") double a,@RequestParam("y") double b)
{
return a+b;
}
@Post
@Path("/simple-calc/divide") public double divide(@RequestParam("x") double a,@RequestParam("y") double b)
{
return a/b;
}
}