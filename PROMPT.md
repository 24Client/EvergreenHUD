# Feature Prompt: Keystrokes Side-by-Side Sprint & Sneak Row and Labels

Improve the Sprint and Sneak rows in EvergreenHUD's `Keystrokes` HUD (`KeystrokesHud`) for Minecraft 1.8.9 (Ornithe):

## Requirements

1. **Automatic Half-Width Side-by-Side Pairing:**
   - When only **Sprint** or only **Sneak** is enabled in the Keystrokes **Rows** list, keep it rendered as a full-width (`rowW`) key.
   - When **both Sprint and Sneak** are enabled, automatically pair them side-by-side in a single row using the same half-width sizing (`clickW` / `clickW2`), gap (`keyGap`), and height (`keyH`) as the Mouse (`LMB` / `RMB`) row.
   - Respect the user's ordering in **Rows**: place the paired row at the position of whichever of Sprint or Sneak appears first, with the earlier entry on the left and the later entry on the right.

2. **Clean Modifier Key Labels & `Sprint & Sneak Labels` Toggle:**
   - Preserve custom keybind display (e.g., rebinding Forward to `Y` still displays `Y`).
   - Normalize long modifier names when displaying key names:
     - Full-width keys drop `Left` / `Right` prefixes (`Left Control` → `Control`, `Left Shift` → `Shift`, `Left Alt` → `Alt`).
     - Compact / half-width keys abbreviate modifiers (`CTRL`, `SHFT`, `ALT`, `CAPS`, `TAB`, `META`, `SPC`).
   - Add a **Sprint & Sneak Labels** (`actionLabels`, default `false`) switch alongside **Arrows** (enabled whenever Sprint or Sneak is in `rows`) to display Mojang's official action names (`Sprint` and `Sneak`) instead of bound key names.
   - Automatically scale down labels that would otherwise clip horizontally inside narrower keys while leaving labels that fit at 100% of the configured text scale.

## Verification
- Add JUnit 5 tests in `KeystrokesLayoutTest` covering row resolution, full/compact modifier label formatting, custom key preservation, and fit-to-key scaling.
- Verify `:1.8.9-ornithe:test :1.8.9-ornithe:build` passes cleanly.
