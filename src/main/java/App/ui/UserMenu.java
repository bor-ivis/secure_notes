package App.ui;


import App.model.User;
import App.repository.NoteRepository;
import App.service.BlankInputValidator;
import App.service.PasswordChange;

import java.util.Scanner;

public class UserMenu {
    private final PasswordChange passwordChange = new PasswordChange();
    private final NoteRepository noteRepository = new NoteRepository();
    private final Scanner scanner = new Scanner(System.in);

    public void start(User user) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n--- Welcome " + user.getUsername()+"! ---\n" + "\nUser Menu");
            System.out.println("1. Create a note");
            System.out.println("2. View your notes");
            System.out.println("3. Edit your notes");
            System.out.println("4. Delete your notes");
            System.out.println("5. Change password");
            System.out.println("6. Logout");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> createNote(user);
                case "2" -> viewNotes(user);
                case "3" -> editNote(user);
                case "4" -> deleteNote(user);
                case "5" -> changePassword(user);
                case "6" -> {
                    loggedIn = false;
                    System.out.println("You've been logged out successfully");
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
    private void createNote(User user) {
        System.out.println("Enter your note:");
        String content = scanner.nextLine();

        boolean success = noteRepository.saveNote(user.getId(), content);

        if (success) {
            System.out.println("Note saved!");
        } else {
            System.out.println("Could not save note");
        }
    }
    private void viewNotes(User user) {
        System.out.println("These are your notes!\n");
        noteRepository.getNotes(user.getId());
        System.out.println("\n");
    }
    private void changePassword(User user) {

        System.out.println("Enter new password:");
        String newPassword = scanner.nextLine();

        boolean success = passwordChange.updatePassword(user, newPassword);

        if (success) {
            System.out.println("Password updated successfully!");
        } else {
            System.out.println("Could not update password");
        }
    }
    private void editNote(User user) {

        System.out.println("Enter the note ID you want to edit:");
        String input = scanner.nextLine();

        Integer noteId = BlankInputValidator.IntOrNull(input);
        if (noteId == null){
            System.out.println("Invalid note ID");
            return;
        }

        System.out.println("Enter new text:");
        String newTextnote = scanner.nextLine();

        boolean success = noteRepository.updateNote(noteId, user.getId(), newTextnote);

        if (success) {
            System.out.println("The note has been updated!");
        } else {
            System.out.println("Invalid note ID");
        }
    }
    private void deleteNote(User user) {

        System.out.println("Enter the note ID you want to delete:");
        String input = scanner.nextLine();

        Integer noteId = BlankInputValidator.IntOrNull(input);
        if (noteId == null){
            System.out.println("Invalid note ID");
            return;
        }

        boolean success = noteRepository.deleteNote(noteId, user.getId());

        if (success) {
            System.out.println("Note "+noteId+" deleted!");
        } else {
            System.out.println("Invalid note ID");
        }
    }
}