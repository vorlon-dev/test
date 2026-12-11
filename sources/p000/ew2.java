package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ew2 extends z80 {

    /* JADX INFO: renamed from: a */
    public lw2 f4622a;

    /* JADX INFO: renamed from: b */
    public Object f4623b;

    /* JADX INFO: renamed from: c */
    public Object f4624c;

    /* JADX INFO: renamed from: d */
    public Object f4625d;

    /* JADX INFO: renamed from: e */
    public Object f4626e;

    /* JADX INFO: renamed from: f */
    public int f4627f;

    /* JADX INFO: renamed from: v */
    public int f4628v;

    /* JADX INFO: renamed from: w */
    public long f4629w;

    /* JADX INFO: renamed from: x */
    public /* synthetic */ Object f4630x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ lw2 f4631y;

    /* JADX INFO: renamed from: z */
    public int f4632z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew2(lw2 lw2Var, Continuation<? super ew2> continuation) {
        super(continuation);
        this.f4631y = lw2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4630x = obj;
        this.f4632z |= Integer.MIN_VALUE;
        return this.f4631y.m7314e(null, 0, null, null, 0L, this);
    }
}
