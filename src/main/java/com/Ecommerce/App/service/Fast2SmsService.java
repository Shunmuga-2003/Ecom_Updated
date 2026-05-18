//package com.Ecommerce.App.service;
//
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.*;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//@Service
//@Slf4j
//public class Fast2SmsService {
//
//    @Value("${fast2sms.api-key}")
//    private String apiKey;
//
//    private final RestTemplate restTemplate
//            = new RestTemplate();
//
//    public boolean sendOtp(String phone, String otp) {
//        try {
//            // remove +91 or + from phone number
//            String phoneNumber = phone
//                    .replace("+91", "")
//                    .replace("+", "")
//                    .trim();
//
//            // Fast2SMS OTP API URL
//            String url = "https://www.fast2sms.com" +
//                    "/dev/bulkV2" +
//                    "?authorization=" + apiKey +
//                    "&route=otp" +
//                    "&variables_values=" + otp +
//                    "&flash=0" +
//                    "&numbers="  + phoneNumber;
//
//            // set headers
//            HttpHeaders headers = new HttpHeaders();
//            headers.set("cache-control", "no-cache");
//            headers.setContentType(
//                    MediaType.APPLICATION_JSON);
//
//            HttpEntity<String> entity =
//                    new HttpEntity<>(headers);
//
//            // make API call
//            ResponseEntity<String> response =
//                    restTemplate.exchange(
//                            url,
//                            HttpMethod.GET,
//                            entity,
//                            String.class
//                    );
//
//            log.info("Fast2SMS response: {}",
//                    response.getBody());
//            log.info("SMS sent to {}", phoneNumber);
//
//            return response.getStatusCode()
//                    == HttpStatus.OK;
//
//        } catch (Exception e) {
//            log.error("Fast2SMS error: {}",
//                    e.getMessage());
//            return false;
//        }
//    }
//}
