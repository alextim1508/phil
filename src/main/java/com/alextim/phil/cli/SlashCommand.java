package com.alextim.phil.cli;

public interface SlashCommand {
    String name();
    String description();
    CommandResult call(String args);
}
