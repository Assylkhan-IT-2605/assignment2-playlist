public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist dimash = new Artist("Dimash Kudaibergen", "classical crossover", 2015);
        Artist invalidArtist = new Artist(null, "  ", 1800);
        System.out.println(aru);
        System.out.println(dimash);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Aru active in 2020? " + aru.isActiveIn(2020));
        System.out.println("Aru active in 2010? " + aru.isActiveIn(2010));

        System.out.println("\n=== Songs ===");
        Song s1 = new Song("All I Need", aru, 210);
        Song s2 = new Song("SOS", aru, 185);
        Song s3 = new Song("Assylkhan's Theme", dimash, 320);
        Song s4 = new Song("Stranger", dimash, 245);
        Song invalidSong = new Song("  ", null, -5);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println("Invalid song: " + invalidSong);

        System.out.println("\n=== Playlists (shared song) ===");
        Playlist favorites = new Playlist("Favorites", 5);
        Playlist workout = new Playlist("Workout Mix", 4);

        favorites.add(s1);
        favorites.add(s2);
        favorites.add(s3);
        favorites.add(s4);

        workout.add(s2);
        workout.add(s3);
        workout.add(s4);

        System.out.println("Before plays:");
        System.out.println("s2 plays = " + s2.getPlays());

        favorites.playAll();
        favorites.playAll();
        workout.playAll();

        s1.like();
        s2.like();
        s2.like();
        s3.like();

        System.out.println("\nAfter playAll x3 total and some likes:");
        System.out.println("Shared song s2 plays = " + s2.getPlays() + " (same object in both playlists)");
        System.out.println("s2 likes = " + s2.getLikes() + " likeRate=" + s2.likeRate());

        System.out.println("\nFavorites report:");
        favorites.printReport();
        System.out.println("\nWorkout report:");
        workout.printReport();

        System.out.println("\n=== moveUp / remove / mostPlayed ===");
        System.out.println("Most played in Favorites: " + favorites.mostPlayed());
        System.out.println("moveUp(2) on Favorites: " + favorites.moveUp(2));
        System.out.println("After moveUp:");
        favorites.printReport();
        Song removed = favorites.remove(1);
        System.out.println("Removed: " + removed);
        System.out.println("After remove:");
        favorites.printReport();

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = favorites.getSongs();
        System.out.println("Copy length = " + copy.length + ", playlist count = " + favorites.getCount());

        if (copy.length > 0) {
            copy[0] = null;
        }
        System.out.println("After setting copy[0]=null, playlist still has song at 0: " + favorites.get(0));
        System.out.println("Proof: getSongs() gave a new array; original playlist unchanged.");
    }
}
