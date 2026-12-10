package com.sabre.profilesui.qa;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.UUID;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class BasicTests {
    private static final String BASE_URL = System.getProperty("uiBaseUrl", "http://localhost:3000");

    @Test
    public void bookingFlowSubmitsValidReservation() {
        String atkToken = System.getProperty("atkToken");
        Assert.assertNotNull(atkToken, "Provide the ATK token with -DatkToken=<token>");

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            try {
                Page page = browser.newPage();
                page.navigate(BASE_URL);
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Login")).click();
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ATK Token")).fill(atkToken);
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
                page.locator(".leaflet-container").click(new Locator.ClickOptions().setPosition(200, 200));
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Order")).first().click();

                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("First name")).fill("First");
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Last name")).fill("Last");
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Birth Date")).fill("1990-01-01");
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Email"))
                        .fill("test-" + UUID.randomUUID() + "@example.com");
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Start Date"))
                        .fill(LocalDate.now().plusDays(10).toString());
                page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("End Date"))
                        .fill(LocalDate.now().plusDays(15).toString());
                page.getByRole(AriaRole.SPINBUTTON, new Page.GetByRoleOptions().setName("Number Of Guests")).fill("2");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();

                page.waitForURL("**/bookings");
                assertThat(page.getByText("Bookings")).isVisible();
            } finally {
                browser.close();
            }
        }
    }

    @Test
    public void homePageShowsNoResultsBeforeSearching() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            try {
                Page page = browser.newPage();
                page.navigate(BASE_URL);

                assertThat(page.getByText("No results found. Click on map to select different location.")).isVisible();
            } finally {
                browser.close();
            }
        }
    }

    @Test
    public void futureBirthDateIsRejectedInReservationForm() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            try {
                Page page = browser.newPage();
                mockHotelDetails(page);
                page.navigate(BASE_URL + "/form/test-hotel");
                fillReservation(page, LocalDate.now().plusYears(5).toString(),
                        LocalDate.now().plusDays(10).toString(), LocalDate.now().plusDays(15).toString());
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();

                assertThat(page.getByText("Birth date must be in the past")).isVisible();
                Assert.assertFalse(page.url().endsWith("/bookings"));
            } finally {
                browser.close();
            }
        }
    }

    @Test
    public void endDateBeforeStartDateIsRejectedInReservationForm() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            try {
                Page page = browser.newPage();
                mockHotelDetails(page);
                page.navigate(BASE_URL + "/form/test-hotel");
                fillReservation(page, "1990-01-01",
                        LocalDate.now().plusDays(10).toString(), LocalDate.now().plusDays(5).toString());
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();

                assertThat(page.getByText("End date must be after start date")).isVisible();
                Assert.assertFalse(page.url().endsWith("/bookings"));
            } finally {
                browser.close();
            }
        }
    }

    private static void fillReservation(Page page, String birthDate, String startDate, String endDate) {
        page.locator("input[name='firstName']").fill("Test");
        page.locator("input[name='lastName']").fill("User");
        page.locator("input[name='birthDate']").fill(birthDate);
        page.locator("input[name='email']").fill("test@example.com");
        page.locator("input[name='startDate']").fill(startDate);
        page.locator("input[name='endDate']").fill(endDate);
        page.locator("input[name='numberOfGuests']").fill("2");
    }

    private static void mockHotelDetails(Page page) {
        page.route("**/v4.0.0/get/hoteldescriptiveinfo", route -> route.fulfill(
                new Route.FulfillOptions()
                        .setStatus(200)
                        .setContentType("application/json")
                        .setBody("""
                                {"GetHotelDescriptiveInfoRS":{"HotelDescriptiveInfos":{"HotelDescriptiveInfo":{
                                  "HotelInfo":{"HotelName":"Test Hotel"}
                                }}}}
                                """)));
    }
}
