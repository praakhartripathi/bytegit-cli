#!/bin/bash

# 1. Build the project
echo "🔨 Building project..."
mvn clean package -q -DskipTests

JAR_PATH="target/mygit-cli-1.0-SNAPSHOT.jar"

if [ ! -f "$JAR_PATH" ]; then
    echo "❌ Build failed! Could not find $JAR_PATH"
    exit 1
fi

echo "✅ Build successful."

# 2. Setup a temporary test directory
TEST_DIR="temp_test_repo"
rm -rf "$TEST_DIR"
mkdir "$TEST_DIR"
cd "$TEST_DIR"

echo ""
echo "========================================"
echo "🧪 TESTING: mygit init"
echo "========================================"

# Run your java program
java -jar "../$JAR_PATH" init

# Verify .mygit exists
if [ -d ".mygit" ]; then
    echo "✅ SUCCESS: .mygit folder created!"
else
    echo "❌ FAILURE: .mygit folder was NOT created."
fi

echo ""
echo "========================================"
echo "🧪 TESTING: mygit status"
echo "========================================"
echo "ℹ️  Initializing real git temporarily to test wrapper commands..."
git init -q
touch test_file.txt
echo "Hello World" > test_file.txt

java -jar "../$JAR_PATH" status

echo ""
echo "========================================"
echo "🧪 TESTING: mygit add <file>"
echo "========================================"

# Run add command
java -jar "../$JAR_PATH" add test_file.txt

# Check if file is staged
if git diff --cached --name-only | grep -q "test_file.txt"; then
    echo "✅ SUCCESS: test_file.txt was staged!"
else
    echo "❌ FAILURE: test_file.txt was NOT staged."
fi

echo ""
echo "========================================"
echo "🧪 TESTING: mygit commit -m 'message'"
echo "========================================"

# Run commit command
java -jar "../$JAR_PATH" commit -m "Initial commit"

# Verify commit exists
if git log -1 --pretty=%B | grep -q "Initial commit"; then
    echo "✅ SUCCESS: Commit was created with correct message!"
else
    echo "❌ FAILURE: Commit was NOT created."
fi

echo ""
echo "========================================"
echo "🧪 TESTING: mygit branch (Create and List)"
echo "========================================"

# Create a new branch
java -jar "../$JAR_PATH" branch new-feature

# List branches and check if new-feature exists
if java -jar "../$JAR_PATH" branch | grep -q "new-feature"; then
    echo "✅ SUCCESS: Branch 'new-feature' created and listed!"
else
    echo "❌ FAILURE: Branch 'new-feature' not found."
fi

echo ""
echo "========================================"
echo "🧪 TESTING: mygit checkout (Switch Branch)"
echo "========================================"

# Switch to new branch
java -jar "../$JAR_PATH" checkout new-feature

# Verify we are on the new branch
if git branch --show-current | grep -q "new-feature"; then
    echo "✅ SUCCESS: Switched to branch 'new-feature'!"
else
    echo "❌ FAILURE: Failed to switch branch."
fi

echo ""
echo "========================================"
echo "🧪 TESTING: mygit log"
echo "========================================"

# Check log
if java -jar "../$JAR_PATH" log --oneline | grep -q "Initial commit"; then
    echo "✅ SUCCESS: Log shows the initial commit!"
else
    echo "❌ FAILURE: Log command failed."
fi

echo ""
echo "========================================"
echo "🎉 Test Complete"
echo "========================================"

# Cleanup
cd ..
rm -rf "$TEST_DIR"