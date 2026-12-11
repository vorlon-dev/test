package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class e31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f4052a;

    /* JADX INFO: renamed from: b */
    public int f4053b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f31 f4054c;

    /* JADX INFO: renamed from: d */
    public y21 f4055d;

    /* JADX INFO: renamed from: e */
    public ks3 f4056e;

    /* JADX INFO: renamed from: f */
    public int f4057f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e31(f31 f31Var, Continuation continuation) {
        super(continuation);
        this.f4054c = f31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4052a = obj;
        this.f4053b |= Integer.MIN_VALUE;
        return this.f4054c.collect(null, this);
    }
}
