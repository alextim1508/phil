package com.alextim.phil;

import com.alextim.phil.agent.Agent;
import com.alextim.phil.cli.Repl;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

/** Запускает диалог в терминале или выполняет задание из командной строки. */
@Component
@Profile("!test")
public class DemoRunner implements ApplicationRunner {

    private final Agent agent;
    private final Repl repl;

    public DemoRunner(Agent agent, Repl repl) {
        this.agent = agent;
        this.repl = repl;
    }

    @Override
    public void run(ApplicationArguments args) throws IOException {
        List<String> prompts = args.getOptionValues("prompt");
        if (prompts == null && args.getNonOptionArgs().isEmpty()) {
            repl.run();
            return;
        }
        String prompt = prompts == null
                ? String.join(" ", args.getNonOptionArgs())
                : String.join("\n", prompts);
        if (prompt.isBlank()) {
            System.out.println("Использование: java -jar build/libs/phil.jar --prompt=\"Ваше задание\"");
            return;
        }
        System.out.println(agent.run(prompt));
    }
}
