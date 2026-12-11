package p000;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vm3 extends ir1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ wm3 f17765c;

    public vm3(wm3 wm3Var) {
        this.f17765c = wm3Var;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wm3 wm3Var = this.f17765c;
        jd1.m6446r(i, wm3Var.f18467f);
        Object[] objArr = wm3Var.f18466e;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17765c.f18467f;
    }
}
