package com.design.singleton;

/*
A idéia é ter uma verificação se existe uma instância alocada na memória, se sim utiliza ela, caso não realiza a construção da mesma pelo contrutor privado. O problema é que em um ambiente multi-thread, pode ocorrer de ter mais de uma thread verificando a existência da instância ao mesmo tempo, e ambas podem acabar criando uma nova instância, o que quebra o padrão Singleton.
*/

public class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {
    }

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}
