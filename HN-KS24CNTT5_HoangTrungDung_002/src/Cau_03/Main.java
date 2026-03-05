package Cau_03;

public class Main {
    public static void main(String[] args) {
        Cau_03 cau03 = new Cau_03();
        System.out.println(cau03.isValid("{[()]}"));
        System.out.println(cau03.isValid("{[(])}"));
        System.out.println(cau03.isValid("((()))"));
        System.out.println(cau03.isValid("()["));
    }
}
