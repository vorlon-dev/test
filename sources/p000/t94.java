package p000;

import android.app.PendingIntent;
import java.security.SecureRandom;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class t94 extends z80 {

    /* JADX INFO: renamed from: A */
    public /* synthetic */ Object f15966A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ u94 f15967B;

    /* JADX INFO: renamed from: C */
    public int f15968C;

    /* JADX INFO: renamed from: a */
    public u94 f15969a;

    /* JADX INFO: renamed from: b */
    public yv2 f15970b;

    /* JADX INFO: renamed from: c */
    public uv2.C2892a f15971c;

    /* JADX INFO: renamed from: d */
    public JSONObject f15972d;

    /* JADX INFO: renamed from: e */
    public gy1 f15973e;

    /* JADX INFO: renamed from: f */
    public String f15974f;

    /* JADX INFO: renamed from: v */
    public SecureRandom f15975v;

    /* JADX INFO: renamed from: w */
    public PendingIntent f15976w;

    /* JADX INFO: renamed from: x */
    public Integer f15977x;

    /* JADX INFO: renamed from: y */
    public int f15978y;

    /* JADX INFO: renamed from: z */
    public boolean f15979z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t94(u94 u94Var, Continuation<? super t94> continuation) {
        super(continuation);
        this.f15967B = u94Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f15966A = obj;
        this.f15968C |= Integer.MIN_VALUE;
        return this.f15967B.m10340b(null, null, 0, this);
    }
}
