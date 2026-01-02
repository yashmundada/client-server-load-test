package org.example.centralserver.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/server")
public class TransactionController {

    @PostMapping(
            value = "/process",
            consumes = MediaType.APPLICATION_XML_VALUE
    )
    public String process(@RequestBody String xml) {

        System.out.println("Processing transaction:");
        System.out.println(xml);

        return "RECEIVED";
    }
}
