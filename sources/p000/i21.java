package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i21 extends z80 {

    /* JADX INFO: renamed from: a */
    public Map f6922a;

    /* JADX INFO: renamed from: b */
    public Iterator f6923b;

    /* JADX INFO: renamed from: c */
    public lz3 f6924c;

    /* JADX INFO: renamed from: d */
    public Map f6925d;

    /* JADX INFO: renamed from: e */
    public Object f6926e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f6927f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ j21 f6928v;

    /* JADX INFO: renamed from: w */
    public int f6929w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i21(j21 j21Var, z80 z80Var) {
        super(z80Var);
        this.f6928v = j21Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6927f = obj;
        this.f6929w |= Integer.MIN_VALUE;
        return this.f6928v.m6229b(this);
    }
}
