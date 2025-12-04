package com.example.frontserver.web;


import com.example.frontserver.grpc.AddRequest;
import com.example.frontserver.grpc.AddResponse;
import com.example.frontserver.grpc.CalculatorGrpc;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalcController {

    private final CalculatorGrpc.CalculatorBlockingStub stub;

    public CalcController(CalculatorGrpc.CalculatorBlockingStub stub) {
        this.stub = stub;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("a", null);
        model.addAttribute("b", null);
        model.addAttribute("result", null);
        return "index";
    }

    @PostMapping("/add")
    public String add(
            @RequestParam int a,
            @RequestParam int b,
            Model model
    ) {
        AddRequest request = AddRequest.newBuilder()
                .setA(a)
                .setB(b)
                .build();

        AddResponse response = stub.add(request);

        model.addAttribute("a", a);
        model.addAttribute("b", b);
        model.addAttribute("result", response.getResult());

        return "index";
    }
}
