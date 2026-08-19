# Room Mode Optimizer — Developer Guide

> **Version 3.0** | Architecture, Extension Points, and Contribution Guidelines

---

## Architecture Overview

Room Mode Optimizer is a **single-class Java Swing application** (~1025 lines) with inner classes for:
- Custom rendering (`ModePainter`)
- HTML help display (`displayHTML`)
- File filtering (`FileFormats`)
- Serialization utilities

### Class Structure

```
RoomModeOptimizer (extends JFrame, implements ActionListener, ChangeListener)
├── Fields (UI components, data models, state)
├── Constructor (UI initialization)
├── actionPerformed() (event handling)
├── openWebpage() (static helpers)
├── getRecommendedRatioData() (acoustic ratios)
├── getDefaultTableData() (table initialization)
├── serializer() / deserializer() (persistence)
├── stateChanged() (ChangeListener stub)
├── RoomModeOptimizer.FileFormats (FileFilter)
├── displayError() (error dialogs)
├── roomDimensionsOptimizer() (variant generation)
├── axialModesCalculator() (core calculation)
├── ModePainter (extends JPanel, custom rendering)
│   ├── paintComponent() (graph rendering)
│   └── axialModesAugmenter() (extended mode markers)
├── displayHTML (extends JFrame, HyperlinkListener)
│   └── hyperlinkUpdate() (link handling)
└── main() (entry point, L&F setup)
```

---

## Core Algorithms

### Axial Mode Calculation
```java
// In axialModesCalculator(double length, double width, double height)
firstModeLength = 1130 / (length * 2);   // ft → Hz
firstModeWidth  = 1130 / (width * 2);
firstModeHeight = 1130 / (height * 2);

for (int i = 0; i < numberOfAxialModes; i++) {
    modeTable.setValueAt(df1.format(firstModeLength * (i+1)), i, 0);
    modeTable.setValueAt(df1.format(firstModeWidth * (i+1)),  i, 1);
    modeTable.setValueAt(df1.format(firstModeHeight * (i+1)), i, 2);
}
```

### Ratio Computation
```java
double heightRatio = firstModeLength / firstModeHeight;
double widthRatio  = firstModeLength / firstModeWidth;
double lengthRatio = 1.0;  // reference
```

### Optimized Dimension Generation
```java
// In roomDimensionsOptimizer()
recommendTable.setValueAt(df1.format(refDim * ratio), row, col);
// Three reference dimensions: Length, Width, Height
// Eight standard ratios → 24 variants
```

---

## Extension Points

### 1. Adding New Acoustic Ratios
Modify `getRecommendedRatioData()`:
```java
rowData.add("1"); rowData.add("1.XX"); rowData.add("1.YY");
data.add(rowData);
// Add to roomDimensionsOptimizer() calls with new row indices
```

### 2. Increasing Mode Count
Change `numberOfAxialModes` field:
```java
private int numberOfAxialModes = 20;  // Change to 30, 40, etc.
```
Update table initialization: `getDefaultTableData(3, numberOfAxialModes)`

### 3. Adding Tangential/Oblique Modes
Extend `axialModesCalculator()`:
```java
// Tangential: f = 1130/2 * sqrt((n/L)² + (m/W)²)
// Oblique:    f = 1130/2 * sqrt((n/L)² + (m/W)² + (p/H)²)
```

### 4. Custom Look-and-Feel
In `main()`:
```java
UIManager.setLookAndFeel("com.your.custom.LookAndFeel");
```

### 5. Export Formats
Add methods to `serializer()` / `deserializer()`:
- JSON export (Gson/Jackson)
- CSV export (room dimensions + modes)
- XML export

### 6. Unit System Expansion
Add to `unitComboBox`:
```java
unitComboBox.addItem("Centimeter");
unitComboBox.addItem("Inch");
```
Update conversion logic in `actionPerformed()`.

---

## Build System (Gradle)

### Key Tasks
| Task | Command | Output |
|------|---------|--------|
| Compile | `./gradlew compileJava` | `build/classes/` |
| Test | `./gradlew test` | `build/reports/tests/` |
| JAR | `./gradlew jar` | `build/libs/RoomModeOptimizer-3.0.0.jar` |
| Javadoc | `./gradlew javadoc` | `build/docs/javadoc/` |
| Dist ZIP | `./gradlew distZip` | `build/distributions/RoomModeOptimizer-3.0.0.zip` |
| Clean | `./gradlew clean` | Removes `build/` |

