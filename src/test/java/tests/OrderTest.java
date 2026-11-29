package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import page_object.MainPageSamokat;
import page_object.MainPageSamokat.OrderButton;
import page_object.OrderPageSamokat;
import page_object.RentDetailsPageSamokat;
import page_object.RentDetailsPageSamokat.Color;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

class OrderTest {
    private static final DateTimeFormatter DELIVERY_DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.uuuu");

    private WebDriver driver;
    private MainPageSamokat mainPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.get("https://qa-scooter.education-services.ru/");
        driver.manage().addCookie(new Cookie("Cartoshka", "true"));
        driver.navigate().refresh();
        mainPage = new MainPageSamokat(driver);
        mainPage.waitForPageLoad();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @ParameterizedTest(name = "Кнопка {0}")
    @MethodSource("orderCases")
    void createsOrder(OrderButton button, OrderData data) {
        mainPage.clickOrderButton(button);

        OrderPageSamokat orderPage = new OrderPageSamokat(driver);
        orderPage.waitForPageLoad();
        orderPage.editFirstName(data.firstName);
        orderPage.editSecondName(data.lastName);
        orderPage.editAddress(data.address);
        orderPage.editMetroStation(data.metroStation);
        orderPage.editPhoneNumber(data.phone);
        orderPage.clickNextButton();

        RentDetailsPageSamokat rentDetails = new RentDetailsPageSamokat(driver);
        rentDetails.waitForPageLoad();
        rentDetails.editDeliveryDate(data.deliveryDate.format(DELIVERY_DATE_FORMAT));
        rentDetails.editRentPeriod(data.rentPeriod);
        rentDetails.selectColor(data.color);
        rentDetails.editComment(data.comment);
        rentDetails.clickOrder();
        rentDetails.confirmOrder();
        rentDetails.checkSuccessDialogTitle();
    }

    static Stream<Arguments> orderCases() {
        LocalDate today = LocalDate.now();
        return Stream.of(
                Arguments.of(OrderButton.HEADER, new OrderData(
                        "Иван", "Иванов", "Тестовая улица, 1", "Сокольники", "+79000000001",
                        today.plusDays(1), "сутки", Color.BLACK, "Позвоните перед доставкой")),
                Arguments.of(OrderButton.BOTTOM, new OrderData(
                        "Анна", "Петрова", "Учебный переулок, 2", "Черкизовская", "+79000000002",
                        today.plusDays(2), "двое суток", Color.GREY, "Ожидаю у подъезда"))
        );
    }

    private static final class OrderData {
        private final String firstName;
        private final String lastName;
        private final String address;
        private final String metroStation;
        private final String phone;
        private final LocalDate deliveryDate;
        private final String rentPeriod;
        private final Color color;
        private final String comment;

        private OrderData(String firstName, String lastName, String address, String metroStation, String phone,
                          LocalDate deliveryDate, String rentPeriod, Color color, String comment) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.address = address;
            this.metroStation = metroStation;
            this.phone = phone;
            this.deliveryDate = deliveryDate;
            this.rentPeriod = rentPeriod;
            this.color = color;
            this.comment = comment;
        }
    }
}
