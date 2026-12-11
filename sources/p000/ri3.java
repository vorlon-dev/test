package p000;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.ktor.sse.ServerSentEventKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ri3 extends mi3 {
    public static final C2747a Companion = new C2747a(null);

    /* JADX INFO: renamed from: d */
    public final ck1 f14782d;

    /* JADX INFO: renamed from: e */
    public final String f14783e;

    /* JADX INFO: renamed from: f */
    public final String f14784f;

    /* JADX INFO: renamed from: g */
    public final String f14785g;

    /* JADX INFO: renamed from: h */
    public C0618a f14786h;

    /* JADX INFO: renamed from: i */
    public String f14787i;

    /* JADX INFO: renamed from: j */
    public C0618a f14788j;

    /* JADX INFO: renamed from: k */
    public String f14789k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri3(g60 g60Var, ck1 ck1Var, le1 le1Var, xk1 xk1Var) {
        super(xk1Var, g60Var, le1Var);
        g60Var.getClass();
        ck1Var.getClass();
        le1Var.getClass();
        xk1Var.getClass();
        this.f14782d = ck1Var;
        rv0 fcmParams = ((e60) g60Var.m10556a()).getFcmParams();
        String projectId = fcmParams.getProjectId();
        this.f14783e = projectId == null ? "onesignal-shared-public" : projectId;
        String appId = fcmParams.getAppId();
        this.f14784f = appId == null ? "1:754795614042:android:c682b8144a8dd52bc1ad63" : appId;
        byte[] bArrDecode = Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0);
        bArrDecode.getClass();
        String str = new String(bArrDecode, C2542my.f10865b);
        String apiKey = fcmParams.getApiKey();
        this.f14785g = apiKey != null ? apiKey : str;
    }

    /* JADX INFO: renamed from: i */
    public static String m9513i(C0618a c0618a) {
        zv0 zv0Var = zv0.f20762a;
        c0618a.m2200a();
        x11 x11Var = c0618a.f2643c;
        String str = x11Var.f18664e;
        c0618a.m2200a();
        String str2 = x11Var.f18661b;
        str2.getClass();
        zv0Var.getClass();
        if (str != null) {
            return str;
        }
        if (!v74.m10604R0(str2, "1:", false)) {
            return str2;
        }
        String str3 = (String) h10.m4364F0(1, o74.m8001v1(str2, new String[]{ServerSentEventKt.COLON}, 0, 6));
        if (str3 == null || str3.length() == 0) {
            return null;
        }
        return str3;
    }

    @Override // p000.mi3
    /* JADX INFO: renamed from: d */
    public final String mo7506d(String str) throws Exception {
        C0618a c0618aM9514h = m9514h();
        zv0 zv0Var = zv0.f20762a;
        si3 si3Var = new si3(this);
        ti3 ti3Var = new ti3(this, str, c0618aM9514h);
        vi3 vi3Var = new vi3(c0618aM9514h, this);
        zv0Var.getClass();
        str.getClass();
        ui3 ui3Var = ui3.f17036a;
        ui3Var.getClass();
        zv0.C3110a c3110a = (zv0.C3110a) si3Var.invoke();
        boolean zBooleanValue = ((Boolean) ui3Var.invoke()).booleanValue();
        boolean z = c3110a.f20763a;
        String str2 = c3110a.f20764b;
        if (z && zBooleanValue) {
            return zv0.m12086a(str, new sv0(str2, (zv0.C3111b) vi3Var.invoke(), zBooleanValue));
        }
        try {
            Task task = (Task) ti3Var.invoke();
            try {
                return (String) Tasks.await(task);
            } catch (ExecutionException e) {
                Exception exception = task.getException();
                if (exception == null) {
                    throw e;
                }
                throw exception;
            }
        } catch (IllegalStateException e2) {
            String message = e2.getMessage();
            if (message != null && o74.m7975V0(message, "API disabled", false) && o74.m7975V0(message, "register()", false)) {
                return zv0.m12086a(str, new sv0(str2, (zv0.C3111b) vi3Var.invoke(), zBooleanValue));
            }
            throw e2;
        }
    }

    @Override // p000.mi3
    /* JADX INFO: renamed from: g */
    public final String mo7509g(String str) {
        if (str != null) {
            return str;
        }
        C0618a c0618aM9514h = m9514h();
        if (c0618aM9514h != null) {
            return m9513i(c0618aM9514h);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final C0618a m9514h() {
        Object next;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f14782d).f3046e;
        context.getClass();
        List<C0618a> apps = C0618a.getApps(context);
        apps.getClass();
        Iterator<T> it = apps.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (nz1.m7903b(((C0618a) next).getName(), "[DEFAULT]")) {
                return (C0618a) next;
            }
        }
        next = null;
        return (C0618a) next;
    }

    /* JADX INFO: renamed from: j */
    public final Task m9515j(String str) {
        C0618a c0618aM2198i = this.f14786h;
        if (c0618aM2198i == null) {
            String str2 = this.f14784f;
            lh0.m7226i(str2, "ApplicationId must be set.");
            String str3 = this.f14785g;
            lh0.m7226i(str3, "ApiKey must be set.");
            x11 x11Var = new x11(str2, str3, null, null, str, null, null, this.f14783e);
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f14782d).f3046e;
            context.getClass();
            c0618aM2198i = C0618a.m2198i(x11Var, context, "ONESIGNAL_SDK_FCM_APP_NAME");
            this.f14786h = c0618aM2198i;
            this.f14787i = str;
        } else if (!nz1.m7903b(this.f14787i, str)) {
            c0618aM2198i.m2201b();
            this.f14786h = null;
            this.f14787i = null;
            String str4 = this.f14784f;
            lh0.m7226i(str4, "ApplicationId must be set.");
            String str5 = this.f14785g;
            lh0.m7226i(str5, "ApiKey must be set.");
            x11 x11Var2 = new x11(str4, str5, null, null, str, null, null, this.f14783e);
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f14782d).f3046e;
            context2.getClass();
            c0618aM2198i = C0618a.m2198i(x11Var2, context2, "ONESIGNAL_SDK_FCM_APP_NAME");
            this.f14786h = c0618aM2198i;
            this.f14787i = str;
        }
        Task taskM2564d = ((FirebaseMessaging) c0618aM2198i.m2202c(FirebaseMessaging.class)).m2564d();
        taskM2564d.getClass();
        return taskM2564d;
    }

    /* JADX INFO: renamed from: ri3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2747a {
        public /* synthetic */ C2747a(si0 si0Var) {
            this();
        }

        private C2747a() {
        }
    }
}
