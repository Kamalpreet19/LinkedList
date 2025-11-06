/* Implement a movie management system using a doubly linked list. Each node will represent a movie and 
contain Movie Title, Director, Year of Release, and Rating. Implement the following functionalities:
Add a movie record at the beginning, end, or at a specific position.
Remove a movie record by Movie Title.
Search for a movie record by Director or Rating.
Display all movie records in both forward and reverse order.
Update a movie's Rating based on the Movie Title.
Hint:
Use a doubly linked list where each node has two pointers: one pointing to the next node and the other to 
the previous node.
Maintain pointers to both the head and tail for easier insertion and deletion at both ends.
For reverse display, start from the tail and traverse backward using the prev pointers. */

import java.util.*;

class Movie {
    String title;
    String director;
    int year;
    double rating;
    Movie next;
    Movie prev;

    Movie(String title, String director, int year, double rating) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.rating = rating;
    }
}

class MovieManagement {
    Movie head = null;
    Movie tail = null;
    Scanner sc = new Scanner(System.in);

    void addAtBeginning(String title, String director, int year, double rating) {
        Movie newMovie = new Movie(title, director, year, rating);
        if (head == null) head = tail = newMovie;
        else {
            newMovie.next = head;
            head.prev = newMovie;
            head = newMovie;
        }
        System.out.println("Movie added at beginning.");
    }

    void addAtEnd(String title, String director, int year, double rating) {
        Movie newMovie = new Movie(title, director, year, rating);
        if (head == null) 
        head = tail = newMovie;
        else {
            tail.next = newMovie;
            newMovie.prev = tail;
            tail = newMovie;
        }
        System.out.println("Movie added at end.");
    }

    void addAtPosition(int position, String title, String director, int year, double rating) {
        if (position == 1) {
            addAtBeginning(title, director, year, rating);
            return;
        }
        Movie newMovie = new Movie(title, director, year, rating);
        Movie temp = head;
        for (int i = 1; i < position - 1 && temp != null; i++) 
        temp = temp.next;
        if (temp == null) addAtEnd(title, director, year, rating);
        else {
            newMovie.next = temp.next;
            if (temp.next != null) 
            temp.next.prev = newMovie;
            else tail = newMovie;
            newMovie.prev = temp;
            temp.next = newMovie;
            System.out.println("Movie added at position " + position + ".");
        }
    }

    void removeByTitle(String title) {
        if (head == null) {
            System.out.println("List empty.");
            return;
        }
        Movie temp = head;
        while (temp != null && !temp.title.equalsIgnoreCase(title)) 
        temp = temp.next;
        if (temp == null) {
            System.out.println("Movie not found.");
            return;
        }
        if (temp == head) {
            head = head.next;
            if (head != null) head.prev = null;
        } else if (temp == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
        System.out.println("Movie removed.");
    }

    void searchByDirector(String director) {
        Movie temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director)) {
                System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }
        if (!found) 
        System.out.println("No movie found for this director.");
    }

    void searchByRating(double rating) {
        Movie temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.rating == rating) {
                System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
                found = true;
            }
            temp = temp.next;
        }
        if (!found) 
        System.out.println("No movie found with this rating.");
    }

    void updateRating(String title, double newRating) {
        Movie temp = head;
        while (temp != null && !temp.title.equalsIgnoreCase(title)) 
        temp = temp.next;
        if (temp == null) System.out.println("Movie not found.");
        else {
            temp.rating = newRating;
            System.out.println("Rating updated.");
        }
    }

    void displayForward() {
        Movie temp = head;
        if (temp == null) {
            System.out.println("No movies to display.");
            return;
        }
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
            temp = temp.next;
        }
    }

    void displayReverse() {
        Movie temp = tail;
        if (temp == null) {
            System.out.println("No movies to display.");
            return;
        }
        while (temp != null) {
            System.out.println(temp.title + " | " + temp.director + " | " + temp.year + " | " + temp.rating);
            temp = temp.prev;
        }
    }
}

public class MovieSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieManagement mm = new MovieManagement();
        int choice;
        do {
            System.out.println("\n1.Add at Beginning\n2.Add at End\n3.Add at Position\n4.Remove by Title\n5.Search by Director\n6.Search by Rating\n7.Update Rating\n8.Display Forward\n9.Display Reverse\n0.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String t1 = sc.nextLine();
                    System.out.print("Director: ");
                    String d1 = sc.nextLine();
                    System.out.print("Year: ");
                    int y1 = sc.nextInt();
                    System.out.print("Rating: ");
                    double r1 = sc.nextDouble();
                    mm.addAtBeginning(t1, d1, y1, r1);
                    break;
                case 2:
                    System.out.print("Title: ");
                    String t2 = sc.nextLine();
                    System.out.print("Director: ");
                    String d2 = sc.nextLine();
                    System.out.print("Year: ");
                    int y2 = sc.nextInt();
                    System.out.print("Rating: ");
                    double r2 = sc.nextDouble();
                    mm.addAtEnd(t2, d2, y2, r2);
                    break;
                case 3:
                    System.out.print("Position: ");
                    int p = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String t3 = sc.nextLine();
                    System.out.print("Director: ");
                    String d3 = sc.nextLine();
                    System.out.print("Year: ");
                    int y3 = sc.nextInt();
                    System.out.print("Rating: ");
                    double r3 = sc.nextDouble();
                    mm.addAtPosition(p, t3, d3, y3, r3);
                    break;
                case 4:
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    mm.removeByTitle(title);
                    break;
                case 5:
                    System.out.print("Director: ");
                    String dir = sc.nextLine();
                    mm.searchByDirector(dir);
                    break;
                case 6:
                    System.out.print("Rating: ");
                    double rt = sc.nextDouble();
                    mm.searchByRating(rt);
                    break;
                case 7:
                    System.out.print("Title: ");
                    String tt = sc.nextLine();
                    System.out.print("New Rating: ");
                    double nr = sc.nextDouble();
                    mm.updateRating(tt, nr);
                    break;
                case 8:
                    mm.displayForward();
                    break;
                case 9:
                    mm.displayReverse();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
        sc.close();
    }
}
