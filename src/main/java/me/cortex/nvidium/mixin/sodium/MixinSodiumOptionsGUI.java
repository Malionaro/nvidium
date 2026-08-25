package me.cortex.nvidium.mixin.sodium;

// Sodium 0.8: SodiumOptionsGUI does not exist anymore (replaced by VideoSettingsScreen + ConfigEntryPoint).
// Config page is now registered via ConfigGuiBuilder implements ConfigEntryPoint (see ConfigGuiBuilder.java:14).
// Shader-reload flag handling is done via Sodium's flag system, no mixin needed.
// Kept as stub to keep mixin JSON valid until cleanup worker removes entry.
public class MixinSodiumOptionsGUI {
}
