# 📦 Installation Guide for Java & Maven

This guide will help you install Java JDK and Maven to run the Java JavaFX GUI.

---

## Step 1: Install Java JDK

### Windows

1. **Download Java JDK**:
   - Go to: https://adoptium.net/
   - Click "Latest LTS Release" (Java 17 or 21 recommended)
   - Choose: **Windows** → **x64** → **.msi installer**

2. **Install**:
   - Run the downloaded `.msi` file
   - Click "Next" through the installer
   - ✅ Check "Set JAVA_HOME variable"
   - ✅ Check "Add to PATH"
   - Complete installation

3. **Verify Installation**:
   Open Command Prompt and run:
   ```bash
   java -version
   javac -version
   ```
   
   You should see output like:
   ```
   openjdk version "17.0.8" 2023-07-18
   ```

### Linux (Ubuntu/Debian)

```bash
# Update package list
sudo apt update

# Install OpenJDK 17
sudo apt install openjdk-17-jdk -y

# Verify installation
java -version
javac -version
```

### macOS

```bash
# Using Homebrew
brew install openjdk@17

# Add to PATH
echo 'export PATH="/usr/local/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# Verify installation
java -version
javac -version
```

---

## Step 2: Install Apache Maven

### Windows

1. **Download Maven**:
   - Go to: https://maven.apache.org/download.cgi
   - Download: **apache-maven-3.9.x-bin.zip** (Binary zip archive)

2. **Extract**:
   - Extract the zip file to: `C:\Program Files\Apache\maven`
   - Your path should look like: `C:\Program Files\Apache\maven\apache-maven-3.9.x`

3. **Add to PATH**:
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Under "System variables", find "Path"
   - Click "Edit" → "New"
   - Add: `C:\Program Files\Apache\maven\apache-maven-3.9.x\bin`
   - Click "OK" on all dialogs

4. **Create MAVEN_HOME** (Optional but recommended):
   - In "Environment Variables" → "System variables"
   - Click "New"
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\Program Files\Apache\maven\apache-maven-3.9.x`
   - Click "OK"

5. **Verify Installation**:
   Open **NEW** Command Prompt and run:
   ```bash
   mvn -version
   ```
   
   You should see:
   ```
   Apache Maven 3.9.x
   Java version: 17.0.8
   ```

### Linux (Ubuntu/Debian)

```bash
# Install Maven
sudo apt update
sudo apt install maven -y

# Verify installation
mvn -version
```

### macOS

```bash
# Using Homebrew
brew install maven

# Verify installation
mvn -version
```

---

## Step 3: Verify Everything Works

1. **Check Java**:
   ```bash
   java -version
   javac -version
   ```
   ✅ Both should show version 11 or higher

2. **Check Maven**:
   ```bash
   mvn -version
   ```
   ✅ Should show Maven version and Java home

3. **Check JAVA_HOME** (Windows):
   ```bash
   echo %JAVA_HOME%
   ```
   Should show Java installation path like:
   ```
   C:\Program Files\Eclipse Adoptium\jdk-17.0.8.101-hotspot
   ```

4. **Check JAVA_HOME** (Linux/Mac):
   ```bash
   echo $JAVA_HOME
   ```

---

## Step 4: Run the Hospital Management System

Now you're ready to run the application!

### Terminal 1: Start Backend
```bash
cd hospital-management-system
run-backend.bat     # Windows
./run-backend.sh    # Linux/Mac
```

### Terminal 2: Start Java GUI
```bash
cd hospital-management-system
run-java.bat        # Windows
./run-java.sh       # Linux/Mac
```

---

## 🐛 Troubleshooting

### "java is not recognized as an internal or external command"

**Solution**:
1. Restart your Command Prompt/Terminal after installation
2. Verify JAVA_HOME is set correctly
3. Verify Java bin folder is in PATH
4. Try running from a NEW terminal window

### "mvn is not recognized as an internal or external command"

**Solution**:
1. Verify Maven is extracted to correct location
2. Verify Maven bin folder is added to PATH
3. Restart Command Prompt
4. Check path: `C:\Program Files\Apache\maven\apache-maven-3.9.x\bin`

### "JAVA_HOME is set to an invalid directory"

**Solution**:
1. Open Environment Variables
2. Check JAVA_HOME points to JDK folder (not bin folder)
3. Example correct path:
   - ✅ `C:\Program Files\Java\jdk-17`
   - ❌ `C:\Program Files\Java\jdk-17\bin`

### Maven shows "Plugin execution not covered by lifecycle configuration"

**Solution**: This is just a warning, ignore it or run:
```bash
mvn clean install -U
```

---

## 📚 Additional Resources

- **Java Documentation**: https://docs.oracle.com/en/java/javase/17/
- **Maven Guide**: https://maven.apache.org/guides/getting-started/
- **JavaFX Documentation**: https://openjfx.io/

---

## ✅ Quick Verification Checklist

Before running the application, verify:

- [ ] Java JDK 11+ installed
- [ ] `java -version` works
- [ ] `javac -version` works
- [ ] Maven 3.6+ installed
- [ ] `mvn -version` works
- [ ] JAVA_HOME environment variable set (Windows)
- [ ] Java bin folder in PATH
- [ ] Maven bin folder in PATH

If all checkboxes are ✅, you're ready to run the Hospital Management System!

---

**Need help? Check QUICKSTART_JAVA.md or java-gui/README.md**
