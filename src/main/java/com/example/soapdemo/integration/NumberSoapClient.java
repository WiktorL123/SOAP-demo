package com.example.soapdemo.integration;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;
import com.example.demo.wsdl.NumberToWordsResponse;
import com.example.demo.wsdl.NumberToWords;

import java.math.BigInteger;

@Component
@RequiredArgsConstructor
public class NumberSoapClient {
    //wsztyrzykujemy tutaj skongigurowanego w configu Beana do komunkacji
    private final WebServiceTemplate template;

    public String numberToWords(long number) {
        //uzywamy gotowych klas do utworzenia reqesta
        //te klasy wiedza jak stworzyc request i co ma w nich byc, my ich tylko tutaj uzywamy
        NumberToWords request = new NumberToWords();
        request.setUbiNum(BigInteger.valueOf(number));
        //to samo z odpowiedzia
        NumberToWordsResponse response = (NumberToWordsResponse) template.marshalSendAndReceive(request);
        return response.getNumberToWordsResult();
    }


}

