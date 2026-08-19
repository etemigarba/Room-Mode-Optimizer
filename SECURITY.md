# Security Policy

## Supported Versions

| Version | Supported |
|---------|-----------|
| 3.0.x   | ✅ Yes    |
| 2.0.x   | ❌ No     |
| 1.0.x   | ❌ No     |

Only the latest major version (3.0.x) receives security updates.

## Reporting a Vulnerability

**Do not report security vulnerabilities via public GitHub issues.**

Instead, please report them privately to:

**Etemi Joshua Garba (E. J. Garba)**  
Ethereal Multimedia Technology Ltd.  
🌐 http://ethereal-multimedia.com

### What to Include
- Description of the vulnerability
- Steps to reproduce
- Potential impact
- Affected versions
- Suggested fix (if any)

### Response Timeline
- **Acknowledgment**: Within 7 business days
- **Initial Assessment**: Within 14 business days
- **Fix Timeline**: Varies by severity (target: 30-90 days)

## Security Considerations

### Application Nature
Room Mode Optimizer is a **local desktop application** (Java Swing) with:
- No network communication
- No web server or API endpoints
- No database connections
- No user authentication
- File I/O only (serialization of room configurations)

### Attack Surface
| Vector | Risk | Mitigation |
|--------|------|------------|
| Malicious serialized files | Medium | GZIP + Java serialization; validate before deserializing |
| File system access | Low | Standard Java File I/O; no elevated privileges |
| Help HTML rendering | Low | Local files only; `JEditorPane` with no script execution |
| External links | Low | Only `ethereal-multimedia.com` in About dialog |

### Known Limitations
- Java deserialization: Uses `ObjectInputStream` — only open trusted `.rmo` files
- No code signing: JAR is unsigned (verify checksums from official releases)
- No auto-update: Manual downloads only from GitHub Releases

## Best Practices for Users
1. **Download only** from [official GitHub Releases](https://github.com/etemigarba/Room-Mode-Optimizer/releases)
2. **Verify checksums** (SHA-256) published with each release
3. **Run with standard user privileges** (no admin/root needed)
4. **Keep Java updated** (security patches in JRE/JDK)

## Disclosure Policy

- Vulnerabilities will be disclosed **after a fix is available**
- Credit given to reporters (unless anonymous requested)
- CVE requested for significant vulnerabilities

---

**Last Updated**: 2026-08-19  
**Policy Version**: 1.0