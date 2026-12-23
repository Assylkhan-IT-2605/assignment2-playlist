public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("normal: artist name", a1.getName().equals("Aru Nova"));
        check("normal: artist year", a1.getDebutYear() == 2018);

        Song s1 = new Song("SOS", a1, 185);
        check("normal: song seconds", s1.getSeconds() == 185);
        s1.play();
        s1.play();
        s1.like();
        check("normal: like succeeds", s1.getLikes() == 1 && s1.getPlays() == 2);

        Playlist p1 = new Playlist("Chill", 5);
        check("normal: add song", p1.add(s1));

        // Boundary cases
        Artist a2 = new Artist("X", "rock", 1900);
        check("boundary: year 1900 kept", a2.getDebutYear() == 1900);
        Artist a3 = new Artist("Y", "jazz", 2026);
        check("boundary: year 2026 kept", a3.getDebutYear() == 2026);

        Song s2 = new Song("Edge", a1, 1);
        check("boundary: seconds 1 kept", s2.getSeconds() == 1);
        Song s3 = new Song("Long", a1, 3600);
        check("boundary: seconds 3600 kept", s3.getSeconds() == 3600);

        Playlist p2 = new Playlist("Huge", 150);
        check("boundary: capacity clamped to 100", p2.getCapacity() == 100);


        // Invalid cases
        Artist badA = new Artist(null, "   ", 1899);
        check("invalid: null name -> Unknown artist", badA.getName().equals("Unknown artist"));
        check("invalid: year 1899 -> 0", badA.getDebutYear() == 0);

        Song badS = new Song("  ", null, 0);
        check("invalid: seconds 0 -> 0", badS.getSeconds() == 0);

        Playlist badP = new Playlist(null, -5);
        check("invalid: null name -> New playlist", badP.getName().equals("New playlist"));
        check("invalid: negative capacity -> 1", badP.getCapacity() == 1);

        check("invalid: add null -> false", !p1.add(null));
        check("invalid: get(-1) -> null", p1.get(-1) == null);

        // getSongs() returns a copy
        Playlist p3 = new Playlist("CopyTest", 3);
        Song sc1 = new Song("A", a1, 100);
        Song sc2 = new Song("B", a1, 200);
        p3.add(sc1);
        p3.add(sc2);
        Song[] arr = p3.getSongs();
        check("copy: length equals count", arr.length == 2);
        check("copy: same song objects", arr[0] == sc1 && arr[1] == sc2);
        arr[0] = null;
        check("copy: original playlist unaffected", p3.get(0) == sc1);
        check("copy: count still 2", p3.getCount() == 2);

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
