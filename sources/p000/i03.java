package p000;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class i03 extends z80 {

    /* JADX INFO: renamed from: a */
    public l03 f6889a;

    /* JADX INFO: renamed from: b */
    public String f6890b;

    /* JADX INFO: renamed from: c */
    public List f6891c;

    /* JADX INFO: renamed from: d */
    public boolean f6892d;

    /* JADX INFO: renamed from: e */
    public int f6893e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f6894f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ l03 f6895v;

    /* JADX INFO: renamed from: w */
    public int f6896w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i03(l03 l03Var, Continuation<? super i03> continuation) {
        super(continuation);
        this.f6895v = l03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6894f = obj;
        this.f6896w |= Integer.MIN_VALUE;
        return this.f6895v.m7015b(null, false, this);
    }
}
