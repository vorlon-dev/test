package p000;

import android.app.Activity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xs1 extends z80 {

    /* JADX INFO: renamed from: a */
    public rs1 f19147a;

    /* JADX INFO: renamed from: b */
    public at1 f19148b;

    /* JADX INFO: renamed from: c */
    public et1 f19149c;

    /* JADX INFO: renamed from: d */
    public Activity f19150d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f19151e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ rs1 f19152f;

    /* JADX INFO: renamed from: v */
    public int f19153v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(rs1 rs1Var, Continuation<? super xs1> continuation) {
        super(continuation);
        this.f19152f = rs1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f19151e = obj;
        this.f19153v |= Integer.MIN_VALUE;
        rs1.C2758a c2758a = rs1.Companion;
        return this.f19152f.m9647e(null, null, this);
    }
}
