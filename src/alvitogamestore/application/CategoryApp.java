package alvitogamestore.application;

import alvitogamestore.data.Category;

public class CategoryApp {
    public static void main(String[] args) {
        Category category = new Category();
        category.setId("1");
        category.setId(null);
        System.out.println(category.getId());
        category.setExpensive(false);
        System.out.println(category.isExpensive());
    }
}
