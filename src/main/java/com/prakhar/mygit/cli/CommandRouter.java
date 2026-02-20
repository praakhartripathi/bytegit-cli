package com.prakhar.mygit.cli;

import com.prakhar.mygit.commands.*;
import java.util.Arrays;

public class CommandRouter {

    public void route(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        String command = args[0];
        String[] commandArgs = Arrays.copyOfRange(args, 1, args.length);

        try {
            switch (command) {
                case "init":
                    new InitCommand().execute();
                    break;
                case "add":
                    new AddCommand().execute(commandArgs);
                    break;
                case "commit":
                    new CommitCommand().execute(commandArgs);
                    break;
                case "push":
                    new PushCommand().execute(commandArgs);
                    break;
                case "status":
                    new StatusCommand().execute();
                    break;
                case "clone":
                    new CloneCommand().execute(commandArgs);
                    break;
                case "mv":
                    new MoveCommand().execute(commandArgs);
                    break;
                case "rm":
                    new RemoveCommand().execute(commandArgs);
                    break;
                case "reset":
                    new ResetCommand().execute(commandArgs);
                    break;
                case "branch":
                    new BranchCommand().execute(commandArgs);
                    break;
                case "checkout":
                    new CheckoutCommand().execute(commandArgs);
                    break;
                case "switch":
                    new SwitchCommand().execute(commandArgs);
                    break;
                case "diff":
                    new DiffCommand().execute(commandArgs);
                    break;
                case "show":
                    new ShowCommand().execute(commandArgs);
                    break;
                case "log":
                    new LogCommand().execute(commandArgs);
                    break;
                case "blame":
                    new BlameCommand().execute(commandArgs);
                    break;
                case "restore":
                    new RestoreCommand().execute(commandArgs);
                    break;
                case "clean":
                    new CleanCommand().execute(commandArgs);
                    break;
                case "stash":
                    new StashCommand().execute(commandArgs);
                    break;
                case "rebase":
                    new RebaseCommand().execute(commandArgs);
                    break;
                case "reflog":
                    new ReflogCommand().execute(commandArgs);
                    break;
                case "merge":
                    new MergeCommand().execute(commandArgs);
                    break;
                case "cherry-pick":
                    new CherryPickCommand().execute(commandArgs);
                    break;
                case "remote":
                    new RemoteCommand().execute(commandArgs);
                    break;
                case "fetch":
                    new FetchCommand().execute(commandArgs);
                    break;
                case "pull":
                    new PullCommand().execute(commandArgs);
                    break;
                case "config":
                    new ConfigCommand().execute(commandArgs);
                    break;
                default:
                    System.out.println("Unknown command: " + command);
                    printUsage();
            }
        } catch (Exception e) {
            System.err.println("Error executing command: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void printUsage() {
        System.out.println("Usage: mygit <command> [args]");
        System.out.println("Commands:");
        System.out.println("  init      Initialize a new repository");
        System.out.println("  add       Add file contents to the index");
        System.out.println("  commit    Record changes to the repository");
        System.out.println("  push      Update remote refs along with associated objects");
        System.out.println("  status    Show the working tree status");
        System.out.println("  clone     Clone a repository into a new directory");
        System.out.println("  mv        Move or rename a file, a directory, or a symlink");
        System.out.println("  rm        Remove files from the working tree and from the index");
        System.out.println("  reset     Reset current HEAD to the specified state");
        System.out.println("  branch    List, create, or delete branches");
        System.out.println("  checkout  Switch branches or restore working tree files");
        System.out.println("  switch    Switch branches");
        System.out.println("  diff      Show changes between commits, commit and working tree, etc");
        System.out.println("  show      Show various types of objects");
        System.out.println("  log       Show commit logs");
        System.out.println("  blame     Show what revision and author last modified each line of a file");
        System.out.println("  restore   Restore working tree files");
        System.out.println("  clean     Remove untracked files from the working tree");
        System.out.println("  stash     Stash the changes in a dirty working directory away");
        System.out.println("  rebase    Reapply commits on top of another base tip");
        System.out.println("  reflog    Manage reflog information");
        System.out.println("  merge     Join two or more development histories together");
        System.out.println("  cherry-pick Apply the changes introduced by some existing commits");
        System.out.println("  remote    Manage set of tracked repositories");
        System.out.println("  fetch     Download objects and refs from another repository");
        System.out.println("  pull      Fetch from and integrate with another repository or a local branch");
        System.out.println("  config    Get and set repository or global options");
    }
}