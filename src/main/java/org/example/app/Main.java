package org.example.app;


import org.example.enums.LogLevelEnum;
import org.example.service.LoggingService;
import org.example.dto.UserCreateRequest;
import org.example.dto.UserCreateResponse;

public class Main {
    public static void main(String[] args) {
        LoggingService logger = new LoggingService();

        // 1-ci: uğurlu əməliyyat
        logger.log(
                LogLevelEnum.INFO,
                "CREATE",
                "admin",
                new UserCreateRequest("leyla1233", "leyla@example.com"),
                new UserCreateResponse(101, "SUCCESS"),
                null
        );

        // 2-ci: səhvli əməliyyat
        logger.log(
                LogLevelEnum.ERROR,
                "UPDATE",
                "Leyla",
                new UserCreateRequest("id=999", "bad_email_format"),
                null,
                new RuntimeException("UserNameFormatException: Invalid userName format: 'id=999',  " + "EmailFormatException: Invalid email format: 'bad_email_format'")
        );
    }
}