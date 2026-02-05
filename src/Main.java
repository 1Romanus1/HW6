public class Main {
    public static void main(String[] args) {
                //Задача 1
                int firstFriday = 3;
                for (int i = 1; i <= 31; i++) {
                    if (i % 7 == firstFriday) {
                        System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");

                    }
                }
                //Задача 2
                int run = 42195;
                int rem = 0;
                do {
                    rem += 500;
                    int runAll = run - rem;
                    System.out.println("Держись! Осталось " + runAll + " метров");
                } while (rem < run);

                run = 42195;
                for (rem = 500; rem <= run; rem += 500) {
                    int runAll = run - rem;
                    System.out.println("Держись! Осталось " + runAll + " метров");
                }
                //Задача 3
                int m = 2500;
                int d = 1;
                while (m >= 100) {
                    if (d % 5 == 0) {
                        System.out.println("Сегодня " + d + " день. Парковка бесплатная");
                        d++;
                        continue;
                    }
                    m -= 100;
                    System.out.println("Сегодня " + d + " день, платим за парковку 100 руб. Осталось " + m + " рублей");
                    d++;
                }

                m = 2500;
                d = 1;
                for (; m >= 100; d++) {
                    if (d % 5 == 0) {
                        System.out.println("Сегодня " + d + " день. Парковка бесплатная");
                        continue;
                    }
                    m -= 100;
                    System.out.println("Сегодня " + d + " день, платим за парковку 100 руб. Осталось " + m + " рублей");
                }
                //Задача 4
                int month = 0;
                int total = 0;
                while (true) {
                    total += 15000 * 6;
                    month += 6;
                    total = (int) (total * 1.07);
                    System.out.println("Накоплено " + total + " руб. за " + month + " месяцев");
                    if (total >= 12_000_000) {
                        break;
                    }
                }
                //Задача 5
                int charge = 20;
                int minute = 0;
                int overheats = 0;
                while (true) {
                    minute++;
                    if (minute % 10 == 0) {
                        overheats++;
                        System.out.println("Перегрев! Текущий перегрев: " + overheats);
                        if (overheats > 3) {
                            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + " %");
                            break;
                        }
                        continue;
                    }
                    charge += 2;
                    if (charge >= 100) {
                        System.out.println("Зарядка завершена. Текущий заряд: 100%");
                        break;
                    }
                }
                System.out.println("Время зарядки составило " + minute + " минут");
    }
}

