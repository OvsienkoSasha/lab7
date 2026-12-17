package lab7.src.main.java.edu.lab;

public record Title(String id, String name, String genre, int year, double rating) {

    public static Title parse(String line) {
        String[] f = line.split(";");
        return new Title(f[0], f[1], f[2], Integer.parseInt(f[3]), Double.parseDouble(f[4]));
    }
}
