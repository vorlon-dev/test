package p000;

import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ey2 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f4666a;

    /* JADX INFO: renamed from: b */
    public Object f4667b;

    /* JADX INFO: renamed from: c */
    public String f4668c;

    /* JADX INFO: renamed from: d */
    public JSONObject f4669d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f4670e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ fy2 f4671f;

    /* JADX INFO: renamed from: v */
    public int f4672v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey2(fy2 fy2Var, Continuation<? super ey2> continuation) {
        super(continuation);
        this.f4671f = fy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4670e = obj;
        this.f4672v |= Integer.MIN_VALUE;
        return this.f4671f.m3980e(null, null, null, this);
    }
}
