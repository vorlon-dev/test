package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class g31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f5567a;

    /* JADX INFO: renamed from: b */
    public int f5568b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ d31 f5569c;

    /* JADX INFO: renamed from: d */
    public y21 f5570d;

    /* JADX INFO: renamed from: e */
    public int f5571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g31(d31 d31Var, Continuation continuation) {
        super(continuation);
        this.f5569c = d31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5567a = obj;
        this.f5568b |= Integer.MIN_VALUE;
        return this.f5569c.collect(null, this);
    }
}
