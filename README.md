# Catlavan-recode

Decompiled Java sources for `catlavan_remapped.jar`.

## Layout

- `src/main/java/` — decompiled `.java` sources (4683 classes)
  - `catlavan/**` — main client code (modules, gui, render, config, events, ...)
  - `sg/**` — internal / obfuscated framework classes (identifiers preserved as-is)
  - `ru/dreamix/protection/**` — Dreamix protection layer
  - `dvm/**` — DVM bridge / MX bean stubs
- `catlavan_remapped.jar` — original remapped archive the sources were produced from

## How the sources were produced

Decompiled from `catlavan_remapped.jar` with [Vineflower](https://vineflower.org/) 1.10.1:

```
LC_ALL=C.utf8 java -Dfile.encoding=UTF-8 -jar vineflower-1.10.1.jar \
  --decompile-generics=true --remove-synthetic=true --remove-bridge=true \
  --ascii-strings=false --folder catlavan_remapped.jar out/
```

## Notes

- Many classes inside `sg/**` (and a handful under `ru/dreamix/protection/**`) have
  identifiers using non-ASCII code points (Cyrillic, CJK, punctuation). These are
  valid at the JVM/bytecode level but are not legal Java source identifiers, so
  those files are **not directly recompilable** — they are archived for reading
  and reference. Files under `catlavan/**` are largely readable and reference the
  obfuscated framework by its raw symbols.
- No non-class resources were present in the source JAR (no `META-INF/`, no assets).
