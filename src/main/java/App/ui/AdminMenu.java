package App.ui;


import App.model.User;
import App.repository.NoteRepository;
import App.service.BlankInputValidator;

import java.util.Scanner;
//ADMIN HARDCODED IN DB
public class AdminMenu {

    private final NoteRepository noteRepository = new NoteRepository();
    private final Scanner scanner = new Scanner(System.in);

    public void start(User user) {

        while (true) {
            System.out.println("\nWelcome Admin! \n-- ADMIN MENU --");
            System.out.println("1. View all notes");
            System.out.println("2. Delete any note");
            System.out.println("3. Logout");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> viewAllNotes();
                case "2" -> deleteAnyNote();
                case "3" -> {
                    System.out.println("You've been logged out successfully");
                    return;
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void viewAllNotes() {
        noteRepository.getAllNotes();
    }

    private void deleteAnyNote() {
        System.out.println("Enter the note ID you want to delete:");
        String input = scanner.nextLine();

        Integer noteId = BlankInputValidator.IntOrNull(input);
        if (noteId == null){
            System.out.println("Invalid note ID");
            return;
        }

        boolean success = noteRepository.deleteAnyNote(noteId);

        if (success) {
            System.out.println("Note "+noteId+" deleted!");
        } else {
            System.out.println("Invalid note ID");
        }
    }
}