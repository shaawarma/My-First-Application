package com.varun.backEnd.Controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shawarma/api/versions")
public class LegacyApiVersioning {
    @GetMapping({"","/","/v1"})
    public ResponseEntity<String> defaultVersion(){
        return ResponseEntity.ok("Response from default version i.e version 1");
    }
    @GetMapping("/v2")
    public ResponseEntity<String> apiVersioningUsingPathVariables(){
        return ResponseEntity.ok("Response from the version v2");
    }
    @GetMapping(params = "version=1")
    public ResponseEntity<String> apiVersioningV1UsingRequestParams(){
        return ResponseEntity.ok("Response from version v1 using request params");
    }
    @GetMapping(params = "version=2")
    public ResponseEntity<String> apiVersioningV2UsingRequestParams(){
        return ResponseEntity.ok("Response from version v2 using request params");
    }
    @GetMapping(headers = "X-API-VERSION=1")
    public ResponseEntity<String> apiVersioningV1UsingHeaders(){
        return ResponseEntity.ok("Response from version v1 using headers");
    }
    @GetMapping(headers = "X-API-VERSION=2")
    public ResponseEntity<String> apiVersioningV2UsingHeaders(){
        return ResponseEntity.ok("Response from version v2 using headers");
    }
    @GetMapping(produces = "application/vnd.shawarma.v1+json")
    public ResponseEntity<String> apiVersioningV1UsingMediaType(){
        return ResponseEntity.ok("Response from version v1 using Media type");
    }
    @GetMapping(produces = "application/vnd.shawarma.v2+json")
    public ResponseEntity<String> apiVersioningV2UsingMediaType(){
        return ResponseEntity.ok("Response from version v2 using Media types");
    }



}
