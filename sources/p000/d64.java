package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d64 extends z80 {

    /* JADX INFO: renamed from: a */
    public y21 f3473a;

    /* JADX INFO: renamed from: b */
    public f64 f3474b;

    /* JADX INFO: renamed from: c */
    public f12 f3475c;

    /* JADX INFO: renamed from: d */
    public Object f3476d;

    /* JADX INFO: renamed from: e */
    public Object f3477e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3478f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ e64 f3479v;

    /* JADX INFO: renamed from: w */
    public int f3480w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d64(e64 e64Var, Continuation continuation) {
        super(continuation);
        this.f3479v = e64Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3478f = obj;
        this.f3480w |= Integer.MIN_VALUE;
        return this.f3479v.collect(null, this);
    }
}
