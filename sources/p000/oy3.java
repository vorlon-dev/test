package p000;

import android.util.Log;
import com.google.firebase.C0618a;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oy3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public ox1 f13007a;

    /* JADX INFO: renamed from: b */
    public qy3 f13008b;

    /* JADX INFO: renamed from: c */
    public ky3 f13009c;

    /* JADX INFO: renamed from: d */
    public C0618a f13010d;

    /* JADX INFO: renamed from: e */
    public iy3 f13011e;

    /* JADX INFO: renamed from: f */
    public qz3 f13012f;

    /* JADX INFO: renamed from: v */
    public int f13013v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ qy3 f13014w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ iy3 f13015x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy3(qy3 qy3Var, iy3 iy3Var, Continuation continuation) {
        super(2, continuation);
        this.f13014w = qy3Var;
        this.f13015x = iy3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new oy3(this.f13014w, this.f13015x, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((oy3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object objM9419a;
        Object objM7886a;
        ox1 ox1Var;
        ky3 ky3Var;
        C0618a c0618a;
        qz3 qz3Var;
        iy3 iy3Var;
        Object objM6229b;
        C0618a c0618a2;
        qz3 qz3Var2;
        gb0 gb0Var;
        lf0 lf0Var;
        lf0 lf0Var2;
        lf0 lf0Var3;
        lf0 lf0Var4;
        gb0 gb0Var2;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f13013v;
        qy3 qy3Var = this.f13014w;
        if (i == 0) {
            AbstractC2425a.m6890b(obj);
            this.f13013v = 1;
            objM9419a = qy3.m9419a(qy3Var, this);
            if (objM9419a != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            AbstractC2425a.m6890b(obj);
            objM9419a = obj;
        } else {
            if (i == 2) {
                AbstractC2425a.m6890b(obj);
                objM7886a = obj;
                ox1Var = (ox1) objM7886a;
                ky3Var = ky3.f9539a;
                c0618a = qy3Var.f14455a;
                qz3Var = qy3Var.f14457c;
                j21 j21Var = j21.f8122a;
                this.f13007a = ox1Var;
                this.f13008b = qy3Var;
                this.f13009c = ky3Var;
                this.f13010d = c0618a;
                iy3Var = this.f13015x;
                this.f13011e = iy3Var;
                this.f13012f = qz3Var;
                this.f13013v = 3;
                objM6229b = j21Var.m6229b(this);
                if (objM6229b != coroutine_suspended) {
                    c0618a2 = c0618a;
                    qz3Var2 = qz3Var;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qz3Var2 = this.f13012f;
            iy3 iy3Var2 = this.f13011e;
            c0618a2 = this.f13010d;
            ky3Var = this.f13009c;
            qy3Var = this.f13008b;
            ox1 ox1Var2 = this.f13007a;
            AbstractC2425a.m6890b(obj);
            iy3Var = iy3Var2;
            ox1Var = ox1Var2;
            objM6229b = obj;
        }
        Map map = (Map) objM6229b;
        String str = ox1Var.f12991a;
        String str2 = ox1Var.f12992b;
        ky3Var.getClass();
        c0618a2.getClass();
        iy3Var.getClass();
        qz3Var2.getClass();
        map.getClass();
        str2.getClass();
        String str3 = iy3Var.f7633a;
        String str4 = iy3Var.f7634b;
        int i2 = iy3Var.f7635c;
        long j = iy3Var.f7636d;
        gb0Var = (gb0) map.get(lz3.f10278b);
        lf0Var = lf0.COLLECTION_DISABLED;
        lf0Var2 = lf0.COLLECTION_ENABLED;
        lf0Var3 = lf0.COLLECTION_SDK_NOT_INSTALLED;
        if (gb0Var == null) {
            lf0Var4 = lf0Var3;
        } else if (gb0Var.f5733a.m4045a()) {
            lf0Var4 = lf0Var2;
        } else {
            lf0Var4 = lf0Var;
        }
        gb0Var2 = (gb0) map.get(lz3.f10277a);
        if (gb0Var2 == null) {
            lf0Var = lf0Var3;
        } else if (gb0Var2.f5733a.m4045a()) {
            lf0Var = lf0Var2;
        }
        jy3 jy3Var = new jy3(new sy3(str3, str4, i2, j, new mf0(lf0Var4, lf0Var, qz3Var2.m9431a()), str, str2), ky3.m7003a(c0618a2));
        ny3 ny3Var = qy3.Companion;
        qy3Var.getClass();
        try {
            qy3Var.f14458d.m3446a(jy3Var);
            Log.d("FirebaseSessions", "Successfully logged Session Start event.");
        } catch (RuntimeException e) {
            Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
        }
        return Unit.INSTANCE;
        if (((Boolean) objM9419a).booleanValue()) {
            nx1 nx1Var = ox1.Companion;
            m11 m11Var = qy3Var.f14456b;
            this.f13013v = 2;
            objM7886a = nx1Var.m7886a(m11Var, this);
            if (objM7886a != coroutine_suspended) {
                ox1Var = (ox1) objM7886a;
                ky3Var = ky3.f9539a;
                c0618a = qy3Var.f14455a;
                qz3Var = qy3Var.f14457c;
                j21 j21Var2 = j21.f8122a;
                this.f13007a = ox1Var;
                this.f13008b = qy3Var;
                this.f13009c = ky3Var;
                this.f13010d = c0618a;
                iy3Var = this.f13015x;
                this.f13011e = iy3Var;
                this.f13012f = qz3Var;
                this.f13013v = 3;
                objM6229b = j21Var2.m6229b(this);
                if (objM6229b != coroutine_suspended) {
                    c0618a2 = c0618a;
                    qz3Var2 = qz3Var;
                    Map map2 = (Map) objM6229b;
                    String str5 = ox1Var.f12991a;
                    String str6 = ox1Var.f12992b;
                    ky3Var.getClass();
                    c0618a2.getClass();
                    iy3Var.getClass();
                    qz3Var2.getClass();
                    map2.getClass();
                    str6.getClass();
                    String str7 = iy3Var.f7633a;
                    String str8 = iy3Var.f7634b;
                    int i3 = iy3Var.f7635c;
                    long j2 = iy3Var.f7636d;
                    gb0Var = (gb0) map2.get(lz3.f10278b);
                    lf0Var = lf0.COLLECTION_DISABLED;
                    lf0Var2 = lf0.COLLECTION_ENABLED;
                    lf0Var3 = lf0.COLLECTION_SDK_NOT_INSTALLED;
                    if (gb0Var == null) {
                        lf0Var4 = lf0Var3;
                    } else if (gb0Var.f5733a.m4045a()) {
                        lf0Var4 = lf0Var2;
                    } else {
                        lf0Var4 = lf0Var;
                    }
                    gb0Var2 = (gb0) map2.get(lz3.f10277a);
                    if (gb0Var2 == null) {
                        lf0Var = lf0Var3;
                    } else if (gb0Var2.f5733a.m4045a()) {
                        lf0Var = lf0Var2;
                    }
                    jy3 jy3Var2 = new jy3(new sy3(str7, str8, i3, j2, new mf0(lf0Var4, lf0Var, qz3Var2.m9431a()), str5, str6), ky3.m7003a(c0618a2));
                    ny3 ny3Var2 = qy3.Companion;
                    qy3Var.getClass();
                    qy3Var.f14458d.m3446a(jy3Var2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
