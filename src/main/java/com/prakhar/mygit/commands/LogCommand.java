package com.prakhar.mygit.commands;

import com.prakhar.mygit.core.GitExecutor;

public class LogCommand {
    public void execute(String[] args) {
        try {
            String[] cmd = new String[args.length + 2];
            cmd[0] = "git";
            cmd[1] = "log";
            System.arraycopy(args, 0, cmd, 2, args.length);
            GitExecutor.run(cmd);
        } catch (Exception e) {
            System.err.println("Error executing log command: " + e.getMessage());
        }
    }
}