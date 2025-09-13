import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int currentYear = LocalDate.now().getYear();
        leapYear(currentYear);
        System.out.println("Задание 2");
        applicationVersion(1, 2015);
        System.out.println("Задание 3");
        int numberDays = timeDelivery(95);
        System.out.println("Потребуется дней "+numberDays);
        }
    public static void leapYear(int year) {
        if (year > 1584 && year % 4 == 0 && year % 100 != 0) {
            System.out.println(year + " год - високосный год.");
        } else if (year > 1584 && year % 4 == 0 && year % 400 == 0) {
            System.out.println(year + " год - високосный год.");
        } else {
            System.out.println(year + " год - невисокосный год.");
        }
    }
    public static void applicationVersion(int clientOS, int clientDeviceYear) {
          int currentYear = LocalDate.now().getYear();
          if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке.");
        } else if (clientOS == 0 && clientDeviceYear >= currentYear) {
              System.out.println("Установите обычную версию приложения для iOS по ссылке.");
        }
          else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке.");
        }
          else if (clientOS == 1 && clientDeviceYear >= currentYear) {
              System.out.println("Установите обычную версию приложения для Android по ссылке.");
        }
    }
    public static int timeDelivery(int deliveryDistance) {
        int days = 0;
        if (deliveryDistance <= 20) {
            days = 1;
            } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            days = 2;
            } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            days = 3;
            } else {
            System.out.println("Доставки нет.");
        }
        return days;
    }
}

