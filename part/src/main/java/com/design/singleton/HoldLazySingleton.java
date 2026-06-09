package com.design.singleton;

/*
Nessa implementação, a classe Holder é carregada apenas quando o método getInstance() é chamado pela primeira vez, garantindo que a instância seja criada de forma segura em ambientes multi-thread. Além disso, o construtor privado impede que outras classes criem instâncias diretamente, mantendo a integridade do padrão Singleton.
*/


public class HoldLazySingleton {

  private HoldLazySingleton() {
    Holder.INSTANCE.toString();
  }

  private static class Holder {
    private static final HoldLazySingleton INSTANCE = new HoldLazySingleton();
  }
}
