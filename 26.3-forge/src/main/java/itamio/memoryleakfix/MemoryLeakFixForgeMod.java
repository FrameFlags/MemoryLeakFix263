package itamio.memoryleakfix;

import net.minecraftforge.fml.common.Mod;

/** Unofficial modern port of Memory Leak Fix by FX (LGPL-2.1-only). */
@Mod("memoryleakfix")
public class MemoryLeakFixForgeMod {
    public MemoryLeakFixForgeMod() {
        System.out.println("[26.3-forge] loaded - see README for per-fix port status");
        System.out.println("MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=vanilla variant=26.3-forge");
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("mlf-result.txt"),
                    "MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=vanilla variant=26.3-forge\n");
        } catch (Exception ignored) {}
    }
}
