
package padroesdeprojeto.flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author gleisy
 */
public class BlocoFactory {
    //atributo do tipo map
    private static final Map<String, TipoBloco> blocos=new HashMap<>();
    
    public static TipoBloco getBloco(String nome, String textura, boolean solido){
        String chave =nome+"-"+textura+"-"+solido;
        //se o bloco ainda não existir no Map, deve ser criado
        if (!blocos.containsKey(chave)){
            blocos.put(nome,new TipoBloco(nome,textura,solido));
        
        }
        //se o mesmo objeto já existir, deve ser reutilizado 
        //o método deve sempre retornar um objeto TipoBloco
        return blocos.get(nome);
    }

    
}
