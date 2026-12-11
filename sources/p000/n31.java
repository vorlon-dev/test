package p000;

import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class n31 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f10945a;

    /* JADX INFO: renamed from: b */
    public int f10946b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ j31 f10947c;

    /* JADX INFO: renamed from: d */
    public Object f10948d;

    /* JADX INFO: renamed from: e */
    public int f10949e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n31(j31 j31Var, Continuation continuation) {
        super(continuation);
        this.f10947c = j31Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f10945a = obj;
        this.f10946b |= Integer.MIN_VALUE;
        return this.f10947c.emit(null, this);
    }
}
