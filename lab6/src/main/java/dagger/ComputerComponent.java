package dagger;

@Component
public interface ComputerComponent {
    // Цей метод каже Даггеру повернути готовий об'єкт Computer з усіма вкладеними залежностями
    Computer getComputer();
}