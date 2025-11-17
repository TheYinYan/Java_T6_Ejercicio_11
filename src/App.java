public class App {
    public static void main(String[] args) throws Exception {
        int suspenso = 0;
        int suficiente = 0;
        int bien = 0;
        int notable = 0;
        int sobresaliente = 0;
        
        for (int i = 1; i <= 20; i++) {
            int examen = (int) (Math.random() * 5 + 1);
            switch (examen) {
                case 1 -> {
                    System.out.printf("suspenso ");
                    suspenso++;
                }
                case 2 -> {
                    System.out.printf("suficiente ");
                    suficiente++;
                }
                case 3 -> {
                    System.out.printf("bien ");
                    bien++;
                }
                case 4 -> {
                    System.out.printf("notable ");
                    notable++;
                }
                case 5 -> {
                    System.out.printf("sobresaliente ");
                    sobresaliente++;
                }
            }
        }
        System.out.println();
        System.out.printf("""
                Nº de suspenso: %d
                Nº de suficiente: %d
                Nº de bien: %d
                Nº de notable: %d
                Nº de sobresaliente: %d
                """,suspenso,suficiente,bien,notable,sobresaliente);
    }
}
