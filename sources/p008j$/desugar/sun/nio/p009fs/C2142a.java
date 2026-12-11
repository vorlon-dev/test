package p008j$.desugar.sun.nio.p009fs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2142a {

    /* JADX INFO: renamed from: a */
    public Set f7678a;

    /* JADX INFO: renamed from: b */
    public Map f7679b;

    /* JADX INFO: renamed from: c */
    public boolean f7680c;

    /* JADX INFO: renamed from: a */
    public final void m5827a(String str, Object obj) {
        ((HashMap) this.f7679b).put(str, obj);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5828b(String str) {
        return this.f7680c || ((HashSet) this.f7678a).contains(str);
    }
}
