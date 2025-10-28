package com.patientdesk.grpc;

import org.springframework.stereotype.Service;
import billing.BillingServiceGrpc;

@Service
public class BillingServiceGrpcClient {
    // Implementation for gRPC client to communicate with Billing Service
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;
}
