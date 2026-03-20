package com.example.paymentbarber.service.payment;

import com.example.paymentbarber.dto.PaymentRequest;
import com.example.paymentbarber.dto.PaymentResponse;
import com.example.paymentbarber.entity.Payments;
import com.example.paymentbarber.repository.PaymentsRepository;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;
import com.stripe.model.PaymentIntent;
import com.stripe.net.Webhook;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentsService {

    private final PaymentsRepository paymentsRepository;
    private final LoadPayment loadPayment;

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @Value("${stripe.webhook.secret}")
    private String endpointSecret;

    private static final Logger logger = LoggerFactory.getLogger(PaymentsService.class);

    public PaymentResponse createPaymentIntent(PaymentRequest request) throws StripeException {
        Stripe.apiKey = stripeApiKey;

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(request.getAmount())
                .setCurrency(request.getCurrency())
                .setAutomaticPaymentMethods(
                        PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                .setEnabled(true)
                                .setAllowRedirects(PaymentIntentCreateParams.AutomaticPaymentMethods.AllowRedirects.NEVER)
                                .build()
                )
                .build();

        PaymentIntent intent = PaymentIntent.create(params);

        Payments payment = Payments
                .builder()
                .name(request.getName())
                .description(request.getDescription())
                .stripeID(intent.getId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status("PENDING")
                .payment_method("card")
                .build();

        paymentsRepository.save(payment);

        logger.info("Payment created: " + payment);
        return new PaymentResponse(intent.getClientSecret(), intent.getStatus());
    }

    public void processWebhook(String payload, String sigHeader) {
        try {
            Event event = Webhook.constructEvent(payload, sigHeader, endpointSecret);

            if ("payment_intent.succeeded".equals(event.getType())) {
                String jsonObject = event.getDataObjectDeserializer().getRawJson();
                PaymentIntent paymentIntent = com.stripe.net.ApiResource.GSON.fromJson(jsonObject, PaymentIntent.class);

                Payments payments = loadPayment.loadPayment(paymentIntent.getId());
                payments.setStatus("PAID");

                if (paymentIntent != null) {
                    System.out.println("ID: " + paymentIntent.getId());
                    System.out.println("Valor: " + paymentIntent.getAmount());
                    System.out.println("Status: " + paymentIntent.getStatus());
                    paymentsRepository.save(payments);
                    logger.info("Payment updated" + payments);

                } else {
                    System.out.println("Erro: Não foi possível converter o JSON.");
                }
            }

        } catch (Exception e) {
            System.err.println("Erro no Webhook: " + e.getMessage()); e.printStackTrace();
        }
    }


}
