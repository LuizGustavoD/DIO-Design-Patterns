package com.design.strategy;

public class Aluno {
  private Test test;

  public Aluno(Test test) {
    this.test = test;
  }

  public void answerQuestion() {
    this.test.makeQuestion();
  }
}
