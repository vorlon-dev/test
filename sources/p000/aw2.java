package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class aw2 extends z80 {

    /* JADX INFO: renamed from: a */
    public lw2 f1160a;

    /* JADX INFO: renamed from: b */
    public yv2 f1161b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f1162c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ lw2 f1163d;

    /* JADX INFO: renamed from: e */
    public int f1164e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw2(lw2 lw2Var, Continuation<? super aw2> continuation) {
        super(continuation);
        this.f1163d = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1162c = obj;
        this.f1164e |= Integer.MIN_VALUE;
        return this.f1163d.m7310a(null, this);
    }
}
