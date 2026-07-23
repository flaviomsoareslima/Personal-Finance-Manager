package pt.flaviolima.manager.finance.controllers.transfers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import pt.flaviolima.manager.finance.controllers.transfers.request.CreateTransferRequest;
import pt.flaviolima.manager.finance.controllers.transfers.response.CreateTransferResponse;
import pt.flaviolima.manager.finance.model.UserModel;
import pt.flaviolima.manager.finance.service.transfers.TransferResult;
import pt.flaviolima.manager.finance.service.transfers.TransfersService;

@Controller
@RequestMapping("/transfers")
public class TransfersController {

    private final TransfersService transfersService;

    public TransfersController(TransfersService transfersService) {
        this.transfersService = transfersService;
    }

    @PostMapping
    public ResponseEntity<CreateTransferResponse> createTransfer(
            @Valid @RequestBody CreateTransferRequest request,
            Authentication authentication
    ) {
        UserModel user = (UserModel) authentication.getPrincipal();
        TransferResult result = transfersService.transfer(
                user,
                request.getSourceAccountId(),
                request.getDestinationAccountId(),
                request.getAmountCents()
        );

        CreateTransferResponse response = new CreateTransferResponse(
                result.sourceAccountId(),
                result.destinationAccountId(),
                result.amountCents(),
                result.sourceBalanceCents(),
                result.destinationBalanceCents()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
