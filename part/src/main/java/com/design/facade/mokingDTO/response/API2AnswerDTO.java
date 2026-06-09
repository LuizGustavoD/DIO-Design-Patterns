package com.design.facade.mokingDTO.response;

import java.util.List;

public record API2AnswerDTO(
  int statusCode,
  List<String> body
) {
  
}
