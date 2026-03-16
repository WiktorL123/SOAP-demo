package com.example.soapdemo.service;

import com.example.soapdemo.integration.NumberSoapClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SoapDemoService {
    //uzywamy klienta ktory gada z endpointem
    private final NumberSoapClient soapClient;
    //logika bizesowa nie pozwalajaca na liczby mniejsze od 0
   public String convertNumber(long number) {
        if ( number < 0 ) {
            throw new IllegalArgumentException("number must be greater than zero");
        }
        //zwracamy to co zwraca endpoint czyli stringa
        return soapClient.numberToWords(number);
    }
}
