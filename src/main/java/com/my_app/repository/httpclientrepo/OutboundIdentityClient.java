package com.my_app.repository.httpclientrepo;

import com.my_app.dto.request.ExchangeTokenRequest;
import com.my_app.dto.response.ExchangeTokenResponse;
import feign.QueryMap;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name="outbound-identity", url="https://oauth2.googleapis.com")
public interface OutboundIdentityClient {

    @PostMapping(value="/token", produces = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    ExchangeTokenResponse exchangeToken(@QueryMap ExchangeTokenRequest exchangeTokenRequest);

}
