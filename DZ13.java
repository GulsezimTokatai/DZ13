import java.util.*;
import java.util.stream.Collectors;
//class LibrarySystem {
//    static class User {
//        enum Role { READER, LIBRARIAN, ADMIN }
//        final String id;
//        final String name;
//        final Role role;
//
//        User(String id, String name, Role role) {
//            this.id = id; this.name = name; this.role = role;
//        }
//
//        @Override public String toString() { return name + " (" + role + ")"; }
//    }
//
//    static class Book {
//        final String id;
//        final String title;
//        final String author;
//        final String genre;
//        boolean available = true;
//
//        Book(String id, String title, String author, String genre) {
//            this.id = id; this.title = title; this.author = author; this.genre = genre;
//        }
//
//        @Override public String toString() {
//            return "[" + id + "] " + title + " / " + author + " (" + genre + ") " +
//                    (available ? "available" : "unavailable");
//        }
//    }
//
//    static class Branch {
//        final String id;
//        final String name;
//        final Map<String, Book> books = new HashMap<>();
//
//        Branch(String id, String name) { this.id = id; this.name = name; }
//
//        void addBook(Book b) { books.put(b.id, b); }
//        void removeBook(String bookId) { books.remove(bookId); }
//
//        @Override public String toString() { return name + " (id:" + id + ")"; }
//    }
//
//    static class Reservation {
//        final String id;
//        final String userId;
//        final String branchId;
//        final String bookId;
//        final Date date;
//
//        Reservation(String id, String userId, String branchId, String bookId) {
//            this.id = id; this.userId = userId; this.branchId = branchId; this.bookId = bookId;
//            this.date = new Date();
//        }
//
//        @Override public String toString() {
//            return "Res[" + id + "] user=" + userId + " book=" + bookId + " branch=" + branchId + " at " + date;
//        }
//    }
//
//    final Map<String, User> users = new HashMap<>();
//    final Map<String, Branch> branches = new HashMap<>();
//    final Map<String, Reservation> reservations = new HashMap<>();
//
//    private String newId(String prefix) { return prefix + "-" + UUID.randomUUID().toString().substring(0, 6); }
//
//    public User registerUser(String name, User.Role role) {
//        String id = newId("U");
//        User u = new User(id, name, role);
//        users.put(id, u);
//        System.out.println("Registered: " + u + " id=" + id);
//        return u;
//    }
//
//    public void removeUser(String userId) {
//        users.remove(userId);
//    }
//
//    public Branch addBranch(String name) {
//        String id = newId("B");
//        Branch b = new Branch(id, name);
//        branches.put(id, b);
//        System.out.println("Branch added: " + b);
//        return b;
//    }
//
//    public void removeBranch(String branchId) {
//        branches.remove(branchId);
//        System.out.println("Branch removed: " + branchId);
//    }
//
//    public Book addBook(String branchId, String title, String author, String genre, User actor) {
//        requireRole(actor, User.Role.LIBRARIAN, User.Role.ADMIN);
//        Branch br = branches.get(branchId);
//        if (br == null) throw new IllegalArgumentException("Branch not found");
//        Book bk = new Book(newId("BK"), title, author, genre);
//        br.addBook(bk);
//        System.out.println(actor + " added book to " + br + ": " + bk);
//        return bk;
//    }
//
//    public void removeBook(String branchId, String bookId, User actor) {
//        requireRole(actor, User.Role.LIBRARIAN, User.Role.ADMIN);
//        Branch br = branches.get(branchId);
//        if (br == null) throw new IllegalArgumentException("Branch not found");
//        br.removeBook(bookId);
//        System.out.println(actor + " removed book " + bookId + " from " + br);
//    }
//
//    public List<Book> searchBooks(String query) {
//        String q = query == null ? "" : query.toLowerCase();
//        List<Book> result = new ArrayList<>();
//        for (Branch br : branches.values()) {
//            for (Book bk : br.books.values()) {
//                if (bk.title.toLowerCase().contains(q) ||
//                        bk.author.toLowerCase().contains(q) ||
//                        bk.genre.toLowerCase().contains(q)) {
//                    result.add(bk);
//                }
//            }
//        }
//        return result;
//    }
//    public Reservation reserveBook(String userId, String branchId, String bookId) {
//        User user = users.get(userId);
//        if (user == null) throw new IllegalArgumentException("User not found");
//        Branch br = branches.get(branchId);
//        if (br == null) throw new IllegalArgumentException("Branch not found");
//        Book bk = br.books.get(bookId);
//        if (bk == null) throw new IllegalArgumentException("Book not found");
//        if (!bk.available) {
//            System.out.println("Book not available: " + bk);
//            return null;
//        }
//        bk.available = false;
//        String id = newId("R");
//        Reservation r = new Reservation(id, userId, branchId, bookId);
//        reservations.put(id, r);
//        System.out.println("Reserved: " + r);
//        return r;
//    }
//
//    public void cancelReservation(String reservationId, String userId) {
//        Reservation r = reservations.get(reservationId);
//        if (r == null) { System.out.println("Reservation not found"); return; }
//        if (!r.userId.equals(userId)) { System.out.println("Only owner can cancel"); return; }
//        Branch br = branches.get(r.branchId);
//        if (br != null) {
//            Book bk = br.books.get(r.bookId);
//            if (bk != null) bk.available = true;
//        }
//        reservations.remove(reservationId);
//        System.out.println("Cancelled reservation: " + reservationId);
//    }
//
//    public void issueBook(String reservationId, User actor) {
//        requireRole(actor, User.Role.LIBRARIAN, User.Role.ADMIN);
//        Reservation r = reservations.get(reservationId);
//        if (r == null) { System.out.println("Reservation not found"); return; }
//        System.out.println(actor + " issued book " + r.bookId + " to user " + r.userId);
//        // В реальной системе создавали бы запись выданной книги; здесь простая демонстрация
//        reservations.remove(reservationId);
//    }
//
//    public void returnBook(String branchId, String bookId, User actor) {
//        requireRole(actor, User.Role.LIBRARIAN, User.Role.ADMIN);
//        Branch br = branches.get(branchId);
//        if (br == null) throw new IllegalArgumentException("Branch not found");
//        Book bk = br.books.get(bookId);
//        if (bk == null) throw new IllegalArgumentException("Book not found");
//        bk.available = true;
//        System.out.println(actor + " processed return of " + bk + " at " + br);
//    }
//    public void viewAnalytics(User actor) {
//        requireRole(actor, User.Role.ADMIN);
//        long totalBooks = branches.values().stream().mapToLong(b -> b.books.size()).sum();
//        long available = branches.values().stream().flatMap(b -> b.books.values().stream()).filter(bk -> bk.available).count();
//        System.out.println("=== Analytics ===");
//        System.out.println("Branches: " + branches.size());
//        System.out.println("Total books: " + totalBooks);
//        System.out.println("Available books: " + available);
//
//        Map<String, Long> reservedCount = reservations.values().stream()
//                .collect(Collectors.groupingBy(r -> r.bookId, Collectors.counting()));
//        System.out.println("Currently reserved counts: " + reservedCount);
//    }
//
//    private void requireRole(User actor, User.Role... roles) {
//        if (actor == null) throw new IllegalArgumentException("Actor required");
//        for (User.Role r : roles) if (actor.role == r) return;
//        throw new SecurityException("User " + actor + " doesn't have permission for this action");
//    }
//    public static void main(String[] args) {
//        LibrarySystem sys = new LibrarySystem();
//
//        User alice = sys.registerUser("Alice", User.Role.READER);
//        User bob = sys.registerUser("Bob", User.Role.LIBRARIAN);
//        User admin = sys.registerUser("Eve", User.Role.ADMIN);
//
//        Branch central = sys.addBranch("Central Library");
//
//        Book b1 = sys.addBook(central.id, "War and Peace", "Leo Tolstoy", "Historical", bob);
//        Book b2 = sys.addBook(central.id, "Clean Code", "Robert C. Martin", "Programming", bob);
//        Book b3 = sys.addBook(central.id, "The Hobbit", "J.R.R. Tolkien", "Fantasy", bob);
//
//        sys.searchBooks("code").forEach(System.out::println);
//
//        Reservation r1 = sys.reserveBook(alice.id, central.id, b2.id);
//
//        sys.reserveBook(alice.id, central.id, b2.id);
//        System.out.println();
//        sys.viewAnalytics(admin);
//
//        if (r1 != null) sys.issueBook(r1.id, bob);
//
//        sys.returnBook(central.id, b2.id, bob);
//        System.out.println();
//        sys.viewAnalytics(admin);
//    }
//}
//interface State {
//    void insertMoney(TicketMachine machine, int amount);
//    void selectTicket(TicketMachine machine);
//    void cancel(TicketMachine machine);
//}
//
//class IdleState implements State {
//
//    @Override
//    public void insertMoney(TicketMachine machine, int amount) {
//        System.out.println("Деньги внесены: " + amount + " тг");
//        machine.addBalance(amount);
//        machine.setState(new WaitingForMoneyState());
//    }
//
//    @Override
//    public void selectTicket(TicketMachine machine) {
//        System.out.println("Чтобы выбрать билет — сначала внесите деньги.");
//    }
//
//    @Override
//    public void cancel(TicketMachine machine) {
//        System.out.println("Отменять нечего — автомат ждет действий.");
//    }
//}
//class WaitingForMoneyState implements State {
//
//    @Override
//    public void insertMoney(TicketMachine machine, int amount) {
//        System.out.println("Добавлено: " + amount + " тг");
//        machine.addBalance(amount);
//
//        if (machine.getBalance() >= machine.getTicketPrice()) {
//            System.out.println("Необходимая сумма внесена.");
//            machine.setState(new MoneyReceivedState());
//        }
//    }
//
//    @Override
//    public void selectTicket(TicketMachine machine) {
//        System.out.println("Нельзя выбрать билет — недостаточно средств!");
//    }
//
//    @Override
//    public void cancel(TicketMachine machine) {
//        System.out.println("Покупка отменена. Деньги возвращены.");
//        machine.refund();
//        machine.setState(new TransactionCanceledState());
//    }
//}
//
//class MoneyReceivedState implements State {
//
//    @Override
//    public void insertMoney(TicketMachine machine, int amount) {
//        System.out.println("Деньги уже достаточно — билет можно получить.");
//    }
//
//    @Override
//    public void selectTicket(TicketMachine machine) {
//        System.out.println("Билет выдаётся...");
//        machine.setState(new TicketDispensedState());
//    }
//
//    @Override
//    public void cancel(TicketMachine machine) {
//        System.out.println("Покупка отменена. Деньги возвращены.");
//        machine.refund();
//        machine.setState(new TransactionCanceledState());
//    }
//}
//
//class TicketDispensedState implements State {
//
//    @Override
//    public void insertMoney(TicketMachine machine, int amount) {
//        System.out.println("Билет уже выдан. Внесение денег невозможно.");
//    }
//
//    @Override
//    public void selectTicket(TicketMachine machine) {
//        System.out.println("Билет уже был выдан.");
//    }
//
//    @Override
//    public void cancel(TicketMachine machine) {
//        System.out.println("Нельзя отменить — билет уже выдан.");
//    }
//}
//class TransactionCanceledState implements State {
//
//    @Override
//    public void insertMoney(TicketMachine machine, int amount) {
//        System.out.println("Транзакция отменена. Начните процесс заново.");
//    }
//
//    @Override
//    public void selectTicket(TicketMachine machine) {
//        System.out.println("Транзакция отменена. Повторите процесс покупки.");
//    }
//
//    @Override
//    public void cancel(TicketMachine machine) {
//        System.out.println("Уже отменено. Действий больше нет.");
//    }
//}
//
//class TicketMachine {
//
//    private State state;
//    private int balance = 0;
//    private final int ticketPrice = 100;
//
//    public TicketMachine() {
//        this.state = new IdleState();
//    }
//
//    public void setState(State state) {
//        this.state = state;
//    }
//
//    public int getBalance() {
//        return balance;
//    }
//
//    public int getTicketPrice() {
//        return ticketPrice;
//    }
//
//    public void addBalance(int amount) {
//        balance += amount;
//    }
//
//    public void refund() {
//        System.out.println("Возврат: " + balance + " тг");
//        balance = 0;
//    }
//
//    public void insertMoney(int amount) {
//        state.insertMoney(this, amount);
//    }
//
//    public void selectTicket() {
//        state.selectTicket(this);
//    }
//
//    public void cancel() {
//        state.cancel(this);
//    }
//}
//
//public class DZ13 {
//    public static void main(String[] args) {
//
//        TicketMachine machine = new TicketMachine();
//
//        System.out.println("=== Сценарий 1: успешная покупка билета ===");
//        machine.insertMoney(50);
//        machine.insertMoney(50);
//        machine.selectTicket();
//
//        System.out.println("\n=== Сценарий 2: пользователь отменил покупку ===");
//        machine.insertMoney(30);
//        machine.cancel();
//    }
//}
