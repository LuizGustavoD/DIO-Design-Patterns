package com.design.facade.mokingDTO.response;

public record MockingAPIDTO(
  String id,
  int quantityCalls,
  API1AnswerDTO api1Answer,
  API2AnswerDTO api2Answer
) {
}
