package hiber;

import hiber.config.AppConfig;
import hiber.model.User;
import hiber.model.Car;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context =
              new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);


      Car car1 = new Car("Toyota Tank", 55);
      Car car2 = new Car("Honda C-HR", 10);
      Car car3 = new Car("BMW X5", 7);
      Car car4 = new Car("Suzuki Wagon-R", 8);


      User user1 = new User("User1", "Lastname1", "user1@mail.ru");
      user1.setCar(car1);

      User user2 = new User("User2", "Lastname2", "user2@mail.ru");
      user2.setCar(car2);

      User user3 = new User("User3", "Lastname3", "user3@mail.ru");
      user3.setCar(car3);

      User user4 = new User("User4", "Lastname4", "user4@mail.ru");
      user4.setCar(car4);


      userService.add(user1);
      userService.add(user2);
      userService.add(user3);
      userService.add(user4);


      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println(user);
         System.out.println();
      }


      System.out.println("=== Поиск пользователя по машине ===");
      User foundUser = userService.getUserByCar("BMW X5", 7);
      if (foundUser != null) {
         System.out.println("Найден пользователь: " + foundUser);
      } else {
         System.out.println("Пользователь не найден");
      }

      context.close();
   }
}