package padroesdeprojeto.flyweight;

/**
 *
 * @author gleisy
 */
public class Flyweight {

    public static void main(String[] args) {
        
        //Bloco Pedra | textura: pedra.png | sólido: true | posição: (10, 64, 20)
        TipoBloco pedra = BlocoFactory.getBloco("pedra","pedra.png", true);//o  new está escondido no factory
        pedra.exibir(10, 64, 20);
        
        //Bloco Pedra | textura: pedra.png | sólido: true | posição: (11, 64, 20)
        TipoBloco pedra1 = BlocoFactory.getBloco("Pedra", "pedra.png", true);
        pedra1.exibir(11, 64, 20);
        
        //Bloco Pedra | textura: pedra.png | sólido: true | posição: (12, 64, 20)
        TipoBloco pedra2 = BlocoFactory.getBloco("Pedra", "pedra.png", true);
        pedra2.exibir(12, 64, 20);
        
        //Bloco Grama | textura: grama.png | sólido: true | posição: (15, 64, 22)
        TipoBloco grama = BlocoFactory.getBloco("Grama", "grama.png", true);
        grama.exibir(15, 64, 22);
        
        
        //Bloco Grama | textura: grama.png | sólido: true | posição: (16, 64, 22)
        TipoBloco grama1 = BlocoFactory.getBloco("grama", "grama.png", true);
        grama.exibir(16, 64, 22);
        
        
        //Bloco Madeira | textura: madeira.png | sólido: true | posição: (30, 65, 10)
        TipoBloco madeira = BlocoFactory.getBloco("madeira", "madeira.png", true);
        madeira.exibir(30, 65, 10);
        
        //pedra1 e pedra2 são o mesmo objeto? true
        System.out.println("pedra1 e pedra2 são o mesmo objeto? "+(pedra1==pedra2));
        
        /**
         * Qual é a principal vantagem de compartilhar objetos de blocos nesse cenário, 
         * em vez de criar um novo objeto completo para cada bloco do mundo?
         * R/ a principal vantagem mais notavel é a otimização de memoria em vês de criar 
         * varios mesmos blocos de pedra por exemplo nomeu metodo get bloco eu posso apenas
         * se ele existir exibir o mesmo só que em uma posição diferente isso pode evitar
         * que durante o processamento a maquina não trave 
         */
    }
}
