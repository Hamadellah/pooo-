public class movie {
    double rating;
    String title;
    
    public movie() {
        this.title = "Breaking Bad";
        this.rating = 6;
    }

    public movie(double rating, String title) {
        this.title = title;
        this.rating = rating;
    }

    public void displayMovie() {
        if (rating > 8) {
            System.out.println("excellent");
        } else if (rating > 5) {
            System.out.println("good");
        } else {
            System.out.println("poor");
        }
    }

    public static void main(String[] args) {
        movie m = new movie();
        m.displayMovie();
    }
}
