package p000;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gj5 extends id5 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ jj5 f5952e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj5(jj5 jj5Var) {
        super(1);
        this.f5952e = jj5Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        jj5 jj5Var = this.f5952e;
        oq4.m8588a0(i, jj5Var.f8505v);
        Object[] objArr = jj5Var.f8504f;
        int i2 = i * 2;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5952e.f8505v;
    }
}
