package com.pm.patientservice.grpc;


import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class BillingServiceGrpcClient {

    private static final String serverAddress = "billing";
    private static final int serverPort = 9090;

    @GrpcClient("billing")
    private BillingServiceGrpc.BillingServiceBlockingStub stub;

    public BillingServiceGrpcClient() {

        ManagedChannel channel = ManagedChannelBuilder.forAddress(serverAddress, serverPort)
                .usePlaintext()
                .build();

        stub = BillingServiceGrpc.newBlockingStub(channel);
    }



    public BillingResponse createAccount(){
        System.out.println("we are here 2");
        BillingRequest request = BillingRequest.newBuilder()
                .setEmail("bmk@gmail.com")
                .setName("Ahmed")
                .setPatientId("123")
                .build();
        System.out.println("we are here 3");
        return stub.createBillingAccount(request);
    }

}
