
/*
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class EmployeePojo {

    private String name;
    private int id;
    private long phone;
    private String mail;
    private String country;
}


✅ API Test / Main Class
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateEmployeeTest {

    public static void main(String[] args) throws Exception {

        // mandatory fields
        EmployeePojo mandatoryEmp = EmployeePojo.builder()
                .name("Umakant")
                .id(21)
                .phone(147896545336L)
                .build();

        // add optional fields using toBuilder()
        EmployeePojo finalEmp = mandatoryEmp.toBuilder()
                .mail("gyuscguscbs@gmail.com")
                .country("India")
                .build();

        // convert pojo to json
        ObjectMapper mapper = new ObjectMapper();
        String requestBody = mapper
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(finalEmp);

        // rest assured setup
        RestAssured.baseURI = "https://your-base-url.com";
        RestAssured.basePath = "/your-base-path";

        Response response =
                RestAssured.given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .post()
                .then()
                        .statusCode(201)
                        .extract()
                        .response();

        // extract value from response
        int empId = response.jsonPath().getInt("id");

        System.out.println("Employee ID : " + empId);
    }
}
*/
