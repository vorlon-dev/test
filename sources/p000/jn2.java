package p000;

import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 extends z80 {

    /* JADX INFO: renamed from: a */
    public FileOutputStream f8575a;

    /* JADX INFO: renamed from: b */
    public long f8576b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f8577c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ kn2 f8578d;

    /* JADX INFO: renamed from: e */
    public int f8579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn2(kn2 kn2Var, z80 z80Var) {
        super(z80Var);
        this.f8578d = kn2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8577c = obj;
        this.f8579e |= Integer.MIN_VALUE;
        return kn2.m6883a(this.f8578d, null, this);
    }
}
