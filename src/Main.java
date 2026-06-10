import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        int clientDeviceYear = 2014;
        if (clientDeviceYear < 2015 && clientOS == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientDeviceYear < 2015 && clientOS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientDeviceYear >= 2015 && clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        int year = 2021;
        if (year < 1584) {
            System.out.println("В " + year + " году ещё не было введено разделение на високосные и не високосные года");
        } else if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }

        int deliveryDistance = 95;
        if (deliveryDistance < 20) {
            System.out.println("Потребуется 1 день");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Потребуется 2 дня");
        } else if (deliveryDistance >= 60 && deliveryDistance <= 100) {
            System.out.println("Потребуется 3 дня");
        } else {
            System.out.println("Доставки нет");
        }

        int monthNumber = 12;
        switch (monthNumber) {
            case 1:
                System.out.println("Это зима");
                break;
            case 2:
                System.out.println("Это зима");
                break;
            case 3:
                System.out.println("Это весна");
                break;
            case 4:
                System.out.println("Это весна");
                break;
            case 5:
                System.out.println("Это весна");
                break;
            case 6:
                System.out.println("Это лето");
                break;
            case 7:
                System.out.println("Это лето");
            case 8:
                System.out.println("Это лето");
                break;
            case 9:
                System.out.println("Это осень");
                break;
            case 10:
                System.out.println("Это осень");
                break;
            case 11:
                System.out.println("Это осень");
                break;
            case 12:
                System.out.println("Это зима");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}