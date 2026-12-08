package com.alextim.phil.cli;

import com.alextim.phil.agent.Agent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@ExtendWith(OutputCaptureExtension.class)
class ReplTest {

    @Test
    void showsWelcomeOnceBeforeFirstPrompt(CapturedOutput output) throws IOException {
        var input = new BufferedReader(new StringReader("\n/exit\n"));
        var repl = new Repl(mock(Agent.class), input, new CommandRegistry(List.of(new ExitCommand())));

        repl.run();

        String header = "Phil — помощник в терминале.";
        assertThat(output.getOut())
                .startsWith(header + System.lineSeparator() + "Работает с языковой моделью (LLM) через Ollama.")
                .containsOnlyOnce(header)
                .containsSubsequence("/help", "/exit", "Введите вопрос", "> ")
                .endsWith("Сеанс завершён." + System.lineSeparator());
    }
}
