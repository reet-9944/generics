package chitkara;

import chitkara.generics.generics_01;
import chitkara.generics.User;

public class Main {
    public static void main(String[] args) {
        var names = new generics_01<String>();
        var numbers = new generics_01<Integer>();
        var users =  new generics_01<User>();
        names.add("Reet");
        numbers.add(1);
        users.add(new User());
        System.out.println(names.get(0));
        System.out.println(numbers.get(0));
        System.out.println(users.get(0));
    }
}