package okhttp3.internal.cache;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.C1466g5;
import p000.C2869ud;
import p000.da3;
import p000.fm3;
import p000.h44;
import p000.l10;
import p000.mz0;
import p000.u32;
import p000.x34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DiskLruCache$fileSystem$1 extends mz0 {

    /* JADX INFO: renamed from: b */
    public final mz0 f12260b;

    public DiskLruCache$fileSystem$1(mz0 mz0Var) {
        mz0Var.getClass();
        this.f12260b = mz0Var;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: L */
    public final List mo3269L(da3 da3Var) {
        List<da3> listMo3269L = this.f12260b.mo3269L(da3Var);
        ArrayList arrayList = new ArrayList();
        for (da3 da3Var2 : listMo3269L) {
            da3Var2.getClass();
            arrayList.add(da3Var2);
        }
        l10.m7024u0(arrayList);
        return arrayList;
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: S */
    public final C1466g5 mo3270S(da3 da3Var) {
        da3Var.getClass();
        C1466g5 c1466g5Mo3270S = this.f12260b.mo3270S(da3Var);
        if (c1466g5Mo3270S == null) {
            return null;
        }
        da3 da3Var2 = (da3) c1466g5Mo3270S.f5614d;
        if (da3Var2 == null) {
            return c1466g5Mo3270S;
        }
        boolean z = c1466g5Mo3270S.f5612b;
        boolean z2 = c1466g5Mo3270S.f5613c;
        Long l = (Long) c1466g5Mo3270S.f5615e;
        Long l2 = (Long) c1466g5Mo3270S.f5616f;
        Long l3 = (Long) c1466g5Mo3270S.f5617g;
        Long l4 = (Long) c1466g5Mo3270S.f5618h;
        Map map = (Map) c1466g5Mo3270S.f5619i;
        map.getClass();
        return new C1466g5(z, z2, da3Var2, l, l2, l3, l4, map);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: T */
    public final u32 mo3271T(da3 da3Var) {
        return this.f12260b.mo3271T(da3Var);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: U */
    public final x34 mo3272U(da3 da3Var) {
        da3Var.getClass();
        da3 da3VarM2944b = da3Var.m2944b();
        if (da3VarM2944b != null) {
            C2869ud c2869ud = new C2869ud();
            while (da3VarM2944b != null && !m7597z(da3VarM2944b)) {
                c2869ud.addFirst(da3VarM2944b);
                da3VarM2944b = da3VarM2944b.m2944b();
            }
            Iterator<E> it = c2869ud.iterator();
            while (it.hasNext()) {
                mo3276o((da3) it.next());
            }
        }
        return this.f12260b.mo3272U(da3Var);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: V */
    public final h44 mo3273V(da3 da3Var) {
        da3Var.getClass();
        return this.f12260b.mo3273V(da3Var);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: b */
    public final x34 mo3274b(da3 da3Var) {
        da3Var.getClass();
        return this.f12260b.mo3274b(da3Var);
    }

    @Override // p000.mz0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12260b.close();
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: i */
    public final void mo3275i(da3 da3Var, da3 da3Var2) {
        da3Var.getClass();
        da3Var2.getClass();
        this.f12260b.mo3275i(da3Var, da3Var2);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: o */
    public final void mo3276o(da3 da3Var) {
        da3Var.getClass();
        this.f12260b.mo3276o(da3Var);
    }

    @Override // p000.mz0
    /* JADX INFO: renamed from: p */
    public final void mo3277p(da3 da3Var) {
        da3Var.getClass();
        this.f12260b.mo3277p(da3Var);
    }

    public final String toString() {
        return fm3.m3701a(DiskLruCache$fileSystem$1.class).m3239f() + '(' + this.f12260b + ')';
    }
}
