package Project;
public class Main{
        public static void main(String[] args){
            System.out.println("Esse é o Screen Match");
            System.out.println("Filme: Top Gun: Maverick");

            int anoDeLancamento = 2022; // Variável
            System.out.println("Ano de lançamento do filme é: " +  anoDeLancamento);
            boolean incluidonoPlano = true;
            double notaDoFilme = 8.1;

            //Média calculada pelas 3 notas de Jack, Paula e Suelem
            double media = (9.8 + 6.3 + 8.0) / 3;
            System.out.print(media);
            String sinopse;
            sinopse = """
                            Filme Top Gun
                            Filme de aventura com galâ dos anos 80
                            Muito bom!
                            Ano de lançamento
                    """ + anoDeLancamento;;

            System.out.print(sinopse);
        }
}