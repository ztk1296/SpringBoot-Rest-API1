package com.example.SpringBoot_Rest_API1.controller;

import com.example.SpringBoot_Rest_API1.model.OrderRequest;
// import com.example.SpringBoot_Rest_API1.service.EmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    // @Autowired
    // private EmailSenderService emailSenderService;

    @PostMapping("/send-order-confirmation")
    public String sendOrderEmail(@RequestBody OrderRequest orderRequest) {
        // emailSenderService.sendOrderConfirmation(orderRequest);
        return "Email sent successfully!";
    }
}
