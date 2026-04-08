package com.varun.backEnd.Controller;

import com.varun.backEnd.dto.UserDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestHandler;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/varun/users")
public class UserController {

    @GetMapping("/{userId}/posts/{postId}")
    public ResponseEntity<String> searchUserPostWithMultipleVariablePath(@PathVariable Long userId, @PathVariable Long postId){
        String response;
        response = "Fetched the post " + postId + " of user " + userId;
        return ResponseEntity.ok(response);
    }
    // We can also add many api's to the same method and we can also define some path variables as optional
    // Spring only copy the data if the place holder in the api and the var name in params are same
    // To overcome that we can pass the name to var

    @GetMapping({"/{userId}/orders","/varun/users/{userId}/orders/{orderId}"})
    public String SearchUserOrdersWithMultipleVariablePath(@PathVariable(name = "userId") Long userId,
                                                           @PathVariable(required = false) Long orderId){
        String response;
        if(orderId == null){
            response = "Fetched all the orders of the user " + userId;
        }else{
            response = "Fetched the order " + orderId + " of user " + userId;
        }
        return response;
    }

    // We can also use the collections to pass the params just like below
    @GetMapping({"/{userId}/address","/{userId}/address/{addressId}"})
    public String SearchUserAddressWithMultipleVariablePath(@PathVariable Map<String,String> params){
        String userId = params.get("userId");
        String addressId = params.get("addressId");
        String response;

        if(addressId == null){
            response = "Fetching all user " + userId +" addresses";
        }
        else{
            response = "Fetching address " + addressId + " of user " + userId;
        }
        return response;
    }

    @GetMapping("/search")
    public String searchUsersWithQueryParams(@RequestParam String name, @RequestParam Integer age){
        return "Fetched user with Query params name: " + name + " and age: " + age;
    }

    @GetMapping("/search/optional")
    public String searchUsersWithOptionalQueryParams(@RequestParam(required = false) String name,
                                                     @RequestParam Integer age){
        return "Fetched user with Query params name: " + name + " and age: " + age;
    }

    @GetMapping("/search/defaultValue")
    public String searchUsersWithQueryParamsAndDefaultValues(@RequestParam(defaultValue = "Guest") String name,
                                                             @RequestParam Integer age){
        return "Fetched user with Query params name: " + name + " and age: " + age;
    }

    @GetMapping("/search/usingMap")
    public String searchUsersWithQueryParamsUsingMap(@RequestParam Map<String,Integer> requestParams){
        return "Fetched user with Query params name: " + requestParams.get("name") + " and age: " + requestParams.get("age");
    }

    @GetMapping("/headers")
    public String fetchingRequestHeader(@RequestHeader(name = "User-Agent") String userAgent,
                                        @RequestHeader(name = "User-Location", required = false, defaultValue = "Home") String userLocation){
        return "Received" + userAgent + " " + userLocation;
    }

    @GetMapping("/headers/map")
    public String fetchingRequestHeaderWithMap(@RequestHeader Map<String, String> requestHeaders){
        return "Received" + " " + requestHeaders.get("User-Agent") + " " + requestHeaders.get("User-Location");
    }

    @GetMapping("/headers/httpHeaders")
    public String fetchingRequestHeaderWithHttpHeaders(@RequestHeader HttpHeaders requestHeaders){
        return "Received" + " " + requestHeaders.get("User-Agent") + " " + requestHeaders.get("User-Location");
    }

    @PostMapping
    public String addingUser(@RequestBody UserDto userDto){
        return userDto.toString();
    }

    @PostMapping("request-entity")
    public ResponseEntity<String> createUserWithRequestEntity(RequestEntity<UserDto> requestEntity) {
        HttpHeaders httpHeaders = requestEntity.getHeaders();
        UserDto userDto = requestEntity.getBody();
        String queryParam = requestEntity.getUrl().getQuery();
        String pathVariables = requestEntity.getUrl().getPath();
        // return "Created User with the data: " + userDto.toString();
        assert userDto != null;
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("Custom-Header", "ExampleValue")
                .body("Created User with the data: " + userDto.toString());
    }

}
