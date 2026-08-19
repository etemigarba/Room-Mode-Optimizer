# Changelog

All notable changes to Room Mode Optimizer are documented here.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

## [3.0.0] - 2026-08-19 (GitHub Release)

### Added
- Modern Gradle build system with Java 8+ toolchain
- GitHub Actions CI/CD pipeline (build, test, Javadoc, release)
- Comprehensive documentation (README, User Guide, Developer Guide, Acoustic Theory)
- Repository structure standardization (src/main/java, src/main/resources)
- MIT-compatible .gitignore for Java projects
- Security policy and contribution guidelines
- License files (LICENSE, LICENSE.md) with explicit permission requirement
- 350-character repository description for GitHub

### Changed
- **Build system**: Migrated from manual `javac`/`.bat` to Gradle
- **Packaging**: Executable JAR with manifest (Main-Class, Class-Path)
- **Resources**: Assets now bundled in JAR via Gradle resources
- **Documentation**: Converted legacy HTML help to Markdown (docs/)
- **Code organization**: Single-class structure maintained, package-ready

### Fixed
- Resource loading: Updated to use `getClass().getResource()` for JAR compatibility
- Cross-platform paths: Removed hardcoded Windows paths
- Look-and-feel: Defaults to Nimbus (cross-platform) with graceful fallback

### Removed
- Legacy `RoomModeOptimizer.bat` build script
- Synthetica/Liquid look-and-feel dependencies (commented code)
- Backup folders and compiled artifacts (`.class`, `.jar`)

## [2.0.0] - 2015-09-04 (Backup: 29_08_2015)

### Added
- Background image support (`background_image.jpg`)
- Titled borders with white text for dark theme
- Nimbus look-and-feel as default
- Window icon (`rmo_logo_icon.jpg`)
- Hyperlink support in About dialog (opens ethereal-multimedia.com)
- Full-screen HTML help viewer (`displayHTML` class)
- GZIP compression for serialization (Deflater.BEST_COMPRESSION)
- 20 axial modes (increased from 10)
- 24 optimized dimension variants (8 ratios × 3 reference dimensions)
- Ratio display in comments area (L:W:H format)
- Volume calculation display
- Color-coded table headers (gray background, white text)
- Image-based buttons (optimize.png, help.png, about.png, close.png)

### Changed
- **UI overhaul**: Dark gray theme with colored labels (Blue/Green/Red)
- **Graph rendering**: KHz scale, major/minor grid lines, mode augmentation
- **Mode calculation**: Stores first mode frequencies as instance fields
- **Table sizing**: Optimized room dimensions table expanded to 24 rows
- **Window size**: 800×700 (from 550×520)
- **Unit conversion**: Meter→Feet uses 0.304 factor (approx)
- **Default values**: "0" instead of "0.0"

### Fixed
- Help system: Uses `getClass().getResource()` for JAR compatibility
- Hyperlink handling: SwingUtilities.invokeLater for thread safety
- Serialization: Buffered streams with 256KB buffer

## [1.0.0] - 2007-09-27 (Backup: 27_09_2007)

### Added
- Initial release as "Room Mode Optimizer 2.0"
- Basic Swing UI with BoxLayout
- Room dimensions input (Length, Width, Height)
- Unit selection (Feet/Metre)
- Axial modes calculation (10 modes per axis)
- Recommended ratios table (8 standard ratios)
- Basic graph visualization (ModePainter class)
- HTML help system (help.htm + help_files/)
- Serialization/deserialization (GZIP)
- File format filtering (FileFormats inner class)
- Liquid Look-and-Feel (com.birosoft.liquid)
- Window centering, fixed size (550×520), non-resizable
- About dialog (Audiophilia Records branding)
- Confirm-on-close dialog

### Acoustic Ratios (v1.0)
| Ratio | L : W : H |
|-------|-----------|
| 1 | 1 : 1.14 : 1.39 |
| 2 | 1 : 1.26 : 1.59 |
| 3 | 1 : 1.28 : 1.54 |
| 4 | 1 : 1.30 : 1.90 |
| 5 | 1 : 1.40 : 1.90 |
| 6 | 1 : 1.50 : 2.10 |
| 7 | 1 : 1.50 : 2.50 |
| 8 | 1 : 1.60 : 2.33 |

### Known Limitations (v1.0)
- Only 10 axial modes calculated
- Ratio reference: Height-based (H:W:L) vs Length-based (L:W:H) in v3.0
- No mode augmentation on graph
- Liquid L&F dependency (external JAR required)

---

## Version History Summary

| Version | Date | Modes | Ratios | Variants | Key Features |
|---------|------|-------|--------|----------|--------------|
| 1.0.0 | 2007-09-27 | 10 | 8 | 8 | Initial release, Liquid L&F |
| 2.0.0 | 2015-09-04 | 20 | 8 | 24 | Dark UI, Nimbus, Graph v2, GZIP |
| 3.0.0 | 2026-08-19 | 20 | 8 | 24 | Gradle, CI/CD, Docs, GitHub ready |

---

## Development Timeline

- **2007-09-27**: Initial development (v1.0)
- **2015-08-29**: Major UI overhaul (v2.0)
- **2015-09-04**: Final v2.0 polish (help docs created)
- **2015-2026**: Dormant period
- **2026-08-19**: GitHub repository preparation, modern build (v3.0)

---

*Generated for GitHub release v3.0.0*