package com.design;

import com.design.facade.MokingAPI1;
import com.design.facade.mokingDTO.request.MockingAPIFacadeDTO;
import com.design.facade.mokingDTO.response.MockingAPIDTO;
import com.design.singleton.EagleSingleton;
import com.design.singleton.LazySingleton;
import com.design.strategy.Aluno;
import com.design.strategy.QuestionAMaker;
import com.design.strategy.QuestionBMaker;

public class Main {
    public static void main(String[] args) {
        testSingleton();
        testStrategy();
        testFacade();
    }

    private static void testSingleton() {
        System.out.println("=== Singleton Simulation ===");

        LazySingleton lazy1 = LazySingleton.getInstance();
        LazySingleton lazy2 = LazySingleton.getInstance();
        System.out.println("LazySingleton same instance: " + (lazy1 == lazy2));

        EagleSingleton eagle1 = EagleSingleton.getInstance();
        EagleSingleton eagle2 = EagleSingleton.getInstance();
        System.out.println("EagleSingleton same instance: " + (eagle1 == eagle2));
    }

    private static void testStrategy() {
        System.out.println("\n=== Strategy Simulation ===");

        Aluno alunoQuestionA = new Aluno(new QuestionAMaker());
        alunoQuestionA.answerQuestion();

        Aluno alunoQuestionB = new Aluno(new QuestionBMaker());
        alunoQuestionB.answerQuestion();
    }

    private static void testFacade() {
        System.out.println("\n=== Facade Simulation ===");

        MokingAPI1 mokingAPI1 = new MokingAPI1();
        MockingAPIFacadeDTO request = new MockingAPIFacadeDTO("request-001", 2);
        MockingAPIDTO response = mokingAPI1.callAPI1(request);

        System.out.println("Id: " + response.id());
        System.out.println("Quantity Calls: " + response.quantityCalls());
        System.out.println("API1 -> status: " + response.api1Answer().statusCode() + ", body: " + response.api1Answer().body());
        System.out.println("API2 -> status: " + response.api2Answer().statusCode() + ", body: " + response.api2Answer().body());
    }
}