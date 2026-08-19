# Contributing to Room Mode Optimizer

Thank you for your interest in contributing to Room Mode Optimizer. **Please read this document carefully before making any contributions.**

## ⚠️ CRITICAL: Explicit Permission Required

**This software is the copyright of Etemi Joshua Garba (E. J. Garba) / Ethereal Multimedia Technology Ltd.**

> **Explicit written permission from the copyright holder is REQUIRED for:**
> - Any adoption of the codebase
> - Any editing, modification, or refactoring of the source code
> - Any redistribution (modified or unmodified)
> - Any derivative works
> - Any commercial use

**Without explicit written permission, you may only:**
- Download and run the released JAR for personal/educational use
- Report issues via GitHub Issues
- Fork the repository for personal reference (no redistribution)

## How to Request Permission

Contact the copyright holder:
- **Author**: Etemi Joshua Garba (E. J. Garba)
- **Company**: Ethereal Multimedia Technology Ltd.
- **Website**: http://ethereal-multimedia.com

Include in your request:
1. Your name/organization
2. Intended use case
3. Scope of modifications (if any)
4. Distribution plans

## If Permission Is Granted

Once you have **written permission**, you may contribute following these guidelines:

### Code of Conduct
- Be respectful and constructive
- Follow the existing code style (Java Swing conventions)
- Write clear commit messages
- Update documentation for any changes

### Development Setup
```bash
git clone https://github.com/etemigarba/Room-Mode-Optimizer.git
cd Room-Mode-Optimizer
./gradlew build
```

### Making Changes
1. Create a feature branch: `git checkout -b feature/your-feature`
2. Make your changes
3. Run tests/build: `./gradlew build javadoc`
4. Commit with clear message: `git commit -m "feat: description"`
5. Push and open a Pull Request

### Pull Request Requirements
- [ ] Written permission from copyright holder attached/referenced
- [ ] All tests pass (`./gradlew build`)
- [ ] Javadoc builds without warnings (`./gradlew javadoc`)
- [ ] Documentation updated (README, CHANGELOG, docs/)
- [ ] No compiled artifacts committed (`.class`, `.jar`)
- [ ] License headers preserved in all source files

### Code Style
- Java 8+ syntax
- Swing/AWT best practices
- Consistent indentation (4 spaces)
- Meaningful variable names
- Javadoc for public methods/classes

## Reporting Issues

You may report issues **without permission** via [GitHub Issues](https://github.com/etemigarba/Room-Mode-Optimizer/issues).

### Bug Reports
Include:
- Java version (`java -version`)
- OS version
- Steps to reproduce
- Expected vs actual behavior
- Screenshots (if applicable)

### Feature Requests
- Describe the acoustic/use-case need
- Reference relevant acoustic standards (if applicable)
- Explain how it benefits users

## License Reminder

All contributions (if permitted) fall under the same **Proprietary License** — see [LICENSE.md](LICENSE.md).

---

**Summary**: No code contributions accepted without prior written permission from Etemi Joshua Garba. Issues and discussions are welcome.