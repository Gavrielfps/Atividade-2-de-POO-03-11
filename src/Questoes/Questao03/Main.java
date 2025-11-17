package Questoes.Questao03;

import static Questoes.Questao03.User.getTotalUsers;

public class Main {
    public static void main(String[] args){
        User user1 = new User("João", "joao@gmail.com");
        User user2 = new User("Maria", "maria@gmail.com");
        User user3 = new User("Pedro", "pedro@gmail.com");

        System.out.println("Total de usuários: " + User.getTotalUsers());
        System.out.println("User1 ID: " + user1.getId());
        System.out.println("Email válido? " + User.isValidEmail("teste@email.com"));
    }
}
