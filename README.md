# 🚀 Mailtrap Spring Boot Starter

A professional, easy-to-use, multi-module Java library for sending emails via the [Mailtrap API](https://mailtrap.io). 

This library provides seamless auto-configuration for Spring Boot applications, as well as a pure Java core module for non-Spring projects.

---

## ✨ Features
- **Multi-Module Architecture**: Clean separation between API, Core implementation, and Spring Boot auto-configuration.
- **Spring Boot Ready**: Just add the dependency and your properties, and `@Autowired MailtrapClient` is ready to use!
- **Pure Java Support**: Can be used in standard Java applications without Spring Boot dependencies.
- **Lightweight**: Uses Java 11+ built-in `HttpClient`, no extra bloated dependencies.

---

## 📦 Installation

Since this library is hosted on GitHub, you can easily include it in your projects using **JitPack**.

### 1. Add JitPack Repository
First, add the JitPack repository to your build file:

**Maven (`pom.xml`):**
```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>
```

**Gradle (`build.gradle`):**
```gradle
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}
```

### 2. Add the Dependency
Add the Spring Boot Starter dependency to your project:

**Maven:**
```xml
<dependency>
    <groupId>com.github.AtamjonRakhimov.mailtrap-library</groupId>
    <artifactId>mailtrap-spring-boot-starter</artifactId>
    <version>1.0.0</version>
</dependency>
```

**Gradle:**
```gradle
implementation 'com.github.AtamjonRakhimov.mailtrap-library:mailtrap-spring-boot-starter:1.0.0'
```

---

## ⚙️ Configuration

Open your `application.properties` (or `application.yml`) file and add your Mailtrap Sandbox API credentials:

```properties
# Mailtrap Configuration
mailtrap.api-token=YOUR_MAILTRAP_API_TOKEN
mailtrap.inbox-id=YOUR_MAILTRAP_INBOX_ID
mailtrap.from-email=noreply@yourdomain.com
```

---

## 💻 Usage (Spring Boot)

Thanks to Spring Boot Auto-Configuration, the `MailtrapClient` bean is automatically created for you. Simply inject it into your services or controllers!

```java
import com.ombor.mailtrap.api.MailtrapClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final MailtrapClient mailtrapClient;

    // Constructor Injection
    public EmailController(MailtrapClient mailtrapClient) {
        this.mailtrapClient = mailtrapClient;
    }

    @PostMapping("/send")
    public String sendEmail(@RequestParam String to, 
                            @RequestParam String subject, 
                            @RequestParam String text) {
        
        boolean success = mailtrapClient.sendEmail(to, subject, text);
        
        if (success) {
            return "Email successfully sent to Mailtrap! 🎉";
        } else {
            return "Failed to send email. ❌";
        }
    }
}
```

---

## ☕ Usage (Pure Java / Core)

If you are NOT using Spring Boot, you can still use the core library manually:

```java
import com.ombor.mailtrap.core.MailtrapClientImpl;
import com.ombor.mailtrap.api.MailtrapClient;

public class Main {
    public static void main(String[] args) {
        MailtrapClient client = new MailtrapClientImpl(
            "YOUR_API_TOKEN", 
            "YOUR_INBOX_ID", 
            "noreply@example.com"
        );
        
        client.sendEmail("test@example.com", "Hello!", "This is a test message.");
    }
}
```

---

## 🤝 Contributing
Contributions, issues, and feature requests are welcome! 
Developed with ❤️ by Atamjon Rakhimov.
