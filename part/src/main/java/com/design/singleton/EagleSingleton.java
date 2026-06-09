package com.design.singleton;

/*
Nessa implementação, a instância do Singleton é criada no momento em que a classe é carregada pela JVM. Isso garante que a instância seja criada de forma segura em ambientes multi-thread, pois a JVM garante que a classe seja carregada apenas uma vez. Além disso, o construtor privado impede que outras classes criem instâncias diretamente, mantendo a integridade do padrão Singleton.
*/


public class EagleSingleton {
  private static final EagleSingleton INSTANCE = new EagleSingleton();
  
  private EagleSingleton() {

  }

  public static EagleSingleton getInstance() {
    return INSTANCE;
  }
}
