package p000;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a40 extends c40 {
    /* JADX INFO: renamed from: g */
    public static c40 m151g(int i) {
        if (i < 0) {
            return c40.f2030b;
        }
        return i > 0 ? c40.f2031c : c40.f2029a;
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: a */
    public final c40 mo152a(int i, int i2) {
        return m151g(Integer.compare(i, i2));
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: b */
    public final c40 mo153b(long j, long j2) {
        return m151g(Long.compare(j, j2));
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: c */
    public final c40 mo154c(Object obj, Object obj2, Comparator comparator) {
        return m151g(comparator.compare(obj, obj2));
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: d */
    public final c40 mo155d(boolean z, boolean z2) {
        return m151g(Boolean.compare(z, z2));
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: e */
    public final c40 mo156e(boolean z, boolean z2) {
        return m151g(Boolean.compare(z2, z));
    }

    @Override // p000.c40
    /* JADX INFO: renamed from: f */
    public final int mo157f() {
        return 0;
    }
}
