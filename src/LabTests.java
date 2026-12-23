public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
    public static void main(String[] args) {
        Artist ariana = new Artist("Ariana Grande", "pop", 2008);
        Artist pinkPantheress = new Artist("PinkPantheress", "uk garage", 2021);
        Song s1 = new Song("Into You", ariana, 244);
        Song s2 = new Song("7 rings", ariana, 178);
        Song s3 = new Song("Stateside", pinkPantheress, 168);
        Song s4 = new Song("Yenlik", pinkPantheress, 195);
        // Normal cases
        s1.play();
        check("Artist normal fields", ariana.getName().equals("Ariana Grande") && ariana.isActiveIn(2026));
        check("Song duration & play", s1.duration().equals("4:04") && s1.getPlays() == 1);
        check("Song like & likeRate", s1.like() && !s1.like() && s1.likeRate() == 1.0);
        // Boundary cases
        Artist minYear = new Artist("Old", "jazz", 1900);
        Artist maxYear = new Artist("New", "pop", 2026);
        Playlist capLow = new Playlist("Midnight", 0);
        Playlist capHigh = new Playlist("Sunrise", 500);
        check("Artist year boundaries", minYear.getDebutYear() == 1900 && maxYear.getDebutYear() == 2026);
        check("Playlist capacity clamping", capLow.getCapacity() == 1 && capHigh.getCapacity() == 100);
        check("Playlist moveUp boundary", !capLow.moveUp(0));

        // Invalid cases
        Artist badArtist = new Artist(null, " ", -5);
        Song badSong = new Song("", null, 0);
        Playlist midnight = new Playlist("Midnight", 4);
        check("Artist invalid fallback", badArtist.getName().equals("Unknown artist") && badArtist.getDebutYear() == 0);
        check("Song invalid fallback", badSong.getArtist().getName().equals("Unknown artist") && badSong.duration().equals("-:--"));
        check("Playlist null & duplicate add", !midnight.add(null) && midnight.add(s3) && !midnight.add(s3));
        check("Playlist bad remove index", midnight.remove(-1) == null && midnight.remove(5) == null);
        // Ordering, mostPlayed & getSongs() copy check
        midnight.add(s2);
        midnight.add(s4);
        s2.play();
        s2.play();
        check("Playlist mostPlayed", midnight.mostPlayed() == s2);
        Song[] copy = midnight.getSongs();
        copy[0] = null;
        check("getSongs() returns a copy", copy.length == 3 && midnight.get(0) == s3);
        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}