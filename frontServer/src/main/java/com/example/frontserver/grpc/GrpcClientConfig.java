package com.example.frontserver.grpc;

import com.example.frontserver.grpc.CalculatorGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcClientConfig implements DisposableBean {

    @Value("${calc.grpc.host:localhost}")
    private String host;

    @Value("${calc.grpc.port:50051}")
    private int port;

    private ManagedChannel channel;

    @Bean
    public CalculatorGrpc.CalculatorBlockingStub calculatorStub() {
        this.channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext() // TLS 없이
                .build();

        return CalculatorGrpc.newBlockingStub(channel);
    }

    @Override
    public void destroy() {
        if (channel != null) {
            channel.shutdown();
        }
    }
}