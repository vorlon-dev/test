package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xs2 {

    /* JADX INFO: renamed from: a */
    public final g60 f19154a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f19155b;

    public xs2(mp1 mp1Var, g60 g60Var) {
        mp1Var.getClass();
        g60Var.getClass();
        this.f19154a = g60Var;
        this.f19155b = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11388a(String str) {
        str.getClass();
        Long l = (Long) this.f19155b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue() >= ((e60) this.f19154a.m10556a()).getOpRepoPostCreateDelay();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11389b(String str) {
        str.getClass();
        Long l = (Long) this.f19155b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue() <= ((e60) this.f19154a.m10556a()).getOpRepoPostCreateRetryUpTo();
        }
        return false;
    }
}
