package io.ktor.utils.p007io;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteChannel_jvmKt {
    private static final String DEVELOPMENT_MODE_KEY = "io.ktor.development";

    public static final boolean getDEVELOPMENT_MODE() {
        String property = System.getProperty(DEVELOPMENT_MODE_KEY);
        return property != null && Boolean.parseBoolean(property);
    }
}
