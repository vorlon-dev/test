package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class z21 extends z80 {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f20226a;

    /* JADX INFO: renamed from: b */
    public int f20227b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ hg0 f20228c;

    /* JADX INFO: renamed from: d */
    public y21 f20229d;

    /* JADX INFO: renamed from: e */
    public Iterator f20230e;

    /* JADX INFO: renamed from: f */
    public int f20231f;

    /* JADX INFO: renamed from: v */
    public int f20232v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z21(hg0 hg0Var, Continuation continuation) {
        super(continuation);
        this.f20228c = hg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f20226a = obj;
        this.f20227b |= Integer.MIN_VALUE;
        return this.f20228c.collect(null, this);
    }
}
