package com.magento.pages.components;

import com.magento.drivers.GUIDriver;
import com.magento.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponents {
    private final GUIDriver driver;

    public NavigationBarComponents(GUIDriver driver) {
        this.driver = driver;
    }

    private final By AccountButton = By.xpath("//div//a[@class='skip-link skip-account']");
    private final By CartButton = By.xpath("//div//a[@class='skip-link skip-cart  no-count']");
    private final By MyAccountButton = By.xpath("//div[@id='header-account']//div//ul//li[.='My Account']");
    private final By MyWishlistButton = By.xpath("//div[@id='header-account']//div//ul//li[.='My Wishlist']");
    private final By MyCartButton = By.xpath("//div[@id='header-account']//div//ul//li[.='My Cart']");
    private final By CheckOutButton = By.xpath("//div[@id='header-account']//div//ul//li[.='Checkout']");
    private final By RegisterButton = By.xpath("//div[@id='header-account']//div//ul//li[.='Register']");
    private final By LoginButton = By.xpath("//div[@id='header-account']//div//ul//li[.='Log In']");


    @Step("Navigate to home page")
    public NavigationBarComponents Navigation (){
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb"));
        return this;
    }

    @Step("Click on Account button")
    public NavigationBarComponents Account(){
        driver.element().click(AccountButton);
        return this;
    }

    @Step("Click on CartButton")
    public NavigationBarComponents Cart(){
        driver.element().click(CartButton);
        return this;
    }

    @Step("click on My Account button")
    public NavigationBarComponents MyAccount(){
        driver.element().click(MyAccountButton);
        return this;
    }
    @Step("Click on My Wishlist button")
    public NavigationBarComponents MyWishlist(){
        driver.element().click(MyWishlistButton);
        return this;
    }
    @Step("Click on My Cart button")
    public NavigationBarComponents MyCart(){
        driver.element().click(MyCartButton);
        return this;
    }

    @Step("Click on Checkout button")
    public NavigationBarComponents CheckOut(){
        driver.element().click(CheckOutButton);
        return this;
    }
    @Step("Click on Register button")
    public NavigationBarComponents Register(){
        driver.element().click(RegisterButton);
        return this;
    }
    @Step("Click on Log In button")
    public NavigationBarComponents SignIn(){
        driver.element().click(LoginButton);
        return this;
    }

}
