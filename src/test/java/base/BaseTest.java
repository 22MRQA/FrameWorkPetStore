package base;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;
import static io.restassured.RestAssured.get;
import static org.awaitility.Awaitility.await;

public class BaseTest {

    @BeforeClass
    public void setUp(){
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

    }

    protected void waitForUserToBeAvailable(String username){
        await()
                .atMost(10, TimeUnit.SECONDS)
                .pollInterval(1, TimeUnit.SECONDS)
                .until(() ->
                        get("/user/" +username).getStatusCode() == 200
                );
    }

}
