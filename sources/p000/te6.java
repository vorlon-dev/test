package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class te6 extends we6 {

    /* JADX INFO: renamed from: b */
    public int f16066b;

    @Override // p000.we6
    /* JADX INFO: renamed from: a */
    public final String mo9828a() {
        return "com/google/android/libraries/phenotype/client/Phlogger".replace('/', '.');
    }

    @Override // p000.we6
    /* JADX INFO: renamed from: b */
    public final String mo9829b() {
        return "logInternal";
    }

    @Override // p000.we6
    /* JADX INFO: renamed from: c */
    public final int mo9830c() {
        return 44;
    }

    @Override // p000.we6
    /* JADX INFO: renamed from: d */
    public final String mo9831d() {
        return "Phlogger.java".substring("Phlogger.java".lastIndexOf(File.separatorChar) + 1);
    }

    @Override // p000.we6
    /* JADX INFO: renamed from: e */
    public final String mo10010e() {
        return "Phlogger.java";
    }

    public final boolean equals(Object obj) {
        return obj instanceof te6;
    }

    public final int hashCode() {
        int i = this.f16066b;
        if (i != 0) {
            return i;
        }
        this.f16066b = -1391114360;
        return -1391114360;
    }
}
