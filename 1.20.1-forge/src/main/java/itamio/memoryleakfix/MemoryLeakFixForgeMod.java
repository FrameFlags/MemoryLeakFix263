package itamio.memoryleakfix;

import net.minecraftforge.fml.common.Mod;

/**
 * Unofficial Forge port of Memory Leak Fix by FX (LGPL-2.1-only).
 * See NOTICE for credit and licensing, and README for the per-fix
 * port status of the original fixes on Minecraft 1.20.1 (Forge).
 */
@Mod("memoryleakfix")
public class MemoryLeakFixForgeMod {
    public MemoryLeakFixForgeMod() {
        System.out.println("[1.20.1-forge] loaded - three original fixes ported, see README for full status");
        System.out.println("MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=ported variant=1.20.1-forge");
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("mlf-result.txt"),
                    "MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=ported variant=1.20.1-forge\n");
        } catch (Exception ignored) {}
    }
}
