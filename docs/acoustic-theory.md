# Room Mode Optimizer — Acoustic Theory Reference

> **Version 3.0** | Mathematical foundations, room ratios, and acoustic principles

---

## 1. Fundamental Physics

### 1.1 Sound Wave Propagation
Sound travels as pressure waves through air at approximately:
- **c = 1130 ft/s** (344 m/s) at 20°C, sea level
- **Wavelength**: λ = c / f

### 1.2 Room Modes (Eigenmodes)
In a rectangular room with rigid boundaries, sound pressure satisfies the wave equation with boundary conditions ∂p/∂n = 0 at walls. Solutions are standing waves characterized by three mode indices (nₓ, nᵧ, n_z):

```
f = (c/2) × √[(nₓ/L)² + (nᵧ/W)² + (n_z/H)²]
```

Where:
- **L, W, H** = room length, width, height
- **nₓ, nᵧ, n_z** = mode orders (0, 1, 2, ...)

---

## 2. Mode Classification

| Mode Type | Indices | Description | Count per Frequency |
|-----------|---------|-------------|---------------------|
| **Axial** | One non-zero | Between parallel walls | 3 per order |
| **Tangential** | Two non-zero | Four walls | 3 per order |
| **Oblique** | Three non-zero | All six walls | 1 per order |

### 2.1 Axial Modes (Implemented)
Simplest and strongest modes — only one dimension active:

```
fₓₙ = n × c / (2L)    (Length modes)
fᵧₙ = n × c / (2W)    (Width modes)
f_zₙ = n × c / (2H)    (Height modes)
```

**Room Mode Optimizer calculates first 20 axial modes per axis (n=1..20).**

---

## 3. Modal Density & Distribution

### 3.1 Modal Density (Schroeder)
Number of modes below frequency f:
```
N(f) ≈ (4πV/3c³) f³ + (πS/2c²) f² + (Lₑ/2c) f
```
- V = volume, S = surface area, Lₑ = edge length

### 3.2 Schroeder Frequency
Transition from sparse to dense modal behavior:
```
fₛ = 2000 × √(T₆₀ / V)   [Hz]
```
Below fₛ: individual modes audible. Above fₛ: statistical behavior.

### 3.3 Mode Spacing
Average spacing between adjacent modes:
```
Δf ≈ c³ / (4πV f²)
```
Critical for low frequencies where spacing is wide.

---

## 4. Room Ratio Optimization

### 4.1 Problem Statement
**Modal coincidence** occurs when modes from different axes align:
```
fₓₙ ≈ fᵧₘ  or  fₓₙ ≈ f_zₖ  or  fᵧₘ ≈ f_zₖ
```
This creates **standing waves** with exaggerated peaks/nulls in frequency response.

### 4.2 Optimization Goal
Distribute modes **uniformly** across frequency spectrum by choosing L:W:H ratios that minimize coincidences.

### 4.3 Standard Ratios (Implemented)

| Name | Ratio (L:W:H) | Source | Characteristics |
|------|---------------|--------|-----------------|
| **Bolt** | 1 : 1.14 : 1.39 | Bolt (1946) | Early seminal work |
| **Bonello** | 1 : 1.26 : 1.59 | Bonello (1981) | Uniform mode distribution |
| **Sepmeyer** | 1 : 1.28 : 1.54 | Sepmeyer (1965) | BBC research |
| **Louden** | 1 : 1.30 : 1.90 | Louden (1971) | Good for small rooms |
| **Volkmann** | 1 : 1.40 : 1.90 | Volkmann (1942) | Early ratio |
| **Boner** | 1 : 1.50 : 2.10 | Boner (1942) | Popular for studios |
| **IEC** | 1 : 1.50 : 2.50 | IEC 60268-13 | Standard for listening rooms |
| **BBC** | 1 : 1.60 : 2.33 | BBC RD 1970s | Broadcast monitoring |

### 4.4 Variant Generation Logic
Each ratio produces **3 variants** by using each dimension as reference:

```
Given input dimensions (L, W, H) and ratio (1 : r₁ : r₂):

Variant A (Length ref):  L, L×r₁, L×r₂
Variant B (Width ref):   W/r₁, W, W×r₂/r₁
Variant C (Height ref):  H/r₂, H/r₁, H
```

This yields **24 optimized dimension sets** per calculation.

---

## 5. Modal Analysis Metrics

### 5.1 Bonello Criterion
For good modal distribution in first 40 modes:
- No more than **2 modes** in any 1/3-octave band
- **Monotonically increasing** mode count per band

### 5.2 Bolt Area
Graphical region of "good" ratios on L/W vs L/H plot. Room Mode Optimizer's 8 ratios all fall within or near this area.

