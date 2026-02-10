public class Main {
    public static void main(String[] args) {
        int [][] example = new int[4][4];
        StringBuilder fila = new StringBuilder();

        for (int i = 0; i < example.length; i++) {

            for (int j = 0; j < example[i].length; j++) {

                if (i>0 && i < example.length - 1){
                    fila.append((j > 0 && j < example[i].length - 1) ? "  " : "A ");
                } else {
                    fila.append("A ");
                }
            }
            System.out.println(fila.toString());
            fila.setLength(0);
        }
    }
}