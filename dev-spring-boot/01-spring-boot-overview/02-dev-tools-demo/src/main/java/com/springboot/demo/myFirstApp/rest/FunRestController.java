package com.springboot.demo.myFirstApp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    //inject properties
    @Value("${coach.name}")
    private String coachName;

    @Value("${team.name}")
    private String teamName;

    //expose "/" that return "Hello world"
    @GetMapping("/")
    public String sayHello () {
        return  "Hello World";
    }

    //expose a new endpoint for 'workout'
    @GetMapping("/workout")
    public String getWorkout(){
        return  "Run a hard!";
    }

    //expose a new endpoint for 'team info'
    @GetMapping("/teaminfo")
    public String getTeamInfo(){
        return  "Coach: " + coachName + ", Team: " + teamName;
    }

}
