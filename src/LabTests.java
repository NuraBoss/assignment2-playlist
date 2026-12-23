public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args){
        System.out.println("Normal cases");
        testNormalCases();

        System.out.println();
        System.out.println("Boundary cases");
        testBoundaryCases();

        System.out.println();
        System.out.println("Invalid cases");
        testInvalidCases();

        System.out.println();
        System.out.println("Defensive copy");
        testDefensiveCopy();

        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }

    private static void check(String name, boolean condition){
        if (condition){
            passed++;
            System.out.println("PASS " + name);
        }
        else{
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    private static void testNormalCases(){
        Artist artist = new Artist("Arctic Monkeys", "rock", 2002);

        check("Artist stores valid values and checks activity",
                artist.getName().equals("Arctic Monkeys")
                        && artist.getGenre().equals("rock")
                        && artist.getDebutYear() == 2002
                        && artist.isActiveIn(2020));

        Song s1 = new Song("Do I Wanna Know?", artist, 272);
        Song s2 = new Song("I Wanna Be Yours", artist, 183);

        s1.play();
        s1.play();
        boolean liked = s1.like();

        check("Song tracks plays, likes and like rate",
                liked && s1.getPlays() == 2
                        && s1.getLikes() == 1
                        && s1.likeRate() == 0.5);

        check("Songs share the same artist and format duration",
                s1.getArtist() == s2.getArtist()
                        && s1.duration().equals("4:32"));

        Playlist playlist = new Playlist("Favorites", 5);
        boolean added1 = playlist.add(s1);
        boolean added2 = playlist.add(s2);

        check("Adding songs updates count and total duration",
                added1 && added2
                        && playlist.getCount() == 2
                        && playlist.totalSeconds() == 455);

        boolean moved = playlist.moveUp(1);
        Song removed = playlist.remove(0);

        check("Moving and removing songs preserves order",
                moved && removed == s2
                        && playlist.getCount() == 1
                        && playlist.get(0) == s1);

        Playlist another = new Playlist("Late Night", 3);
        another.add(s1);

        playlist.playAll();
        another.playAll();

        check("Shared song receives plays from both playlists",
                playlist.get(0) == another.get(0)
                        && s1.getPlays() == 4);
    }

    private static void testBoundaryCases(){
        Artist earliest = new Artist("First", "rock", 1900);
        Artist latest = new Artist("Last", "pop", 2026);

        check("Minimum and maximum debut years are accepted",
                earliest.getDebutYear() == 1900
                        && latest.getDebutYear() == 2026
                        && earliest.isActiveIn(1900)
                        && !earliest.isActiveIn(1899));

        Song shortest = new Song("Short", earliest, 1);
        Song longest = new Song("Long", earliest, 3600);

        check("Minimum and maximum durations are accepted",
                shortest.duration().equals("0:01")
                        && longest.duration().equals("60:00"));

        shortest.play();
        boolean firstLike = shortest.like();
        boolean secondLike = shortest.like();

        check("Likes cannot exceed plays",
                firstLike && !secondLike
                        && shortest.getLikes() == 1
                        && shortest.likeRate() == 1.0);

        Playlist full = new Playlist("Full", 1);
        boolean added = full.add(shortest);
        boolean extra = full.add(longest);

        check("Full playlist rejects another song",
                added && !extra
                        && full.getCount() == 1);

        Playlist ranked = new Playlist("Ranked", 2);
        ranked.add(shortest);
        ranked.add(longest);
        longest.play();

        check("Most played keeps the first song on a tie",
                ranked.mostPlayed() == shortest);
    }

    private static void testInvalidCases(){
        Artist invalidArtist = new Artist(" ", null, 3000);

        check("Invalid artist uses defaults",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0
                        && !invalidArtist.isActiveIn(2026));

        Song invalidSong = new Song(null, null, -50);

        check("Invalid song uses defaults",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getArtist() != null
                        && invalidSong.getArtist().getName().equals("Unknown artist")
                        && invalidSong.getSeconds() == 0
                        && invalidSong.duration().equals("-:--")
                        && invalidSong.likeRate() == 0.0
                        && !invalidSong.like());

        Playlist small = new Playlist(null, -5);
        Playlist large = new Playlist("Large", 150);

        check("Invalid playlist values are corrected",
                small.getName().equals("New playlist")
                        && small.getCapacity() == 1
                        && large.getCapacity() == 100);

        Playlist playlist = new Playlist("Test", 3);

        boolean addedNull = playlist.add(null);
        boolean emptyMost = playlist.mostPlayed() == null;

        playlist.add(invalidSong);
        boolean duplicate = playlist.add(invalidSong);

        check("Invalid operations do not change the playlist",
                !addedNull && emptyMost && !duplicate
                        && playlist.get(-1) == null
                        && playlist.get(1) == null
                        && playlist.remove(1) == null
                        && !playlist.moveUp(0)
                        && playlist.getCount() == 1);
    }

    private static void testDefensiveCopy(){
        Artist artist = new Artist("Her's", "indie pop", 2015);
        Song song = new Song("Harvey", artist, 211);

        Playlist playlist = new Playlist("Test", 5);
        playlist.add(song);

        Song[] copy = playlist.getSongs();

        boolean correctLength = copy.length == 1;
        boolean sameSong = copy[0] == song;

        copy[0] = null;

        check("getSongs returns a shallow defensive copy",
                correctLength && sameSong
                        && playlist.get(0) == song
                        && playlist.getCount() == 1);
    }
}
