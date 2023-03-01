package transactions;

import io.spring.guides.transactions.CreditCardDetails;
import io.spring.guides.transactions.TransactionRequest;
import io.spring.guides.transactions.TransactionResponse;
import io.spring.guides.transactions.TransactionsStatus;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.Random;


@Endpoint
public class TransactionEndPoint {
    private static final String NAMESPACE_URI = "http://spring.io/guides/transactions";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "transactionRequest")
    @ResponsePayload
    public TransactionResponse processTransaction(@RequestPayload TransactionRequest transactionRequest){
        CreditCardDetails creditCardDetails = transactionRequest.getCreditCardDetails();
        String builder = "Card Name : " + creditCardDetails.getName() + '\n' +
                "Card NUmber : " + creditCardDetails.getNumber() + "\n" +
                "Expiration Date : " + creditCardDetails.getExpirationDate();
        System.out.println(builder);
        Random random = new Random();
        int chance = random.nextInt(1,11);
        TransactionResponse response = new TransactionResponse();
        if(chance == 1){
            response.setTransactionStatus(TransactionsStatus.NO);
        } else{
            response.setTransactionStatus(TransactionsStatus.YES);
        }
        return response;
    }
}
