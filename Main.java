import java.time.LocalDate;



public class Main {
    public static void main(String[] args) {
        int year = 2023;
        checkLeapYear(year);
    }

    public static void checkLeapYear(int year) {

        if (year < 1584) {
            System.out.println(" Год должен быть больше, чем 1584 ");
        } else if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год является высокосным.");
        } else {
            System.out.println(year + " год не является высокосным.");
        }

        int clientOS = 0;
        int clientDeviceYear = 2025;
        selectAppVersion(clientOS, clientDeviceYear);
    }

    public static void selectAppVersion(int clientOS, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();
        if (clientOS == 0 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегчённую версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегчённую версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear == currentYear) {
            System.out.println("Установите обычную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear == currentYear) {
            System.out.println("Установите обычную версию приложения для Android по ссылке");
        }


        int deliveryDistance = 95;
        calculateDeliveryDays(deliveryDistance);
    }

    public static void calculateDeliveryDays(int deliveryDistance) {
        int deliveryDays = 1;
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет.");
        } else if (deliveryDistance > 20) {
            deliveryDays++;
            if (deliveryDistance > 60) {
                deliveryDays++;
                System.out.println("Потребуется дней:" + deliveryDays);
            }
        }
    }
}





















