# Room Mode Optimizer — User Guide

> **Version 3.0** | Based on original help documentation (2015)

---

## Overview

**Room Mode Optimizer** calculates at least the first **twenty axial modes** for any rectangular room using dimensions in either **feet or meters**. It helps in giving **optimal room dimensions** when constructing or reconstructing studios, lecture rooms, conference halls, theatres, and cathedrals.

Optimized room dimensions help achieve a well-balanced and fine-tuned optimal frequency response — where the room modes do not sum up to create standing waves responsible for modal room resonances.

> **Modal room resonances** give "false" aural perception/capture of sound in a room. These nuances can be minimized to an insignificant level by constructing/reconstructing rooms with optimized room dimensions. Room Mode Optimizer helps obtain these optimized dimensions. Results are displayed in tables while axial modes are represented on a graph for convenient visual perception.

---

## Minimum System Requirements

| Component | Requirement |
|-----------|-------------|
| **Processor** | Pentium II 400 MHz (500 MHz recommended) |
| **RAM (Cache)** | 32 MB RAM |
| **Operating System** | Windows XP / 7 / 8 / 10 / 11, macOS, Linux |
| **Java Runtime** | Java 8 or higher |
| **Hard Disk Space** | 100 MB |
| **Display** | 1024 × 768 minimum |

---

## Getting Started

### Launching the Application

