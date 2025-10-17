public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new Employee("Иванов Иван Иванович", "Менеджер", "ivanov@mail.com", "89001112233", 50000, 35),
                new Employee("Петров Петр Петрович", "Инженер", "petrov@mail.com", "89002223344", 60000, 42),
                new Employee("Сидоров Сергей Сергеевич", "Директор", "sidorov@mail.com", "89003334455", 90000, 50),
                new Employee("Кузнецова Мария Павловна", "Бухгалтер", "kuznetsova@mail.com", "89004445566", 55000, 39),
                new Employee("Федоров Алексей Николаевич", "Программист", "fedorov@mail.com", "89005556677", 80000, 45)
        };

        for (Employee e : employees) {
            if (e.getAge() > 40) {
                e.printInfo();
            }
        }
    }
}