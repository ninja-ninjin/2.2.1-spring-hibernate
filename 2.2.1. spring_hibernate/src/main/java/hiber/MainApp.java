package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.add(new User("User1", "Lastname1", "user1@mail.ru"));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru"));
      userService.add(new User("User3", "Lastname3", "user3@mail.ru"));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru"));

      User userWithCar1 = new User("UserWithCar1", "LastnameC1", "userwithcar1@mail.ru");
      userWithCar1.setCar(new Car("model1", 1));
      userService.add(userWithCar1);
      User userWithCar2 = new User("UserWithCar2", "LastnameC2", "userwithcar2@mail.ru");
      userWithCar2.setCar(new Car("model2", 2));
      userService.add(userWithCar2);
      User userWithCar3 = new User("UserWithCar3", "LastnameC3", "userwithcar3@mail.ru");
      userWithCar3.setCar(new Car("model3", 3));
      userService.add(userWithCar3);

      List<User> users = userService.listUsers();
      for (User user : users) {
         System.out.println("Id = "+user.getId());
         System.out.println("First Name = "+user.getFirstName());
         System.out.println("Last Name = "+user.getLastName());
         System.out.println("Email = "+user.getEmail());
         System.out.println("Car = "+user.getCar());
         System.out.println();
      }

      Car car = new Car("model2", 2);
      User user = userService.getUserByCar(car);
      System.out.println(user);

      context.close();
   }
}
