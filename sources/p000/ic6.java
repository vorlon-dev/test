package p000;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ic6 {

    /* JADX INFO: renamed from: a */
    public int f7133a;

    /* JADX INFO: renamed from: b */
    public final int f7134b;

    /* JADX INFO: renamed from: c */
    public ic6 f7135c;

    /* JADX INFO: renamed from: d */
    public final HashMap f7136d = new HashMap(0);

    public ic6(int i, int i2) {
        if (i > i2) {
            a73.m203n();
            throw null;
        }
        this.f7133a = i;
        this.f7134b = i2;
        this.f7135c = null;
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        return vc4.m10663p(iIdentityHashCode, "Node", new StringBuilder(String.valueOf(iIdentityHashCode).length() + 4));
    }
}
