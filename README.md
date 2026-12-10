# CyberForce eATM

An electronic Automated Teller Machine (eATM) desktop application built with Java.

## 📋 Overview
**CyberForce eATM** simulates core banking and ATM operations through a desktop interface. The project is structured as a standard Apache NetBeans Java Ant project with bundled external dependencies.

## 🛠️ Tech Stack
* **Language:** Java (JDK 8 or higher recommended)
* **Build Tool:** Apache Ant (`build.xml`)
* **IDE:** Apache NetBeans
* **Dependencies:** Located in the `/Jars` directory

## 📂 Project Structure
```text
CyberForce-eATM/
├── Jars/               # External JAR dependencies
├── nbproject/          # NetBeans project configuration
├── src/                # Main application source code
├── test/               # Unit tests (cyberforce.eatm)
├── build.xml           # Ant build script
├── manifest.mf         # JAR manifest file
└── LICENSE             # MIT License
```

## 🚀 Getting Started

### Prerequisites
* **Java Development Kit (JDK)** 8 or later installed on your system.
* **Apache NetBeans** (recommended) or any Java IDE that supports Ant projects.

### Installation & Running
1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd CyberForce-eATM
   ```
2. **Open in NetBeans:**
   * Launch Apache NetBeans.
   * Go to **File > Open Project...** and select the `CyberForce-eATM` folder.
   * Verify that all `.jar` files inside the `Jars/` folder are properly linked under **Project Properties > Libraries**.
3. **Build and Run:**
   * Press `F6` (or click **Run Project**) in NetBeans.
   * *Alternatively, build via terminal using Ant:*
     ```bash
     ant run
     ```

## 📄 License
This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
## Made with ❤️ by
* **Mrd Redowan Ullah** - [@MrdRedowan](https://github.com)
