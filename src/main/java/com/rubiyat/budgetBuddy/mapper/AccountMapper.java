package com.rubiyat.budgetBuddy.mapper;

import com.rubiyat.budgetBuddy.dto.request.AccountRequest;
import com.rubiyat.budgetBuddy.dto.response.AccountResponse;
import com.rubiyat.budgetBuddy.entity.Account;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper {

    @Mapping(target = "userId", source = "user.id")
    AccountResponse toResponse(Account account);

    List<AccountResponse> toResponseList(List<Account> accounts);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "transactions", ignore = true)
    Account toEntity(AccountRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    void updateEntityFromRequest(AccountRequest request, @MappingTarget Account account);
}
