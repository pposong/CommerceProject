package commerceProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CommerceSystem {

    private List<Category> categories;
    private Scanner sc = new Scanner(System.in);

    public CommerceSystem(List<Category> categories) {
        this.categories = categories;
    }

    public void start() {

        boolean run = true;
        while (run) {

            showMainMenu();

            int categoryChoice = sc.nextInt();

            if (categoryChoice == 0) {
                System.out.println("커머스 플랫폼을 종료합니다.");
                run = false;
            } else if (categoryChoice >= 1 && categoryChoice <= categories.size()) {
                showCategoryProducts(categoryChoice - 1);
            } else {
                System.out.println("잘못된 입력입니다. 다시 선택해주세요.");
                System.out.println(" ");
            }
        }
    }

    private void showMainMenu() {
        System.out.println("[ 실시간 커머스 플랫폼 메인 ]");

        for (int categorycount = 0; categorycount < categories.size(); categorycount++) {
            Category category = categories.get(categorycount);
            System.out.println(categorycount + 1 + ". " + category.getName());
        }

        System.out.println("0. 종료      | 프로그램 종료");
    }

    private void showCategoryProducts(int categoryIndex) {

        Category category = categories.get(categoryIndex);

        List<Product> products = category.getProducts();

        boolean productRun = true;
        while (productRun) {
            System.out.println(" ");
            System.out.println("[ " + category.getName() + " 카테고리 ]");
            for (int electroniscount = 0; electroniscount < products.size(); electroniscount++) {
                Product product = products.get(electroniscount);
                System.out.print(electroniscount + 1 + ". ");
                product.printInfo();
            }
            System.out.println("0. 뒤로가기");

            int productChoice = sc.nextInt();

            if (productChoice == 0) {
                return;
            } else if (productChoice >= 1 && productChoice <= products.size()) {
                Product selectedProduct = products.get(productChoice - 1);

                System.out.printf("선택한 상품 : %s | %,d원 | %s | 재고: %d개 \n", selectedProduct.getName(), selectedProduct.getPrice(), selectedProduct.getDescription(), selectedProduct.getStock());
            } else {
                System.out.println("잘못된 입력입니다. 다시 선택해주세요.");
                System.out.println(" ");
            }
        }


    }

}