### Resource Handling
Resources in `src/main/resources/` are automatically included in JAR:
```
src/main/resources/
├── *.jpg, *.png, *.ico     → Root of JAR
├── help.htm                → Root of JAR
└── help_files/             → help_files/ in JAR
```

Access via:
```java
getClass().getResource("resource_name")  // For JAR compatibility
```

---

## Code Conventions

### Naming
- **Classes**: PascalCase (`RoomModeOptimizer`, `ModePainter`)
- **Methods**: camelCase (`axialModesCalculator`, `roomDimensionsOptimizer`)
- **Fields**: camelCase (`lengthTF`, `modeTableModel`, `firstModeLength`)
- **Constants**: UPPER_SNAKE_CASE (none currently)

### Swing Patterns
- **Layout**: `BoxLayout` with `Box` containers
- **Borders**: `TitledBorder` with custom title colors
- **Tables**: `DefaultTableModel` + `JTable` (non-editable)
- **Rendering**: Custom `JPanel` with `paintComponent(Graphics)`
- **Events**: `ActionListener` + `ActionCommand` strings

### Error Handling
```java
try {
    // risky operation
} catch (Exception e) {
    displayError("User-friendly message", "Error Title");
    // Optional: e.printStackTrace() for debugging
}
```

---

## Testing Strategy

### Current State
- **No automated tests** — Legacy codebase
- **Manual testing** via UI interaction

### Recommended Additions
1. **Unit tests** for calculation logic:
   ```java
   @Test
   void testFirstModeCalculation() {
       assertEquals(56.5, RoomModeOptimizer.calculateFirstMode(10.0), 0.01);
   }
   ```
2. **Integration tests** for serialization round-trip
3. **UI tests** with `java.awt.Robot` or TestFX

### Test Structure (when added)
```
src/test/java/
├── RoomModeOptimizerCalculationTest.java
├── RoomModeOptimizerSerializationTest.java
└── RoomModeOptimizerRatioTest.java
```

---

## Debugging Tips

### Enable Debug Output
Uncomment `System.out.println()` statements in:
- `axialModesCalculator()` — mode values
- `ModePainter.paintComponent()` — graph coordinates
- `actionPerformed()` — event flow

### Common Issues
| Issue | Cause | Fix |
|-------|-------|-----|
| Resources not found | Running from IDE without resources | Configure working directory or use Gradle run |
| Graph not rendering | `modeTable` null in `ModePainter` | Ensure constructor order: table → painter |
| Help 404 | `help.htm` not in classpath | Verify `src/main/resources/help.htm` included |

### Profiling
- **VisualVM** / **JProfiler** for memory/CPU
- **Swing Explorer** for UI hierarchy inspection

---

## Deployment

### JAR Distribution
```bash
./gradlew clean build distZip
# Output: build/distributions/RoomModeOptimizer-3.0.0.zip
```
Contains:
- `RoomModeOptimizer-3.0.0.jar` (executable)
- `lib/` (empty — no external dependencies)
- `LICENSE`, `LICENSE.md`, `README.md`, `CHANGELOG.md`

### Native Installers (Future)
Consider:
- **jpackage** (JDK 14+) → `.exe`, `.dmg`, `.deb`
- **Launch4j** → Windows `.exe` wrapper
- **AppImage** → Linux portable

---

## Versioning & Release

### Semantic Versioning
- **MAJOR**: Breaking API changes (unlikely for Swing app)
- **MINOR**: New features (ratios, export formats, modes)
- **PATCH**: Bug fixes, UI tweaks

### Release Process
1. Update `version` in `build.gradle`
2. Update `CHANGELOG.md`
3. Tag: `git tag v3.1.0`
4. Push: `git push origin v3.1.0`
5. GitHub Actions builds & creates release

---

## License Compliance

### Required in All Distributions
- `LICENSE` / `LICENSE.md` files
- Copyright notice in About dialog
- No removal of attribution

### Prohibited Without Permission
- Code modification
- Derivative works
- Redistribution (modified)
- Commercial use

See [CONTRIBUTING.md](../CONTRIBUTING.md) and [LICENSE.md](../LICENSE.md).

---

## Resources

- **Java Swing Tutorial**: https://docs.oracle.com/javase/tutorial/uiswing/
- **Gradle User Guide**: https://docs.gradle.org/current/userguide/userguide.html
- **Acoustic Standards**: ISO 3382, EBU Tech 3276, AES TD1002

---

*Developer Guide v1.0 | Room Mode Optimizer 3.0*