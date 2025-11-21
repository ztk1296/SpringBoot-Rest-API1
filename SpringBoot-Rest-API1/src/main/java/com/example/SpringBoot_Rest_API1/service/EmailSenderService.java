// package com.example.SpringBoot_Rest_API1.service;

// import com.example.SpringBoot_Rest_API1.model.OrderRequest;
// import com.example.SpringBoot_Rest_API1.model.OrderItem;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.mail.SimpleMailMessage;
// import org.springframework.mail.javamail.JavaMailSender;
// import org.springframework.stereotype.Service;


// @Service
// public class EmailSenderService {

//     @Autowired
//     private JavaMailSender mailSender;

//     public void sendOrderConfirmation(OrderRequest order) {

//         String toEmail = order.getCustomer().getEmail();
//         String subject = "Your Order Confirmation - Z Enterprise";
//         String body = buildEmailBody(order);

//         SimpleMailMessage message = new SimpleMailMessage();
//         message.setTo(toEmail);
//         message.setSubject(subject);
//         message.setText(body);

//         mailSender.send(message);
//     }

//     private String buildEmailBody(OrderRequest order) {

//         StringBuilder itemsList = new StringBuilder();
//         for (OrderItem item : order.getItems()) {
//             itemsList.append("- ").append(item.getItemName()).append("\n");
//         }

//         return "Hello " + order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName() + ",\n\n" +
//                 "Thanks for your purchase with Z Enterprise. We have received your order and will email you shortly with your tracking number. " +
//                 "Your order number is #" + order.getOrderNumber() + ".\n\n" +

//                 "Items Purchased:\n" +
//                 itemsList.toString() + "\n" +

//                 "Discounts: $" + order.getDiscounts() + "\n" +
//                 "Subtotal: $" + order.getSubtotal() + "\n" +
//                 "Shipping: $" + order.getShipping() + "\n" +
//                 "Tax: $" + order.getTax() + "\n" +
//                 "Total: $" + order.getTotal() + "\n\n" +

//                 "Order Information:\n" +
//                 "Order Number: " + order.getOrderNumber() + "\n" +
//                 "Billing Details: " +
//                 order.getCustomer().getBillingAddress().getAddressLine1() + ", " +
//                 order.getCustomer().getBillingAddress().getCity() + ", " +
//                 order.getCustomer().getBillingAddress().getState() + " " +
//                 order.getCustomer().getBillingAddress().getZip() + "\n" +

//                 "Order Date: " + order.getOrderDate() + "\n" +
//                 "Delivery Address: " +
//                 order.getCustomer().getDeliveryAddress().getAddressLine1() + ", " +
//                 order.getCustomer().getDeliveryAddress().getCity() + ", " +
//                 order.getCustomer().getDeliveryAddress().getState() + " " +
//                 order.getCustomer().getDeliveryAddress().getZip() + "\n\n" +

//                 "Have questions?\n" +
//                 "Contact Us: www.google.com\n";
//     }
// }
