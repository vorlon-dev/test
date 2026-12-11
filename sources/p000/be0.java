package p000;

import android.content.Context;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class be0 implements bo1 {
    public static final C0475a Companion = new C0475a(null);

    /* JADX INFO: renamed from: a */
    public final mk1 f1466a;

    /* JADX INFO: renamed from: b */
    public final ck1 f1467b;

    /* JADX INFO: renamed from: c */
    public final xk1 f1468c;

    /* JADX INFO: renamed from: d */
    public final a42 f1469d;

    /* JADX INFO: renamed from: e */
    public final rq1 f1470e;

    /* JADX INFO: renamed from: f */
    public final bb4 f1471f;

    /* JADX INFO: renamed from: be0$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0476b extends o52 implements l91 {
        public C0476b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            be0 be0Var = be0.this;
            String strName = ((jm0) be0Var.f1468c).m6544a().name();
            o53.f11607a.getClass();
            String strM7961a = o53.m7961a();
            AndroidUtils androidUtils = AndroidUtils.f3031a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) be0Var.f1467b).f3046e;
            context.getClass();
            androidUtils.getClass();
            return new ae0(strName, strM7961a, AndroidUtils.m2591a(context), "AndroidPush", Build.MODEL, Build.VERSION.RELEASE);
        }
    }

    public be0(mk1 mk1Var, ck1 ck1Var, xk1 xk1Var, a42 a42Var, rq1 rq1Var) {
        mk1Var.getClass();
        ck1Var.getClass();
        xk1Var.getClass();
        a42Var.getClass();
        rq1Var.getClass();
        this.f1466a = mk1Var;
        this.f1467b = ck1Var;
        this.f1468c = xk1Var;
        this.f1469d = a42Var;
        this.f1470e = rq1Var;
        this.f1471f = new bb4(new C0476b());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p000.bo1
    /* JADX INFO: renamed from: a */
    public final Object mo1429a(List list, Continuation continuation) {
        de0 de0Var;
        if (continuation instanceof de0) {
            de0Var = (de0) continuation;
            int i = de0Var.f3607c;
            if ((i & Integer.MIN_VALUE) != 0) {
                de0Var.f3607c = i - Integer.MIN_VALUE;
            } else {
                de0Var = new de0(this, continuation);
            }
        } else {
            de0Var = new de0(this, continuation);
        }
        de0 de0Var2 = de0Var;
        Object obj = de0Var2.f3605a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = de0Var2.f3607c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                v53 v53Var = (v53) h10.m4361C0(list);
                if (v53Var instanceof vj4) {
                    String strM3896b = fu0.m3896b(v53Var, this.f1469d, this.f1470e);
                    mk1 mk1Var = this.f1466a;
                    String appId = ((vj4) v53Var).getAppId();
                    String onesignalId = ((vj4) v53Var).getOnesignalId();
                    String externalId = v53Var.getExternalId();
                    long timeStamp = ((vj4) v53Var).getTimeStamp();
                    String eventName = ((vj4) v53Var).getEventName();
                    String eventProperties = ((vj4) v53Var).getEventProperties();
                    ae0 ae0Var = (ae0) this.f1471f.getValue();
                    de0Var2.f3607c = 1;
                    if (((yd0) mk1Var).m11589a(appId, onesignalId, externalId, timeStamp, eventName, eventProperties, ae0Var, strM3896b, de0Var2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return new vt0(wt0.SUCCESS, null, null, null, null, null, null, 126, null);
        } catch (C2924vm e) {
            ss2.f15676a.getClass();
            int i3 = ce0.f2194a[ss2.m9906a(e.f17760a).ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? new vt0(wt0.FAIL_NORETRY, null, null, null, null, null, null, 126, null) : new vt0(wt0.FAIL_UNAUTHORIZED, null, null, e.f17762c, null, null, null, 118, null);
            }
            return new vt0(wt0.FAIL_RETRY, null, null, e.f17762c, null, null, null, 118, null);
        }
    }

    @Override // p000.bo1
    /* JADX INFO: renamed from: b */
    public final List mo1430b() {
        return jd1.m6413S("custom-event");
    }

    /* JADX INFO: renamed from: be0$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C0475a {
        public /* synthetic */ C0475a(si0 si0Var) {
            this();
        }

        private C0475a() {
        }
    }
}
