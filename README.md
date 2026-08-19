# Room Mode Optimizer v3.0

[![Java Version](https://img.shields.io/badge/Java-8%2B-orange.svg)](https://openjdk.java.net/)
[![License](https://img.shields.io/badge/License-Proprietary-red.svg)](LICENSE.md)
[![Build Status](https://github.com/etemigarba/Room-Mode-Optimizer/actions/workflows/ci.yml/badge.svg)](https://github.com/etemigarba/Room-Mode-Optimizer/actions)
[![Release](https://img.shields.io/github/v/release/etemigarba/Room-Mode-Optimizer)](https://github.com/etemigarba/Room-Mode-Optimizer/releases)

> **Acoustic engineering tool for calculating room modes and optimizing room dimensions for studios, theatres, lecture halls, and cathedrals.**

## 🎯 Overview

Room Mode Optimizer calculates the first **20+ axial modes** for any rectangular room using dimensions in **feet or meters**. It generates **24 optimized room dimension variants** based on 8 industry-standard acoustic ratios (Bolt, Bonello, Sepmeyer, Louden, etc.) to minimize standing waves and modal resonances. Results are displayed in tables and visualized in a real-time color-coded graph.

## ✨ Features

| Feature | Description |
|---------|-------------|
| **Axial Mode Calculation** | Computes first 20 modes for Length, Width, Height (Hz) |
| **Optimized Dimensions** | 8 standard ratios → 24 dimension variants (L/W/H as reference) |
| **Real-time Graph** | Color-coded visualization (Blue=Length, Green=Width, Red=Height) |
| **Unit Support** | Feet ↔ Meter conversion (1 ft = 0.3048 m) |
| **Session Persistence** | GZIP-compressed serialization (save/load room configurations) |
| **HTML Help System** | Full-screen documentation with screenshots |
| **Cross-platform** | Runs on Windows, macOS, Linux (Java 8+) |

## 📸 Screenshots

### Main Interface
![Main UI](docs/screenshots/main-ui.png)
*Room dimensions input, axial modes table, optimized dimensions, and real-time graph*

### Help Documentation
![Help System](docs/screenshots/help-system.png)
*Full-screen HTML help with acoustic theory and usage guide*

## 🚀 Installation

### Prerequisites
- **Java 8 or higher** (JRE or JDK)
  - [OpenJDK](https://adoptium.net/) • [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)
- **100 MB** disk space
- Screen resolution: 1024×768 minimum

### Download & Run
1. Download the latest release: [Releases](https://github.com/etemigarba/Room-Mode-Optimizer/releases/latest)
2. Run the JAR:
   ```bash
   java -jar RoomModeOptimizer-3.0.0.jar
   ```

### Build from Source
```bash
# Clone the repository
git clone https://github.com/etemigarba/Room-Mode-Optimizer.git
cd Room-Mode-Optimizer

# Build with Gradle (includes resources)
./gradlew build javadoc

# Run the application
java -jar build/libs/RoomModeOptimizer-3.0.0.jar
```

## 📖 Usage

1. **Launch** the application
2. **Select Unit**: Choose "Feet" or "Metre" from the dropdown
3. **Enter Dimensions**: Input Length, Width, Height of your room
4. **Click "Optimize"**: Calculates axial modes and generates 24 optimized variants
5. **Review Results**:
   - **Axial Modes Table**: First 20 modes per axis (Hz)
   - **Optimized Dimensions Table**: 24 variants across 8 acoustic ratios
   - **Graph**: Color-coded mode distribution (Blue/Green/Red)
6. **Save/Load**: Use serialization to persist room configurations

### Acoustic Ratios Included
| Ratio Name | L : W : H |
|------------|-----------|
| Bolt (1.14:1.39) | 1 : 1.14 : 1.39 |
| Bonello (1.26:1.59) | 1 : 1.26 : 1.59 |
| Sepmeyer (1.28:1.54) | 1 : 1.28 : 1.54 |
| Louden (1.30:1.90) | 1 : 1.30 : 1.90 |
| Volkmann (1.40:1.90) | 1 : 1.40 : 1.90 |
| Boner (1.50:2.10) | 1 : 1.50 : 2.10 |
| IEC (1.50:2.50) | 1 : 1.50 : 2.50 |
| BBC (1.60:2.33) | 1 : 1.60 : 2.33 |

Each ratio generates 3 variants (Length/Width/Height as reference dimension).

## 🏗️ Building

### Gradle (Recommended)
```bash
./gradlew build          # Compile, test, package JAR
./gradlew javadoc        # Generate API docs
./gradlew clean build    # Clean build
```

### Manual (Legacy)
```bash
javac -Xlint:deprecation -Xlint:unchecked src/main/java/RoomModeOptimizer.java
jar cvf RoomModeOptimizer.jar -C src/main/java . -C src/main/resources .
java -cp RoomModeOptimizer.jar RoomModeOptimizer
```

## 📁 Project Structure

```
Room-Mode-Optimizer/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── RoomModeOptimizer.java      # Main application (single-file Swing app)
│   │   └── resources/
│   │       ├── *.jpg, *.png, *.ico         # UI assets (logos, icons, background)
│   │       ├── help.htm                    # Help documentation (HTML)
│   │       └── help_files/                 # Help images & assets
├── docs/
│   ├── user-guide.md                       # User guide (converted from help.htm)
│   ├── developer-guide.md                  # Architecture & extension guide
│   └── acoustic-theory.md                  # Room mode formulas & ratios
├── .github/workflows/ci.yml                # CI/CD pipeline
├── build.gradle                            # Gradle build configuration
├── LICENSE                                 # License (plain text)
├── LICENSE.md                              # License (markdown)
├── CHANGELOG.md                            # Version history
├── CONTRIBUTING.md                         # Contribution guidelines
├── SECURITY.md                             # Security policy
└── .gitignore                              # Git ignore rules
```

## 🔬 Acoustic Theory

### Axial Mode Formula
```
f = c / (2 × L)
```
Where:
- `f` = modal frequency (Hz)
- `c` = speed of sound ≈ 1130 ft/s (344 m/s)
- `L` = room dimension (length, width, or height)

### Why Optimize Room Dimensions?
Modal resonances occur when axial modes align (coincide or nearly coincide), creating **standing waves** that cause:
- Frequency response peaks/nulls
- "Boomy" or "dead" spots
- False aural perception

Optimized ratios distribute modes **evenly** across the spectrum, minimizing coincidences.

> 📚 See [docs/acoustic-theory.md](docs/acoustic-theory.md) for detailed theory.

## 📜 License

**Proprietary** — See [LICENSE](LICENSE) / [LICENSE.md](LICENSE.md)

> ⚠️ **EXPLICIT PERMISSION REQUIRED**
> This software is the copyright of **Etemi Joshua Garba (E. J. Garba)**. Explicit written permission is required from the copyright holder for any adoption, editing, refactoring, modification, or redistribution of this codebase beyond the terms granted in the license.

## 👤 Author & Attribution

| | |
|---|---|
| **Author** | Etemi Joshua Garba (E. J. Garba) |
| **Company** | Ethereal Multimedia Technology Ltd. |
| **Copyright** | © 2005–2015 Ethereal Multimedia Technology Ltd. |
| **Website** | [http://ethereal-multimedia.com](http://ethereal-multimedia.com) |
| **Development Period** | 2007–2015 (resumed 2026) |

## 🤝 Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) — **All contributions require explicit permission from the copyright holder.**

## 🔒 Security

See [SECURITY.md](SECURITY.md) for vulnerability reporting.

## 📄 Changelog

See [CHANGELOG.md](CHANGELOG.md) for version history.

---

**Room Mode Optimizer** — *Precision acoustics for critical listening spaces.*