### 5.3 Mode Coincidence Detection
The graph visually shows coincidences:
- **Vertical alignment** of Blue/Green/Red markers = potential resonance
- **Exact overlap** = strong standing wave risk
- **Near overlap** (within 5%) = moderate risk

---

## 6. Practical Application

### 6.1 Design Workflow
1. **Measure/plan** available space (L, W, H constraints)
2. **Enter** dimensions in Room Mode Optimizer
3. **Analyze** axial mode table + graph for coincidences
4. **Review** 24 optimized variants
5. **Select** variant matching architectural constraints
6. **Verify** with full acoustic simulation (EASE, ODEON, CATT) if critical

### 6.2 Limitations of Axial-Only Analysis
| Limitation | Impact | Mitigation |
|------------|--------|------------|
| No tangential modes | Misses 4-wall resonances | Supplement with full simulation |
| No oblique modes | Misses 6-wall resonances | Supplement with full simulation |
| Rigid boundary assumption | Overestimates mode Q | Add absorption in practice |
| Empty room | Real rooms have furniture | Measure in-situ |

### 6.3 When to Use Full Simulation
- Critical listening rooms (mastering, broadcast)
- Non-rectangular geometries
- Low-frequency precision required (< 50 Hz)
- Regulatory compliance (building codes)

---

## 7. Mathematical Reference

### 7.1 Speed of Sound Correction
```
c(T) = 331.3 + 0.606 × T   [m/s]
c(T) = 1087 + 1.1 × T      [ft/s]
```
Room Mode Optimizer uses fixed **1130 ft/s** (≈ 20°C).

### 7.2 Unit Conversion
```
1 foot = 0.3048 meters (exact)
1 meter = 3.28084 feet
```
Application uses **0.304** (approximate).

### 7.3 Frequency Resolution
```
Δf_min = c / (2 × max(L,W,H))
```
For 30 ft room: Δf_min ≈ 18.8 Hz (first mode spacing)

---

## 8. Standards & References

### 8.1 Key Papers
1. **Bolt, R.H.** (1946) "Note on the normal frequency statistics in rectangular rooms" — *J. Acoust. Soc. Am.*
2. **Sepmeyer, L.W.** (1965) "Standing waves in rectangular rooms" — *J. Acoust. Soc. Am.*
3. **Louden, M.M.** (1971) "Dimension ratios of rectangular rooms with good distribution of eigentones" — *Acustica*
4. **Bonello, O.J.** (1981) "A new criterion for the distribution of normal room modes" — *J. Audio Eng. Soc.*

### 8.2 Standards
- **IEC 60268-13** — Listening room standards
- **EBU Tech 3276** — Monitoring room specifications
- **ISO 3382-1/2** — Room acoustic parameter measurement
- **AES TD1002** — Studio design guidelines

### 8.3 Online Calculators (for comparison)
- [amcoustics.com Room Mode Calculator](https://amcoustics.com/tools/amroc)
- [Bob Golds' Room Modes](https://www.bobgolds.com/Mode/RoomModes.htm)
- [Harman Room Mode Calculator](https://www.harman.com/en-us/room-mode-calculator)

---

## 9. Glossary

| Term | Definition |
|------|------------|
| **Axial Mode** | Resonance between one pair of parallel walls |
| **Standing Wave** | Interference pattern from reflected waves |
| **Modal Coincidence** | Two or more modes at same/near frequency |
| **Room Ratio** | Proportional relationship L:W:H |
| **Schroeder Frequency** | Transition from modal to statistical behavior |
| **Bonello Criterion** | Uniform mode distribution metric |
| **Bolt Area** | Graphical region of good room ratios |
| **Tangential Mode** | Resonance involving four walls |
| **Oblique Mode** | Resonance involving all six walls |
| **Mode Augmentation** | Extended mode markers beyond calculated range |

---

## 10. Quick Reference Card

```
AXIAL MODE FORMULA
fₙ = n × 1130 / (2 × L_ft)     [Hz, feet]
fₙ = n × 344 / (2 × L_m)        [Hz, meters]

STANDARD RATIOS (L : W : H)
1. 1 : 1.14 : 1.39   (Bolt)
2. 1 : 1.26 : 1.59   (Bonello)
3. 1 : 1.28 : 1.54   (Sepmeyer)
4. 1 : 1.30 : 1.90   (Louden)
5. 1 : 1.40 : 1.90   (Volkmann)
6. 1 : 1.50 : 2.10   (Boner)
7. 1 : 1.50 : 2.50   (IEC)
8. 1 : 1.60 : 2.33   (BBC)

24 VARIANTS = 8 ratios × 3 reference dimensions

GRAPH INTERPRETATION
Blue  = Length modes
Green = Width modes  
Red   = Height modes
Alignment = potential resonance
```

---

*Acoustic Theory Reference v1.0 | Room Mode Optimizer 3.0*