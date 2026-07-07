package adv_java;

@RestController
public class Springbootex {

    @GetMapping("/hello")
    public String sayHello(){
        return "hello  world";
    }

}

//controller -> service -> repository -> model
// http://localhost:8080/hello -> url for testing using postman

//@SpringBootApplication -> Main Class
//@RestController -> REST API
//@Service -> Business Logic
//@Repository -> DB layer
//@Autowired -> inject dependency

//with the springboot you have built the Application -> monolotic
//microservice -> split the big application into small application
//ecommerce -> order, inventory, payment, shipment, invoice, user-service
// RestApi -> header-> barer token , @hasRole("user")
//springSecurity -> is a framework , interceptor, context, contextHolder, filter, filterChain
//first user will react to API gateway and here we will be auth