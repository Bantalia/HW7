
public class Main {
    public static void main(String[] args) {
//Задача 1
        System.out.println("Задача 1");
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        //Задача 2
        System.out.println("Задача 2");
        clientOS = 1;
        int clientDeviceYear = 2015;
        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear > 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        //Задача 3
        System.out.println("Задача 3");
        int year = 2008;
        if (year > 1584 && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }

        //Задача 4
        System.out.println("Задача 4");
        int deliveryDistance = 150;
        int days;
        if (deliveryDistance <= 20) {
            days = 1;
            {
                System.out.println("Потребуется дней: " + days);
            }
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            days = 2;
            {
                System.out.println("Потребуется дней: " + days);
            }
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            days = 3;
            {
                System.out.println("Потребуется дней: " + days);
            }
        } else {
            System.out.println("Доставки нет!");
        }
        //Задача 5
        System.out.println("Задача 5");
        int monthNumber = 14;
        switch (monthNumber) {
            case 1:
                System.out.println("Январь - принадлежит к сезону Зима");
                break;
            case 2:
                System.out.println("Февраль - принадлежит к сезону Зима");
                break;
            case 3:
                System.out.println("Март - принадлежит к сезону Весна");
                break;
            case 4:
                System.out.println("Апрель - принадлежит к сезону Весна");
                break;
            case 5:
                System.out.println("Май - принадлежит к сезону Весна");
                break;
            case 6:
                System.out.println("Июнь - принадлежит к сезону Лето");
                break;
            case 7:
                System.out.println("Июль - принадлежит к сезону Лето");
                break;
            case 8:
                System.out.println("Август - принадлежит к сезону Лето");
                break;
            case 9:
                System.out.println("Сентябрь - принадлежит к сезону Осень");
                break;
            case 10:
                System.out.println("Октябрь - принадлежит к сезону Осень");
                break;
            case 11:
                System.out.println("Ноябрь - принадлежит к сезону Осень");
                break;
            case 12:
                System.out.println("Декабрь принадлежит к сезону Зима");
                break;
            default:
                System.out.println("Такого месяца не существует");
        }
    }
}
