package com.example.addservice.grpc;

import com.example.addservice.calculator.AddRequest;
import com.example.addservice.calculator.AddResponse;
import com.example.addservice.calculator.CalculatorGrpc;
import org.springframework.grpc.server.service.GrpcService; // spring-grpc 기준이라면 이쪽 어노테이션 사용

// spring-grpc 공식에서는 org.springframework.grpc.server.service.GrpcService 사용
@GrpcService
public class AddGrpcService extends CalculatorGrpc.CalculatorImplBase {

    @Override
    public void add(AddRequest request,
                    io.grpc.stub.StreamObserver<AddResponse> responseObserver) {

        int a = request.getA();
        int b = request.getB();
        int sum = a + b;

        System.out.printf("Received gRPC Add request: a=%d, b=%d, sum=%d%n", a, b, sum);

        AddResponse response = AddResponse.newBuilder()
                .setResult(sum)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
