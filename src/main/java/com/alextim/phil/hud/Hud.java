package com.alextim.phil.hud;

import com.alextim.phil.agent.Agent;
import com.alextim.phil.agent.event.AgentEvent;
import com.alextim.phil.context.TokenEstimator;
import org.springframework.ai.chat.messages.Message;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Hud {

    private final MachineViewPrinter machinePrinter;
    private final Agent agent;

    private final int contextWindow;

    public Hud(MachineViewPrinter machinePrinter, Agent agent,
               @Value("${spring.ai.ollama.chat.num-ctx}") int contextWindow) {
        this.machinePrinter = machinePrinter;
        this.agent = agent;
        this.contextWindow = contextWindow;
    }

    @EventListener(ApplicationStartedEvent.class)
    public void onApplicationStarted(ApplicationStartedEvent event) {
    }

    @EventListener
    public void onTurnStarted(AgentEvent.TurnStarted event) {
        String userInput = event.userMessage();
        machinePrinter.showOrder(userInput);
        List<Message> promptMessages = agent.conversation().toPromptMessages();
        machinePrinter.showContext(promptMessages, TokenEstimator.estimate(promptMessages));
    }

    @EventListener
    public void onTurnFinished(AgentEvent.TurnFinished event) {
        machinePrinter.showTurnFinished(event.duration(), event.iteration());
    }

    @EventListener
    public void onToolCallStarted(AgentEvent.ToolCallStarted event) {
        machinePrinter.showToolCallStarted(event.description());
    }

    /** PermissionGate прислал событие о вопросе. Hud показывает сообщение; ответ читает консоль. */
    @EventListener
    public void onPermissionRequested(AgentEvent.PermissionRequested event) {
        machinePrinter.showPermissionRequested(event.toolName(), event.target(), event.reason());
    }

    /** Показывает решение по запросу доступа к инструменту. */
    @EventListener
    public void onPermissionResolved(AgentEvent.PermissionResolved event) {
        machinePrinter.showPermissionResolved(event.granted());
    }

    /** План изменился. Что прислал инструмент, то и рисуем: значки и цвета выбирает экран. */
    @EventListener
    public void onTodosUpdated(AgentEvent.TodosUpdated event) {
        machinePrinter.showTodos(event.todos());
    }

    @EventListener
    public void onToolCallFinished(AgentEvent.ToolCallFinished event) {
        machinePrinter.showToolCallFinished(event.error(), event.preview(), event.duration());
    }

    /** Разговор изменился — показываем, сколько места осталось в окне модели. */
    @EventListener
    public void onContextChanged(AgentEvent.ContextChanged event) {
        machinePrinter.showFreeSpace(event.cause(), agent.conversation().tokens(), contextWindow);
    }

    @EventListener
    public void onSubagentStarted(AgentEvent.SubagentStarted event) {
        machinePrinter.showSubagentStarted(event.description());
    }

    @EventListener
    public void onSubagentFinished(AgentEvent.SubagentFinished event) {
        machinePrinter.showSubagentFinished(event.reportChars(), event.elapsed());
    }

    @EventListener
    public void onTurnLimitReached(AgentEvent.TurnLimitReached event) {
        machinePrinter.showTurnLimitReached(event.maxTurns());
    }

    @EventListener
    public void onRepeatedCallBlocked(AgentEvent.RepeatedCallBlocked event) {
        machinePrinter.showRepeatedCallBlocked(event.toolName(), event.callCount());
    }
}
