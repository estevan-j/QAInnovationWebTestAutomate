package com.nttdata.page;

import org.openqa.selenium.By;

public class CategoryPage {

    public static By categoriaSubMenu = By.cssSelector("ul.category-sub-menu");

    public static By subcategoriaLinkByText(String subcategoria) {
        return By.cssSelector("ul.category-sub-menu a[href*='" + subcategoria + "']");
    }
}
