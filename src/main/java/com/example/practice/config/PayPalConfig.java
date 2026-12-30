//package com.example.practice.config;
//import com.paypal.base.rest.APIContext;
//import com.paypal.base.rest.OAuthTokenCredential;
//import com.paypal.base.rest.PayPalRESTException;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.beans.factory.annotation.Value;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Configuration
//public class PayPalConfig {


    
//    @Value("${paypal.mode}")
//	public String mode="sandbox";

//    @Bean
//    public Map<String, String> paypalSdkConfig() {
//        Map<String, String> configMap = new HashMap<>();
//        configMap.put("mode", "sandbox"); // or "live" for production
//        return configMap;
//    }
//
//    @Bean
//    public OAuthTokenCredential oAuthTokenCredential() {
//        return new OAuthTokenCredential(clientId, clientSecret);
//    }

//    @Bean
//    public APIContext apiContext() {
//        return new APIContext(clientId, clientSecret, "sandbox");
//    }
//}

package com.example.practice.config;

import com.paypal.core.PayPalEnvironment;
import com.paypal.core.PayPalHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PayPalConfig {

//    @Value("${paypal.client.id}")
    private String clientId="your paypal ID";

//    @Value("${paypal.client.secret}")
    private String clientSecret="your paypal secret";

    @Bean
    public PayPalHttpClient payPalClient() {
        PayPalEnvironment environment = new PayPalEnvironment.Sandbox(clientId, clientSecret);
        return new PayPalHttpClient(environment);
    }
}


