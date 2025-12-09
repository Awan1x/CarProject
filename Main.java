// Main.java
public class Main {

    // Точка входа программы
    public static void main(String[] args) {

        // Создаём массив машин
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2018, "Red", 20000, "A123BC"),
            new Car(2, "BMW", "X5", 2020, "Black", 50000, "B456DE"),
            new Car(3, "Toyota", "Corolla", 2019, "White", 18000, "C789FG")
        };

        // Тестируем метод getCarByBrand
        Car[] toyotas = getCarByBrand(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotas) {
            System.out.println(car.getModel() + " " + car.getYear());
        }

        // Тестируем метод getCarByBrandAndYearOperational
        Car[] oldToyotas = getCarByBrandAndYearOperational(cars, "Toyota", 2);
        System.out.println("\nToyota старше 2 лет:");
        for (Car car : oldToyotas) {
            System.out.println(car.getModel() + " " + car.getYear());
        }
    }

    // Метод для поиска машин по марке
    public static Car[] getCarByBrand(Car[] cars, String brand) {
        int count = 0;
        for (Car c : cars) if (c.getBrand().equalsIgnoreCase(brand)) count++;
        Car[] result = new Car[count];
        int index = 0;
        for (Car c : cars) if (c.getBrand().equalsIgnoreCase(brand)) result[index++] = c;
        return result;
    }

    // Метод для поиска машин по марке и возрасту (лет эксплуатации)
    public static Car[] getCarByBrandAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = java.time.Year.now().getValue();
        int count = 0;
        for (Car c : cars) if (c.getBrand().equalsIgnoreCase(brand) && currentYear - c.getYear() > years) count++;
        Car[] result = new Car[count];
        int index = 0;
        for (Car c : cars) if (c.getBrand().equalsIgnoreCase(brand) && currentYear - c.getYear() > years) result[index++] = c;
        return result;
    }
}
