package Questoes.Questao03;

public class User{
    private static int totalUsers = 0;
    public static int nextId = 0;
    private int id = 0;
    private String nome;
    private static String email;

    public User(String nome, String email){
        totalUsers++;
        this.id = totalUsers;
        this.nome = nome;
        this.email = email;
    }
    public int getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }

    public static int getTotalUsers(){
        return totalUsers;
    }

    public static boolean isValidEmail(String mail){
        if(email == null || email.isEmpty()){
            return false;
        }
        return false;
    }
}
