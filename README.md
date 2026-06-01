# RPA Java — Nível Pleno (Framework Selenium)

Mesmo bot do projeto Junior, agora **profissional**: Page Object Pattern, logger estruturado, configuração externa, screenshots em falha, testes JUnit.

É o nível que **passa em code review** num time sênior — sem ser overengineered.

## O que esse nível adiciona em relação ao Junior

| Tópico | Junior | Pleno |
|---|---|---|
| Estrutura | 1 arquivo `main` | `core/`, `pages/`, `bots/` |
| Locators | Inline na lógica | Em `LoginPage`, `InventoryPage` |
| Wait | `WebDriverWait` no main | Helper `WaitHelpers` reutilizável |
| Logs | `System.out.println` | SLF4J + Logback JSON |
| Config | Constantes no código | `application.properties` + `${ENV_VAR:default}` |
| Erros | `try/catch` genérico | Screenshot + page source automático em falha |
| Testes | nenhum | JUnit 5 com AssertJ |

## O que esse nível **ainda não** tem (vai pro Senior)

- Spring Boot
- Fila assíncrona / workers paralelos
- Persistência (banco)
- API REST
- Retry policies (Resilience4j)
- Métricas Micrometer
- Docker

## Stack

- Java 21
- Selenium 4.20+ + WebDriverManager
- SLF4J 2 + Logback + `logstash-logback-encoder` (JSON pra ELK/Loki)
- JUnit 5 + AssertJ
- Maven 3.9

## Como rodar

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.exemplo.rpa.bots.SauceDemoBot"

# headless em CI:
HEADLESS=true mvn exec:java -Dexec.mainClass="com.exemplo.rpa.bots.SauceDemoBot"

# testes:
mvn test
```

## Estrutura

```
src/main/java/com/exemplo/rpa/
├── core/
│   ├── BrowserFactory.java     Cria ChromeDriver com opts padrao
│   ├── WaitHelpers.java        untilVisible, untilClickable, untilUrlContains
│   └── ScreenshotOnFail.java   Helper que tira print e salva HTML em runs/
├── pages/
│   ├── LoginPage.java          Page Object do login
│   └── InventoryPage.java      Page Object da lista de produtos
└── bots/
    └── SauceDemoBot.java       Orquestra LoginPage + InventoryPage
src/main/resources/
├── application.properties      Config externa (URL, user, pass, headless)
└── logback.xml                 JSON logger
src/test/java/com/exemplo/rpa/
└── LoginPageTest.java          JUnit 5 com AssertJ
```

## Page Object — exemplo

```java
public class LoginPage {
    private final WebDriver driver;
    private static final By USER  = By.id("user-name");
    private static final By PASS  = By.id("password");
    private static final By LOGIN = By.id("login-button");

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public InventoryPage loginAs(String user, String password) {
        WaitHelpers.untilVisible(driver, USER, 10).sendKeys(user);
        driver.findElement(PASS).sendKeys(password);
        driver.findElement(LOGIN).click();
        WaitHelpers.untilUrlContains(driver, "/inventory.html", 10);
        return new InventoryPage(driver);
    }
}
```

**Por que isso vale**: quando o time muda o `id` do botão de login pra `data-test='login-button'`, você atualiza **um lugar** (`LoginPage`) e todos os bots e testes que usam continuam passando.

## Screenshots em falha

`ScreenshotOnFail.execute(bot, action)` envolve o bot inteiro: se algo dá errado, salva em `runs/2025-05-15T14-22-11_sauce_demo/` o `screenshot.png` + `page_source.html` + `error.txt`. Útil pra debugar produção sem reproduzir local.

## Próximo passo

Quando dominar isso, vá pro **Senior** (`rpa-java-senior-spring-boot`) — lá o bot vira microsserviço Spring Boot com fila, workers paralelos e API REST.
