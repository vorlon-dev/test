package p000;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 extends z80 {

    /* JADX INFO: renamed from: a */
    public Serializable f11124a;

    /* JADX INFO: renamed from: b */
    public Iterator f11125b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11126c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ qf0 f11127d;

    /* JADX INFO: renamed from: e */
    public int f11128e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf0(qf0 qf0Var, z80 z80Var) {
        super(z80Var);
        this.f11127d = qf0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11126c = obj;
        this.f11128e |= Integer.MIN_VALUE;
        return qf0.m9192a(this.f11127d, null, null, this);
    }
}
