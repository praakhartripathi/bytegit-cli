package com.prakhar.mygit.commands;

import java.io.File;
import java.io.IOException;

public class InitCommand {

    public void execute() {
        File gitDir = new File(".mygit");
        
        if (gitDir.exists()) {
            System.out.println("Git repository already initialized.");
            return;
        }

        if (!gitDir.mkdir()) {
            System.err.println("Failed to create .mygit directory.");
            return;
        }

        File objectsDir = new File(gitDir, "objects");
        File commitsDir = new File(gitDir, "commits");
        File headFile = new File(gitDir, "HEAD");

        boolean objectsCreated = objectsDir.mkdir();
        boolean commitsCreated = commitsDir.mkdir();
        boolean headCreated = false;
        
        try {
            headCreated = headFile.createNewFile();
        } catch (IOException e) {
            System.err.println("Error creating HEAD file: " + e.getMessage());
        }

        if (objectsCreated && commitsCreated && headCreated) {
            System.out.println("Initialized empty mygit repository in " + gitDir.getAbsolutePath());
        } else {
            System.err.println("Failed to initialize some directories or files.");
        }
    }
}