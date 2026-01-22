package commerceProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        List<Product> electronicsproducts = new ArrayList<>();
        Category electronics = new Category("전자제품", electronicsproducts);

        Product galaxyS25 = new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 100);
        Product iphone16 = new Product("iphone 16", 135000, "Apple의 최신 스마트폰", 100);
        Product macbookpro = new Product("MacBook Prro", 2400000, "M3 칩셋이 탑재된 노트북", 100);
        Product airpodspro = new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 100);

        electronicsproducts.add(galaxyS25);
        electronicsproducts.add(iphone16);
        electronicsproducts.add(macbookpro);
        electronicsproducts.add(airpodspro);

        List<Product> clothingproducts = new ArrayList<>();
        Category clothing = new Category("의류", clothingproducts);

        Product hoodie = new Product("고양이후드티", 30000, "귀여운 고양이 후드티", 100);
        Product onepiece = new Product("고양이원피스", 50000, "귀여운 고양이 원피스", 100);

        clothingproducts.add(hoodie);
        clothingproducts.add(onepiece);

        List<Product> foodproducts = new ArrayList<>();
        Category food = new Category("식품", foodproducts);

        Product cookie1 = new Product("두쫀쿠", 9000, "두바이 쫀뜩 쿠키", 100);
        Product cookie2 = new Product("두딱강", 9500, "안성재가 만든 두바이 딱딱 강정", 100);

        foodproducts.add(cookie1);
        foodproducts.add(cookie2);

        List<Category> categories = new ArrayList<>();
        categories.add(electronics);
        categories.add(clothing);
        categories.add(food);

        CommerceSystem system = new CommerceSystem(categories);
        system.start();
    }
}
