# MyGit CLI

A custom Git command-line interface built with Java. This tool wraps standard Git commands and provides a foundation for building custom Git implementations.

## 🚀 Features

MyGit supports a wide range of Git commands, including:

- **Repository Management**: `init`, `clone`, `remote`, `config`
- **Staging & Committing**: `add`, `commit`, `status`, `reset`, `rm`, `mv`, `restore`, `clean`
- **Branching & Merging**: `branch`, `checkout`, `switch`, `merge`, `rebase`, `cherry-pick`, `stash`
- **Inspection & History**: `log`, `show`, `diff`, `blame`, `reflog`
- **Remote Sync**: `fetch`, `pull`, `push`

## 🛠 Installation

1.  **Build the project**:
    ```bash
    mvn clean package
    ```

2.  **Create an alias (Optional)**:
    Add the following to your `.bashrc` or `.zshrc` to run `mygit` from anywhere:
    ```bash
    alias mygit='java -jar /path/to/mygit-cli/target/mygit-cli-1.0-SNAPSHOT.jar'
    ```

## 📖 Usage

Run commands just like you would with Git:

```bash
# Initialize a new repository
mygit init

# Add files
mygit add .

# Commit changes
mygit commit -m "Initial commit"

# Create and switch branches
mygit branch feature-branch
mygit checkout feature-branch

# Push to remote
mygit push origin feature-branch
```

## 🏗 Architecture

The project follows a clean, modular architecture:

- **`com.prakhar.mygit.cli.CommandRouter`**: Parses arguments and routes commands to the appropriate handler.
- **`com.prakhar.mygit.commands.*`**: Individual classes for each command (e.g., `InitCommand`, `CommitCommand`), implementing the specific logic.
- **`com.prakhar.mygit.core.GitExecutor`**: A utility class that handles the execution of system processes (wrapping the native `git` binary).

## 🧪 Testing

Run the included test script to verify functionality:

```bash
./test_commands.sh
```

## 📝 License

This project is open-source and available under the MIT License.
