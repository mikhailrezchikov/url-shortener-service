import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Main - end-to-end tests")
class E2ETests {

    @Test
    @DisplayName("пользователь создаёт ссылку, просматривает её и выходит")
    void userCreatesAndViewsLinkBeforeExit() {
        String input = String.join("\n",
                "1",
                "https://example.com/e2e",
                "2",
                "2",
                "0",
                ""
        );
        var originalIn = System.in;
        PrintStream originalOut = System.out;
        var output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String consoleOutput = output.toString(StandardCharsets.UTF_8);
        assertThat(consoleOutput)
                .contains("URL SHORTENER SERVICE")
                .contains("Ссылка успешно создана!")
                .contains("Исходная ссылка: https://example.com/e2e")
                .contains("Лимит переходов: 2")
                .contains("========== МОИ ССЫЛКИ ==========")
                .contains("Переходы: 0 / 2")
                .contains("До свидания!");
    }
}
