# Changelog

## 2.0.0+26.3
- Unofficial community continuation ported to **Minecraft 26.3 & 26.4** (Java 25, unobfuscated) for **Fabric** and **NeoForge** (standalone—no Fabric API required!).
- Replaced legacy `@Overwrite` on `ClientLevelData.getHorizonHeight` with a conflict-free `@Inject` using `level.getMinY() - 64.0` (MC 26.3) plus a `FogRenderer.computeFogColor` `@WrapOperation` shifting void fog darkening down to `minY - 64` across both MC 26.3 and MC 26.4.
