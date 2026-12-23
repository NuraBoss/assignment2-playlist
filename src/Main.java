public class Main {
    public static void main(String[] args) {
        Artist arcticMonkeys = new Artist("Arctic Monkeys", "indie rock", 2005);
        Artist hers = new Artist("Her's", "indie pop", 2016);
        Artist livingTombstone = new Artist("The Living Tombstone", "electronic", 2011);
        Artist ravynLenae = new Artist("Ravyn Lenae", "R&B", 2015);
        Artist billieEilish = new Artist("Billie Eilish", "pop", 2015);

        Song doIWannaKnow = new Song("Do I Wanna Know?", arcticMonkeys, 272);
        Song iWannaBeYours = new Song("I Wanna Be Yours", arcticMonkeys, 184);
        Song harvey = new Song("Harvey", hers, 211);
        Song myOrdinaryLife = new Song("My Ordinary Life", livingTombstone, 230);
        Song loveMeNot = new Song("Love Me Not", ravynLenae, 213);
        Song birdsOfAFeather = new Song("Birds of a Feather", billieEilish, 210);
        Song peak = new Song("Nurali", arcticMonkeys, 0);

        System.out.println("=== Artist association ===");
        System.out.println(arcticMonkeys);
        System.out.println("Songs of Arctic Monkeys: " + doIWannaKnow + "\n" + iWannaBeYours
                + "\n" + peak);
        System.out.println("Same artist object: "
                + (doIWannaKnow.getArtist() == iWannaBeYours.getArtist()));

        System.out.println("\n=== Invalid constructor values ===");
        Artist invalidArtist = new Artist(" ", null, 3000);
        Song invalidSong = new Song(null, null, -50);

        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        Playlist favorites = new Playlist("Favorites", 5);
        Playlist chillVibes = new Playlist("Late Night", 5);

        favorites.add(doIWannaKnow);
        favorites.add(iWannaBeYours);
        favorites.add(harvey);
        favorites.add(myOrdinaryLife);

        chillVibes.add(harvey);
        chillVibes.add(loveMeNot);
        chillVibes.add(birdsOfAFeather);
        chillVibes.add(peak);

        favorites.playAll();
        favorites.playAll();
        chillVibes.playAll();

        doIWannaKnow.like();
        iWannaBeYours.like();
        harvey.like();
        harvey.like();
        loveMeNot.like();

        System.out.println("\n=== Playlist reports ===");
        favorites.printReport();
        System.out.println();
        chillVibes.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Same song object: "
                + (favorites.get(2) == chillVibes.get(0)));
        System.out.println("Harvey plays in Favorites: "
                + favorites.get(2).getPlays());
        System.out.println("Harvey plays in Late Night: "
                + chillVibes.get(0).getPlays());

        System.out.println("\n=== Most played song ===");
        System.out.println(favorites.mostPlayed());

        System.out.println("\n=== Moving a song up ===");
        favorites.moveUp(2);
        favorites.printReport();

        System.out.println("\n=== Removing a song ===");
        Song removed = favorites.remove(1);
        System.out.println("Removed: " + removed.getTitle());
        favorites.printReport();

        System.out.println("\nHarvey still exists in Late Night:");
        System.out.println(chillVibes.get(0));

        System.out.println("\n=== Defensive copy ===");
        Song[] copy = favorites.getSongs();

        System.out.println("Copy length: " + copy.length);
        System.out.println("Playlist capacity: " + favorites.getCapacity());
        System.out.println("Same song object: "
                + (copy[0] == favorites.get(0)));

        copy[0] = null;

        System.out.println("Copy first element: " + copy[0]);
        System.out.println("Playlist first element: " + favorites.get(0));
        System.out.println("Playlist count: " + favorites.getCount());
    }
}
