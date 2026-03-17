package com.nttdata.page;

import org.openqa.selenium.By;

public class HomePage {

    public static By logo = By.cssSelector("#_desktop_logo img.logo");

    public static By categoriaLinkByText(String categoria) {
        return By.cssSelector("a.dropdown-item[href*='" + categoria + "'][data-depth='0']");
    }
}
