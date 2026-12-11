package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class m31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f10324a;

    /* JADX INFO: renamed from: b */
    public int f10325b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ f31 f10326c;

    /* JADX INFO: renamed from: d */
    public j31 f10327d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m31(f31 f31Var, Continuation continuation) {
        super(continuation);
        this.f10326c = f31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10324a = obj;
        this.f10325b |= Integer.MIN_VALUE;
        return this.f10326c.collect(null, this);
    }
}
