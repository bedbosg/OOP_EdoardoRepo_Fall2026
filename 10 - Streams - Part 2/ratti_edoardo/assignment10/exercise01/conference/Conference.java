package assignment10.exercise01.conference;

import java.util.*;
import java.util.stream.Collectors;

public class Conference {
    public static void main(String[] args) {
        final List<Track> tracks = List.of(
                new Track("Backend", List.of(
                        new Talk("Streams in Practice", List.of("Nora Keller"), List.of("Java", "Streams"), "Room A", 0),
                        new Talk("Records and Sealed Classes", List.of("Nora Keller", "Ivan Petrov"), List.of("Java"), "Room A", 12),
                        new Talk("Testing Without Mocks", List.of("Sam Okafor"), List.of("Testing", "Java"), "Room B", 5),
                        new Talk("Securing REST APIs", List.of("Lea Brunner"), List.of("Security", "Cloud"), "Room B", 0))),
                new Track("Frontend", List.of(
                        new Talk("Modern CSS Layouts", List.of("Paula Diaz"), List.of("Frontend"), "Room C", 20),
                        new Talk("Accessible Web Forms", List.of("Paula Diaz", "Sam Okafor"), List.of("Frontend", "Testing"), "Room C", 8),
                        new Talk("Web Performance Budgets", List.of("Ivan Petrov"), List.of("Frontend", "Performance"), "Room B", 0))),
                new Track("Data and AI", List.of(
                        new Talk("Intro to Vector Databases", List.of("Mei Tanaka"), List.of("AI", "Cloud"), "Main Hall", 0),
                        new Talk("Java for Machine Learning", List.of("Mei Tanaka", "Nora Keller"), List.of("AI", "Java"), "Room A", 3),
                        new Talk("Privacy in AI Systems", List.of("Lea Brunner"), List.of("AI", "Security"), "Main Hall", 15),
                        new Talk("Profiling Data Pipelines", List.of("Ivan Petrov"), List.of("Performance", "Cloud"), "Room C", 6)))
        );

        // All talks of the conference
        List<Talk> allTalks = new ArrayList<>();
        for (Track track : tracks) {
            for (Talk talk : track.getTalks()) {
                allTalks.add(talk);
            }
        }
        List<Talk> allTalksStream = tracks.stream()
                .map(Track::getTalks)
                .flatMap(List::stream)
                .toList();

        // Titles of all talks
        List<String> titles = new ArrayList<>();
        for (Track track : tracks) {
            for (Talk talk : track.getTalks()) {
                titles.add(talk.getTitle());
            }
        }
        List<String> titleStream = tracks.stream()
                .map(Track::getTalks)
                .flatMap(List::stream)
                .map(Talk::getTitle)
                .toList();
        System.out.println("\nTitles: " + titles);
        System.out.println("\nTitles Streams: " + titleStream);

        // Total number of free seats
        int totalFreeSeats = 0;
        for (Talk talk : allTalks) {
            totalFreeSeats += talk.getFreeSeats();
        }
        int totalFreeSeatsStream = allTalks.stream()
                .mapToInt(Talk::getFreeSeats).sum();
        System.out.println("\nTotal free seats: " + totalFreeSeats);
        System.out.println("\nTotal free seats stream: " + totalFreeSeatsStream);

        // Titles of the talks with a given tag
        final String tag = "Java";
        List<String> taggedTitles = new ArrayList<>();
        for (Track track : tracks) {
            for (Talk talk : track.getTalks()) {
                if (talk.getTags().contains(tag)) {
                    taggedTitles.add(talk.getTitle());
                }
            }
        }
        List<String> taggedTitlesStream = allTalksStream.stream()
                .filter(talk -> talk.getTags().contains(tag))
                .map(Talk::getTitle)
                .toList();
        System.out.println("\nTalks tagged " + tag + ": " + taggedTitles);
        System.out.println("\nTalks tagged stream " + tag + ": " + taggedTitlesStream);

        // All speakers, without duplicates and in alphabetical order
        List<String> speakers = new ArrayList<>();
        for (Track track : tracks) {
            for (Talk talk : track.getTalks()) {
                for (String speaker : talk.getSpeakers()) {
                    if (!speakers.contains(speaker)) {
                        speakers.add(speaker);
                    }
                }
            }
        }
        List<String> speakersStream = allTalksStream.stream()
                .map(Talk::getSpeakers)
                .flatMap(List::stream)
                .sorted()
                .distinct()
                .toList();
        Collections.sort(speakers);
        System.out.println("\nSpeakers: " + speakers);
        System.out.println("\nSpeakers stream: " + speakersStream);

        // Talks grouped by room
        Map<String, List<Talk>> talksByRoom = new HashMap<>();
        for (Talk talk : allTalks) {
            talksByRoom.computeIfAbsent(talk.getRoom(), room -> new ArrayList<>()).add(talk);
        }
        Map<String, List<Talk>> talksByRoomStream = allTalksStream.stream().collect(Collectors.groupingBy(Talk::getRoom));
        System.out.println("\nTalks by room: " + talksByRoom);
        System.out.println("\nTalks by room stream: " + talksByRoomStream);

        // Number of talks per room
        Map<String, Long> talksPerRoom = new HashMap<>();
        for (Talk talk : allTalks) {
            talksPerRoom.merge(talk.getRoom(), 1L, Long::sum);
        }
        Map<String, Long> talksPerRoomStream = allTalksStream.stream()
                .collect(Collectors.groupingBy(Talk::getRoom, Collectors.counting()));
        System.out.println("\nTalks per room: " + talksPerRoom);
        System.out.println("\nTalks per room stream: " + talksPerRoomStream);

        // Talks split into full talks (no free seats) and talks with free seats
        Map<Boolean, List<Talk>> talksByFull = new HashMap<>();
        talksByFull.put(true, new ArrayList<>());
        talksByFull.put(false, new ArrayList<>());
        for (Talk talk : allTalks) {
            talksByFull.get(talk.getFreeSeats() == 0).add(talk);
        }
        Map<Boolean, List<Talk>> talksByFullStream = allTalksStream.stream().collect(Collectors.partitioningBy(talk -> talk.getFreeSeats() == 0));
        System.out.println("\nFull talks: " + talksByFull.get(true));
        System.out.println("Talks with free seats: " + talksByFull.get(false));
        System.out.println("\nFull talks stream: " + talksByFullStream.get(true));
        System.out.println("Talks with free seats stream: " + talksByFullStream.get(false));
    }

    // Model classes - do not modify

    private static class Talk {
        private final String title;
        private final List<String> speakers;
        private final List<String> tags;
        private final String room;
        private final int freeSeats;

        public Talk(String title, List<String> speakers, List<String> tags, String room, int freeSeats) {
            this.title = title;
            this.speakers = speakers;
            this.tags = tags;
            this.room = room;
            this.freeSeats = freeSeats;
        }

        public String getTitle() {
            return title;
        }

        public List<String> getSpeakers() {
            return speakers;
        }

        public List<String> getTags() {
            return tags;
        }

        public String getRoom() {
            return room;
        }

        public int getFreeSeats() {
            return freeSeats;
        }

        @Override
        public String toString() {
            return title + " (" + String.join(", ", speakers) + ")";
        }
    }

    private static class Track {
        private final String name;
        private final List<Talk> talks;

        public Track(String name, List<Talk> talks) {
            this.name = name;
            this.talks = talks;
        }

        public String getName() {
            return name;
        }

        public List<Talk> getTalks() {
            return talks;
        }
    }
}
