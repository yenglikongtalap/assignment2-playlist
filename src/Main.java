public class Main {
    public static void main(String[] args) {
        Artist ariana = new Artist("Ariana Grande", "pop", 2008);
        Artist pinkPantheress = new Artist("PinkPantheress", "uk garage", 2021);
        Song s1 = new Song("Into You", ariana, 244);
        Song s2 = new Song("7 rings", ariana, 178);
        Song s3 = new Song("Stateside", pinkPantheress, 168);
        Song s4 = new Song("Yenlik", pinkPantheress, 195);
        Artist invalidArtist = new Artist("   ", "", 1500);
        Song invalidSong = new Song("", null, 99999);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();
        Playlist midnight = new Playlist("Midnight", 10);
        Playlist sunrise = new Playlist("Sunrise", 10);
        midnight.add(s1);
        midnight.add(s3);
        midnight.add(s4);
        sunrise.add(s2);
        sunrise.add(s3);
        midnight.playAll();
        midnight.playAll();
        midnight.playAll();
        sunrise.playAll();
        s1.like();
        s3.like();
        s3.like();
        System.out.println("Reports");
        midnight.printReport();
        sunrise.printReport();
        System.out.println("\nShared song plays in Midnight vs Sunrise: "
                + midnight.get(1).getPlays() + " vs " + sunrise.get(1).getPlays());
        System.out.println("moveUp(2) in Midnight: " + midnight.moveUp(2));
        Song removed = midnight.remove(0);
        System.out.println("Removed from Midnight: " + removed);
        System.out.println("Most played in Midnight: " + midnight.mostPlayed());
        Song[] before = midnight.getSongs();
        Song[] snapshot = midnight.getSongs();
        if (snapshot.length > 0) {
            snapshot[0] = null;
        }
        System.out.println("getSongs() copy check (playlist unchanged): "
                + (midnight.get(0) == before[0]) + ", snapshot[0]=" + snapshot[0]);
    }
}