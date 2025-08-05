package com.teshbytes.accounts.controller;

import com.teshbytes.accounts.constants.AccountConstants;
import com.teshbytes.accounts.dto.CustomerDto;
import com.teshbytes.accounts.dto.ResponseDto;
import com.teshbytes.accounts.service.IAccountsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
@Tag(
        name = "CRUD APIs for Accounts in TeshBank",
        description = "CRUD APIs for Accounts to create, fetch, update and delete accounts Details"
)
public class AccountsController {

    private IAccountsService iAccountsService;

    @Operation(
            summary = "Create Customer account in TeshBank",
            description = "Rest API to create customer and account details in TeshBank"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status CREATED"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        iAccountsService.createAccount(customerDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountConstants.STATUS_201, AccountConstants.MESSAGE_201));
    }

    @Operation(
            summary = "Fetching Customer account in TeshBank",
            description = "Rest API to Fetch customer and account details in TeshBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status FETCHED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status INTERNAL_SERVER_ERROR"
            )
    }
    )
    @GetMapping("/fetchCustomer")
    public ResponseEntity<CustomerDto> fetchCustomer(@RequestParam
                                                     @Pattern(regexp = "($|[0-9]{10})", message = "Mobile number should be in 10 digits numeric value")
                                                     String mobileNumber) {
        CustomerDto customerDto = iAccountsService.fetchCustomer(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

    @Operation(
            summary = "Updating Customer account in TeshBank",
            description = "Rest API to update customer and account details in TeshBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status UPDATED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status INTERNAL_SERVER_ERROR"
            )
    }
    )
    @PutMapping("/updateCustomerAccount")
    public ResponseEntity<ResponseDto> updateCustomerAccount(@Valid @RequestBody CustomerDto customerDto) {
        boolean isUpdated = iAccountsService.updateCustomerAccount(customerDto);
        if (isUpdated) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(AccountConstants.STATUS_200, AccountConstants.MESSAGE_200));
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(AccountConstants.STATUS_500, AccountConstants.MESSAGE_500));
        }
    }


    @Operation(
            summary = "Deleting Customer account in TeshBank",
            description = "Rest API to Delete customer and account details in TeshBank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status DELETED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status INTERNAL_SERVER_ERROR"
            )
    }
    )
    @DeleteMapping("/deleteCustomerAccount")
    public ResponseEntity<ResponseDto> deleteCustomerAccount(@RequestParam
                                                             @Pattern(regexp = "($|[0-9]{10})", message = "Mobile number should be in 10 digits numeric value")
                                                             String mobileNumber) {
        boolean isDeleted = iAccountsService.deleteCustomerAccount(mobileNumber);
        if (isDeleted) {
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(AccountConstants.STATUS_200, AccountConstants.MESSAGE_200));
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDto(AccountConstants.STATUS_500, AccountConstants.MESSAGE_500));
        }
    }
}
