//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Rectengle sumRectengle = new Rectengle();
    sumRectengle.setHeight(10);
    sumRectengle.setWidth(20);
    System.out.println("Площадь равна " + sumRectengle.getSumm());


    Scanner scanner = new Scanner(System.in);

    Student student = new Student();

    // Ввод данных
    System.out.print("Введите имя: ");
    student.setName(scanner.nextLine());

    System.out.print("Введите фамилию: ");
    student.setSurname(scanner.nextLine());

    System.out.print("Введите возраст: ");
    student.setAge(scanner.nextInt());
    scanner.nextLine();

    System.out.print("Введите пройденные курсы: ");
    student.setCourses(scanner.nextLine());

    // Вывод данных
    System.out.println("Данные студента:");
    System.out.println("Имя: " + student.getName());
    System.out.println("Фамилия: " + student.getSurname());
    System.out.println("Возраст: " + student.getAge());
    System.out.println("Курсы: " + student.getCourses());

    scanner.close();
}



