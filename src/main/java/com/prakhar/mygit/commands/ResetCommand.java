package com.prakhar.mygit.commands;

import com.prakhar.mygit.core.GitExecutor;

public class ResetCommand {

    public void execute(String[] args) {
        try {
            // Construct the command: git reset [args]
            String[] cmd = new String[args.length + 2];
            cmd[0] = "git";
            cmd[1] = "reset";
            System.arraycopy(args, 0, cmd, 2, args.length);
            
            GitExecutor.run(cmd);
        } catch (Exception e) {
            System.err.println("Error executing reset command: " + e.getMessage());
        }
    }
}