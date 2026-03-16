package com.example.soapdemo.controller;

import com.example.soapdemo.service.SoapDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SoapDemoController {
    //uzywamy service (troche na sile bo to na tyle tępy kod ze logiki biznesowej brak
    private final SoapDemoService service;

    @GetMapping("number/{number}" )
    public String getNumber(@PathVariable long number) {
        //podajemy liczbe np /9 dostajemy slowo czyli nine
        return "Your number as string is " + service.convertNumber(number);
    }
}
