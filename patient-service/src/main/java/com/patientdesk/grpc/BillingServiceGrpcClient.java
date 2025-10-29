package com.patientdesk.grpc;

import billing.BillingResponse;
import io.grpc.ManagedChannel;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import billing.BillingServiceGrpc;

@Service
public class BillingServiceGrpcClient {
    private final Logger log = org.slf4j.LoggerFactory.getLogger(BillingServiceGrpcClient.class);

    // Implementation for gRPC client to communicate with Billing Service
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;

    public BillingServiceGrpcClient(
            @Value("${billing.service.address:localhost}") String serverAddress,
            @Value("${billing.service.port:9001}") int serverPort
    ) {

        log.info("Initializing BillingServiceGrpcClient with server address: {} and port: {}", serverAddress, serverPort);

        ManagedChannel channel = io.grpc.ManagedChannelBuilder
                .forAddress(serverAddress, serverPort)
                .usePlaintext()
                .build();

        this.blockingStub = BillingServiceGrpc.newBlockingStub(channel);
    }

    public BillingResponse createBillingAccount(String patientId, String patientName, String email) {
        log.info("Creating billing account for patientId: {}, patientName: {}", patientId, patientName);

        billing.BillingRequest request = billing.BillingRequest.newBuilder()
                .setPatientId(patientId)
                .setName(patientName)
                .setEmail(email)
                .build();

        BillingResponse response = blockingStub.createBillingAccount(request);

        log.info("Received billing account creation response: {}", response);

        return response;
    }
}
