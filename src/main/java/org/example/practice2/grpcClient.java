package org.example.practice2;

import GRPC.*;
import io.grpc.*;
public class grpcClient {
    public static void main(String[] args){
        String host = "36.50.135.242";
        int port = 2240;
        String qCode = "XBKQoXip";
        String studentCode = "B22DCCN301";

        ManagedChannel channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
        JudgeServiceGrpc.JudgeServiceBlockingStub stub = JudgeServiceGrpc.newBlockingStub(channel);
        JudgeRequest request = JudgeRequest.newBuilder()
                                .setQuestionAlias(qCode)
                                .setStudentCode(studentCode)
                                .build();

        JudgeResponse response = stub.request(request);

        String requestId = response.getRequestId();
        String data = response.getData();
        String[] arr = data.split(",");
        int sum = 0;

        for (String num : arr) {
            sum += Integer.parseInt(num);
        }
        SubmitRequest submit = SubmitRequest.newBuilder().setQuestionAlias(qCode).setStudentCode(studentCode).setAnswer(String.valueOf(sum)).setRequestId(requestId).build();
        SubmitResponse response1 = stub.submit(submit);
        System.out.println(response1);
    }
}
