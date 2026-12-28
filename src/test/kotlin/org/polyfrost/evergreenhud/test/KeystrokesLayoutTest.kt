package org.polyfrost.evergreenhud.test

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.polyfrost.evergreenhud.client.hud.keystrokes.KeystrokesRow
import org.polyfrost.evergreenhud.client.hud.keystrokes.fitLabelScale
import org.polyfrost.evergreenhud.client.hud.keystrokes.formatKeyLabel
import org.polyfrost.evergreenhud.client.hud.keystrokes.resolveKeystrokesRows

class KeystrokesLayoutTest {

    @Test
    fun singleSprintRemainsFullWidth() {
        assertEquals(
            listOf(KeystrokesRow.MOVEMENT, KeystrokesRow.SPACEBAR, KeystrokesRow.SPRINT),
            resolveKeystrokesRows(arrayOf("Movement", "Spacebar", "Sprint")),
        )
    }

    @Test
    fun singleSneakRemainsFullWidth() {
        assertEquals(
            listOf(KeystrokesRow.MOVEMENT, KeystrokesRow.SNEAK, KeystrokesRow.MOUSE),
            resolveKeystrokesRows(arrayOf("Movement", "Sneak", "Mouse")),
        )
    }

    @Test
    fun sprintThenSneakPairsSideBySide() {
        assertEquals(
            listOf(KeystrokesRow.MOVEMENT, KeystrokesRow.SPACEBAR, KeystrokesRow.MOUSE, KeystrokesRow.SPRINT_SNEAK),
            resolveKeystrokesRows(arrayOf("Movement", "Spacebar", "Mouse", "Sprint", "Sneak")),
        )
    }

    @Test
    fun sneakThenSprintPairsWithSneakOnLeft() {
        assertEquals(
            listOf(KeystrokesRow.MOVEMENT, KeystrokesRow.SNEAK_SPRINT, KeystrokesRow.SPACEBAR),
            resolveKeystrokesRows(arrayOf("Movement", "Sneak", "Sprint", "Spacebar")),
        )
    }

    @Test
    fun nonAdjacentSprintAndSneakPairAtFirstSlot() {
        assertEquals(
            listOf(KeystrokesRow.MOVEMENT, KeystrokesRow.SPRINT_SNEAK, KeystrokesRow.SPACEBAR, KeystrokesRow.MOUSE),
            resolveKeystrokesRows(arrayOf("Movement", "Sprint", "Spacebar", "Sneak", "Mouse")),
        )
    }

    @Test
    fun fullWidthKeyLabelsDropSidePrefix() {
        assertEquals("Control", formatKeyLabel("Left Control", compact = false))
        assertEquals("Control", formatKeyLabel("Right Control", compact = false))
        assertEquals("Shift", formatKeyLabel("Left Shift", compact = false))
        assertEquals("Shift", formatKeyLabel("Right Shift", compact = false))
        assertEquals("Alt", formatKeyLabel("Left Alt", compact = false))
        assertEquals("Y", formatKeyLabel("Y", compact = false))
    }

    @Test
    fun compactKeyLabelsAbbreviateModifiersAndPreserveCustomKeys() {
        assertEquals("CTRL", formatKeyLabel("Left Control", compact = true))
        assertEquals("CTRL", formatKeyLabel("Right Control", compact = true))
        assertEquals("SHFT", formatKeyLabel("Left Shift", compact = true))
        assertEquals("SHFT", formatKeyLabel("Right Shift", compact = true))
        assertEquals("ALT", formatKeyLabel("Left Alt", compact = true))
        assertEquals("CAPS", formatKeyLabel("Caps Lock", compact = true))
        assertEquals("R", formatKeyLabel("R", compact = true))
        assertEquals("Y", formatKeyLabel("Y", compact = true))
    }

    @Test
    fun fitLabelScaleKeepsShortLabelsAndShrinksOverflow() {
        assertEquals(1f, fitLabelScale(1f, 23f, 25f), 1e-4f)
        assertEquals(23f / 29f, fitLabelScale(1f, 29f, 25f), 1e-4f)
    }
}
