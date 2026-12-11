package p000;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ov1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f12950a;

    /* JADX INFO: renamed from: b */
    public at1 f12951b;

    /* JADX INFO: renamed from: c */
    public List f12952c;

    /* JADX INFO: renamed from: d */
    public Iterator f12953d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f12954e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ uu1 f12955f;

    /* JADX INFO: renamed from: v */
    public int f12956v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov1(uu1 uu1Var, Continuation<? super ov1> continuation) {
        super(continuation);
        this.f12955f = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f12954e = obj;
        this.f12956v |= Integer.MIN_VALUE;
        return this.f12955f.m10456K(null, null, this);
    }
}
