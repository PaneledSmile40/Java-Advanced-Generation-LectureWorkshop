package entities;

import java.util.Map;

//F è il tipo formale dell'oggetto restituito dalla fabbrica
//P i parametri che deve prendere in input per restituirmi l'oggetto creato
public interface IFactoryEntities { // IFactoryEntities<F,P>

    // Entity make(Map<String, String> map)
    // <T extends F> T make(Class<T> tipo, P...params);
    Entity make(Map<String, String> map);

    // alt + shift + o
}
