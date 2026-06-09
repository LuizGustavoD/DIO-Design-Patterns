package com.design.facade;

import java.util.List;

import com.design.facade.mokingDTO.request.MockingAPIFacadeDTO;
import com.design.facade.mokingDTO.response.API1AnswerDTO;
import com.design.facade.mokingDTO.response.API2AnswerDTO;
import com.design.facade.mokingDTO.response.MockingAPIDTO;

public class MokingAPI1 {
  
  public MockingAPIDTO callAPI1(MockingAPIFacadeDTO dto) {
    API1AnswerDTO api1Answer = new API1AnswerDTO(200, "API 1 Answer");
    API2AnswerDTO api2Answer = new API2AnswerDTO(200, List.of("API 2 Answer 1", "API 2 Answer 2"));

    return new MockingAPIDTO(
      dto.id(),
      dto.quantityCalls(),
      api1Answer,
      api2Answer
    );
  }
}
