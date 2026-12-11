package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pg0 extends z80 {

    /* JADX INFO: renamed from: a */
    public boolean f13416a;

    /* JADX INFO: renamed from: b */
    public Object f13417b;

    /* JADX INFO: renamed from: c */
    public bm3 f13418c;

    /* JADX INFO: renamed from: d */
    public Serializable f13419d;

    /* JADX INFO: renamed from: e */
    public int f13420e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f13421f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ tg0 f13422v;

    /* JADX INFO: renamed from: w */
    public int f13423w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg0(tg0 tg0Var, z80 z80Var) {
        super(z80Var);
        this.f13422v = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13421f = obj;
        this.f13423w |= Integer.MIN_VALUE;
        return tg0.m10019g(this.f13422v, false, this);
    }
}
