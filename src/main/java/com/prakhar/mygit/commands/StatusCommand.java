package com.prakhar.mygit.commands;

import com.prakhar.mygit.core.GitExecutor;

public class StatusCommand {

    public void execute() {
        try {
            GitExecutor.run("git", "status");
        } catch (Exception e) {
            System.err.println("Error executing status command: " + e.getMessage());
        }
    }
}