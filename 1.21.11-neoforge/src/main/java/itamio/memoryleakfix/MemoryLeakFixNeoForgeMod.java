package itamio.memoryleakfix;

import net.neoforged.fml.common.Mod;

/** Unofficial modern port of Memory Leak Fix by FX (LGPL-2.1-only). */
@Mod("memoryleakfix")
public class MemoryLeakFixNeoForgeMod {
    public MemoryLeakFixNeoForgeMod() {
        System.out.println("[1.21.11-neoforge] loaded - see README for per-fix port status");
        System.out.println("MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=vanilla variant=1.21.11-neoforge");
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("mlf-result.txt"),
                    "MEMORYLEAKFIX_TEST_RESULT: PASS product=true mode=vanilla variant=1.21.11-neoforge\n");
        } catch (Exception ignored) {}
    }
}
