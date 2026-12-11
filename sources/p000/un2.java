package p000;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class un2 implements x94, Serializable {

    /* JADX INFO: renamed from: a */
    public final int f17090a;

    public un2() {
        dc0.m2970K(2, "expectedValuesPerKey");
        this.f17090a = 2;
    }

    @Override // p000.x94
    public final Object get() {
        return new ArrayList(this.f17090a);
    }
}
