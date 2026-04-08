
package padroesdeprojeto.flyweight;

/**
 *
 * @author gleisy
 */
public class TipoBloco implements Bloco{
    private final String nome;
    private final String textura;
    private final boolean  solido;

    public TipoBloco(String nome, String textura, boolean solido) {
        this.nome = nome;
        this.textura = textura;
        this.solido = solido;
    }
    
    

    @Override
    public void exibir(int x, int y, int z) {
        System.out.println("Bloco "+this.nome+"| textura: "+this.textura+" | "
                + "sólido: "+ this.solido+" | posição: ("+x+","+y+","+ z+")");
    }//ex: Bloco Pedra | textura: pedra.png | sólido: true | posição: (10, 64, 20)
    
    
}
