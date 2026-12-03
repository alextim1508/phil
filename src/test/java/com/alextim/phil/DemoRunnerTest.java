package com.alextim.phil;

import com.alextim.phil.agent.Agent;
import com.alextim.phil.cli.Repl;
import org.junit.jupiter.api.Test;
import org.springframework.boot.DefaultApplicationArguments;

import java.io.IOException;

import static org.mockito.Mockito.*;

class DemoRunnerTest {

    private final Agent agent = mock(Agent.class);
    private final Repl repl = mock(Repl.class);
    private final DemoRunner runner = new DemoRunner(agent, repl);

    @Test
    void passesPromptWithoutSpringOptions() throws IOException {
        runner.run(new DefaultApplicationArguments("--prompt=Прочитай README.md", "--harness.agent.max-turns=5"));
        verify(agent).run("Прочитай README.md");
        verifyNoInteractions(repl);
    }

    @Test
    void acceptsPositionalPrompt() throws IOException {
        runner.run(new DefaultApplicationArguments("Сколько", "будет 2 + 2?"));
        verify(agent).run("Сколько будет 2 + 2?");
    }

    @Test
    void startsConsoleWithoutTask() throws IOException {
        runner.run(new DefaultApplicationArguments("--harness.agent.max-turns=5"));
        verify(repl).run();
        verifyNoInteractions(agent);
    }

    @Test
    void doesNotCallModelWithBlankPrompt() throws IOException {
        runner.run(new DefaultApplicationArguments("--prompt=   "));
        verifyNoInteractions(agent, repl);
    }
}
