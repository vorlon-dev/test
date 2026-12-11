package p000;

import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class by2 extends z80 {

    /* JADX INFO: renamed from: a */
    public JSONArray f1858a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f1859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ fy2 f1860c;

    /* JADX INFO: renamed from: d */
    public int f1861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by2(fy2 fy2Var, Continuation<? super by2> continuation) {
        super(continuation);
        this.f1860c = fy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1859b = obj;
        this.f1861d |= Integer.MIN_VALUE;
        return this.f1860c.m3976a(null, null, this);
    }
}
