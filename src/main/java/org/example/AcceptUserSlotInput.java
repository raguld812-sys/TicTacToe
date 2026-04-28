import java.util.Scanner;
static int getUserSlot() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter slot (1-9): ");
    int slot = scanner.nextInt();
    return slot;
    }
}
