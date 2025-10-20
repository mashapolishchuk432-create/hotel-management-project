package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class HotelApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Створюємо готель
        Hotel hotel = new Hotel("Sunrise Hotel", "Kyiv, Ukraine");
        hotel.addRoom(new Room(101, RoomType.SINGLE, 100));
        hotel.addRoom(new Room(102, RoomType.DOUBLE, 150));
        hotel.addRoom(new Room(103, RoomType.DELUXE, 400));
        hotel.addRoom(new Room(201, RoomType.SUITE, 250));
        hotel.addRoom(new Room(202, RoomType.DOUBLE, 150));
        hotel.addRoom(new Room(203, RoomType.DELUXE, 400));
        hotel.addRoom(new Room(301, RoomType.DELUXE, 400));
        hotel.addRoom(new Room(302, RoomType.SINGLE, 100));
        hotel.addRoom(new Room(303, RoomType.SUITE, 250));

        System.out.println("🏨 Вітаємо у " + hotel.getName() + "!");
        System.out.println("=========================================");

        // Збираємо інформацію про гостя
        System.out.print("Введіть ваше ім'я: ");
        String name = sc.nextLine();

        System.out.print("Введіть ваш телефон: ");
        String phone = sc.nextLine();

        System.out.print("Введіть ваш email: ");
        String email = sc.nextLine();

        Guest guest = new Guest(name, phone, email);
        System.out.println("✅ Реєстрація гостя успішна!\n");

        // Вибір типу кімнати
        System.out.println("Доступні типи кімнат:");
        for (RoomType type : RoomType.values()) {
            System.out.println("- " + type);
        }

        System.out.print("Введіть бажаний тип кімнати: ");
        String roomChoice = sc.nextLine().trim().toUpperCase();

        RoomType chosenType;
        try {
            chosenType = RoomType.valueOf(roomChoice);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Невідомий тип кімнати. Завершення програми.");
            return;
        }

        Room availableRoom = hotel.findAvailableRoom(chosenType);
        if (availableRoom == null) {
            System.out.println("❌ На жаль, вільних кімнат типу " + chosenType + " немає.");
            return;
        }

        // Вибір дат
        System.out.print("Введіть дату заїзду (у форматі yyyy-MM-dd): ");
        LocalDate checkIn = LocalDate.parse(sc.nextLine(), formatter);

        System.out.print("Введіть дату виїзду (у форматі yyyy-MM-dd): ");
        LocalDate checkOut = LocalDate.parse(sc.nextLine(), formatter);

        // Створення бронювання
        Booking booking = new Booking(guest, availableRoom, checkIn, checkOut);
        double total = booking.calculateTotal();

        System.out.println("\n✅ Ваше бронювання створено!");
        System.out.println("Кімната №" + availableRoom.getNumber() + " (" + availableRoom.getType() + ")");
        System.out.println("Дата заїзду: " + checkIn);
        System.out.println("Дата виїзду: " + checkOut);
        System.out.println("Загальна сума до оплати: $" + total);

        // Оплата
        System.out.println("\nОберіть спосіб оплати: ");
        for (PaymentMethod m : PaymentMethod.values()) {
            System.out.println("- " + m);
        }
        System.out.print("Введіть метод оплати: ");
        String payChoice = sc.nextLine().trim().toUpperCase();

        PaymentMethod method;
        try {
            method = PaymentMethod.valueOf(payChoice);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Невідомий спосіб оплати. Використаємо CASH за замовчуванням.");
            method = PaymentMethod.CASH;
        }

        Payment payment = new Payment(total, method);
        payment.processPayment();
        booking.markAsPaid();

        System.out.println("\n🎉 Бронювання підтверджено!");
        System.out.println("Дякуємо, " + guest.getName() + "! До зустрічі у " + hotel.getName() + "!");
    }
}
