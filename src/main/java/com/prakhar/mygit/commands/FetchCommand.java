package com.prakhar.mygit.commands;

import com.prakhar.mygit.core.GitExecutor;

public class FetchCommand {
    public void execute(String[] args) {
        try {
            String[] cmd = new String[args.length + 2];
            cmd[0] = "git";
            cmd[1] = "fetch";
            System.arraycopy(args, 0, cmd, 2, args.length);
            GitExecutor.run(cmd);
        } catch (Exception e) {
            System.err.println("Error executing fetch command: " + e.getMessage());
        }
    }
}