1. **Download** the latest release JAR from [GitHub Releases](https://github.com/etemigarba/Room-Mode-Optimizer/releases)
2. **Run** with Java:
   ```bash
   java -jar RoomModeOptimizer-3.0.0.jar
   ```
3. The application window opens centered on your screen.

---

## User Interface

### Main Window Layout

```
┌─────────────────────────────────────────────────────────────┐
│  [Logo: Room Mode Optimizer]                                │
├─────────────────────────────────────────────────────────────┤
│  Room Dimensions  │  Axial Modes        │ Optimized Dims   │
│  ┌──────────────┐  │  ┌──────────────┐  │ ┌──────────────┐ │
│  │ Unit: [Feet ▼]│  │  │ Length (Hz)  │  │ │ Length       │ │
│  │ Length: [  0 ]│  │  │ Width (Hz)   │  │ │ Width        │ │
│  │ Width:  [  0 ]│  │  │ Height (Hz)  │  │ │ Height       │ │
│  │ Height: [  0 ]│  │  │ ... × 20     │  │ │ ... × 24     │ │
│  │      [Optimize]│  │  └──────────────┘  │ └──────────────┘ │
│  └──────────────┘  └─────────────────────┘                  │
├─────────────────────────────────────────────────────────────┤
│  Graph of Axial Modes                                       │
│  ┌─────────────────────────────────────────────────────┐   │
│  │  Length: ████████  (Blue)                           │   │
│  │  Width:  ████████  (Green)                          │   │
│  │  Height: ████████  (Red)                            │   │
│  │  ─────────────────────────────────────────────────  │   │
│  │  0    0.5   1.0   1.5   2.0   2.5   3.0   KHz       │   │
│  └─────────────────────────────────────────────────────┘   │
├─────────────────────────────────────────────────────────────┤
│  [Help]  [About]  [Close]                                   │
└─────────────────────────────────────────────────────────────┘
```

---

## Room Dimensions Section

This is where all necessary input is made before obtaining optimized room dimensions.

### Unit Selection
- **Dropdown**: Select **Feet** or **Metre** (Meter)
- Default: **Feet**
- Conversion: 1 ft = 0.3048 m (approximated as 0.304 in calculations)

### Dimension Inputs
| Field | Description |
|-------|-------------|
| **Length** | Room length in selected unit |
| **Width** | Room width in selected unit |
| **Height** | Room height in selected unit |

> **Note**: Enter positive numbers only. Zero or negative values will show an error.

### Optimize Button
Click **Optimize** (or press Enter) after entering all dimensions to:
1. Calculate axial modes for all three axes
2. Generate 24 optimized dimension variants
3. Update the graph visualization
4. Display current room ratio and volume

---

## Axial Modes Table

Displays the first **20 axial modes** calculated from your entered dimensions.

| Column | Description |
|--------|-------------|
| **Length (Hz)** | Axial modes along room length |
| **Width (Hz)** | Axial modes along room width |
| **Height (Hz)** | Axial modes along room height |

**Formula**: `f = 1130 / (2 × L)` where L is dimension in feet

Values are formatted to 2 decimal places (Hz).

---

## Optimized Room Dimensions Table

Displays **24 variants** of optimized room dimensions based on **8 industry-standard ratios**.

### Standard Ratios Used

| # | Ratio Name | L : W : H |
|---|------------|-----------|
| 1 | Bolt | 1 : 1.14 : 1.39 |
| 2 | Bonello | 1 : 1.26 : 1.59 |
| 3 | Sepmeyer | 1 : 1.28 : 1.54 |
| 4 | Louden | 1 : 1.30 : 1.90 |
| 5 | Volkmann | 1 : 1.40 : 1.90 |
| 6 | Boner | 1 : 1.50 : 2.10 |
| 7 | IEC | 1 : 1.50 : 2.50 |
| 8 | BBC | 1 : 1.60 : 2.33 |

### Variant Generation
Each ratio generates **3 variants** using each dimension as reference:
- **Length as reference** → L, L×W_ratio, L×H_ratio
- **Width as reference** → W×L_ratio, W, W×H_ratio
- **Height as reference** → H×L_ratio, H×W_ratio, H

This yields 8 × 3 = **24 optimized dimension sets**.

### How to Choose
Select the variant that best matches your:
- Architectural constraints
- Available space
- Construction budget
- Acoustic goals

---

## Graph of Axial Modes

Visual representation of calculated axial modes for **immediate pattern recognition**.

### Color Coding
| Color | Axis | Description |
|-------|------|-------------|
| 🔵 **Blue** | Length | Modes along room length |
| 🟢 **Green** | Width | Modes along room width |
| 🔴 **Red** | Height | Modes along room height |

### Graph Features
- **X-axis**: Frequency (KHz)
- **Y-axis**: Three horizontal lines (Length, Width, Height)
- **Vertical bars**: `|` markers at each modal frequency
- **Grid lines**: Major (mode intervals) and minor (half-intervals)
- **Mode augmentation**: Extended markers up to maximum frequency

### Interpretation
> **Where axial modes have exact or nearly exact values across axes, it suggests potential room modal resonances/buildups (standing waves).** In such scenarios, choosing from the optimized room dimensions generated by Room Mode Optimizer shall be the best way out.

---

## Control Buttons

| Button | Action |
|--------|--------|
| **Optimize** | Calculate modes & generate optimized dimensions |
| **Help** | Open full-screen HTML help documentation |
| **About** | Show version, author, copyright, website link |
| **Close** | Exit application (with confirmation) |

---

## Session Persistence (Save/Load)

The application supports **GZIP-compressed serialization** for saving room configurations.

> **Note**: This feature is available programmatically via the `serializer()` and `deserializer()` methods. Future versions may expose UI controls for this.

### File Format
- Extension: Custom (handled by `FileFormats` class)
- Compression: GZIP with best compression level
- Contents: Serialized room configuration object

---

## Help System

Click **Help** to open the full-screen HTML documentation with:
- Detailed usage instructions
- Acoustic theory background
- Screenshots and diagrams
- Hyperlinks to external resources

The help viewer supports:
- Internal navigation (table of contents)
- External links (opens in default browser)
- Full-screen viewing
- Resizable window

---

## About Dialog

Shows:
- **Version**: Room Mode Optimizer 3.0
- **Programmer**: E. J. Garba
- **Copyright**: (c) 2005–2015 Ethereal Multimedia Technology Ltd.
- **Website**: [ethereal-multimedia.com](http://ethereal-multimedia.com) (clickable link)

---

## Troubleshooting

### Common Issues

| Problem | Solution |
|---------|----------|
| **"Input numbers only!"** | Enter numeric values only (no letters, symbols) |
| **"Input positive numbers only!"** | All dimensions must be > 0 |
| **Graph not updating** | Click Optimize after changing dimensions |
| **Help won't open** | Ensure `help.htm` and `help_files/` are in same directory as JAR |
| **JAR won't run** | Verify Java 8+ installed: `java -version` |
| **Images missing** | Run from directory containing resources, or use built JAR |

### Error Messages
- All errors shown via `JOptionPane` dialogs
- Check console for stack traces (run from terminal)

---

## Keyboard Shortcuts

| Key | Action |
|-----|--------|
| `Enter` | Trigger Optimize (when focused on input fields) |
| `Esc` | Close dialogs |
| `Tab` / `Shift+Tab` | Navigate between fields |

---

## Tips for Best Results

1. **Measure accurately** — Small dimension errors affect mode calculations
2. **Use consistent units** — Don't mix feet and meters
3. **Check all 24 variants** — One may fit your constraints perfectly
4. **Watch for coincidences** — Graph shows mode alignment visually
5. **Consider volume** — Displayed in comments area; affects low-frequency behavior
6. **Iterate** — Adjust dimensions, re-optimize, compare results

---

## Technical Details

### Axial Mode Formula
```
f_n = n × c / (2 × L)
```
- `f_n` = nth modal frequency (Hz)
- `n` = mode number (1, 2, 3, ..., 20)
- `c` = speed of sound ≈ 1130 ft/s (344 m/s)
- `L` = room dimension (ft or m)

### Limitations
- **Rectangular rooms only** — Non-rectangular spaces require different analysis
- **Axial modes only** — Tangential and oblique modes not calculated
- **Rigid boundaries assumed** — Absorption not modeled
- **Empty room** — Furniture/equipment not considered

---

## Support & Feedback

- **Issues**: [GitHub Issues](https://github.com/etemigarba/Room-Mode-Optimizer/issues)
- **Website**: [ethereal-multimedia.com](http://ethereal-multimedia.com)
- **Author**: Etemi Joshua Garba (E. J. Garba)

---

## License

**Proprietary** — See [LICENSE](../LICENSE.md). Explicit permission required for redistribution or modification.

---

*Last updated: 2026-08-19 | Based on v2.0 help documentation (2015-09-04)*