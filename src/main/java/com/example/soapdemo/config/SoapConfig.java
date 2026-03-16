package com.example.soapdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;

@Configuration
public class SoapConfig {
    //Tworzymy specjalna klase ktora tlumaczy java <=> XML
        @Bean
        public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        //ustawiamy sciezke na miejsce w /target gdzie utworzyly sie klasy
        marshaller.setContextPath("com.example.demo.wsdl");
        return marshaller;
    }
        //konfigurujemy web service template czyli klase ktora zajmuje wysyla zadania i tlumaczu
        //dajemy jej marshallera i unmarshallera  (to co stworzylismy wyzej by mogl tlumaczyc)
        @Bean
        public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller) {
            WebServiceTemplate template = new WebServiceTemplate();
            template.setMarshaller(marshaller);
            template.setUnmarshaller(marshaller);
            //ten konkretny endpoint to konwersha liczb na slowa (np 9 - nine)
            //dodanie odpowiedniego pluginu pod konkretny endpoint pozwoli wygenrowac klasy pomocnicze
            template.setDefaultUri("https://www.dataaccess.com/webservicesserver/NumberConversion.wso");
            return template;
        }

}
