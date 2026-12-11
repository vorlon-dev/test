package p000;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ti3 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ri3 f16128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f16129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0618a f16130c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti3(ri3 ri3Var, String str, C0618a c0618a) {
        super(0);
        this.f16128a = ri3Var;
        this.f16129b = str;
        this.f16130c = c0618a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    @Override // p000.l91
    public final Object invoke() throws InterruptedException {
        String strM7633i;
        String str;
        ri3 ri3Var = this.f16128a;
        String str2 = this.f16129b;
        C0618a c0618a = this.f16130c;
        if (c0618a == null) {
            ri3.C2747a c2747a = ri3.Companion;
            ri3Var.getClass();
        } else if (c0618a == ri3Var.f14788j) {
            wv0 wv0Var = wv0.f18561a;
            Task taskM9515j = ri3Var.m9515j(str2);
            String str3 = "the default FirebaseApp credentials were rejected earlier this session (" + ri3Var.f14789k + ')';
            wv0Var.getClass();
            wv0.m11095b(taskM9515j, str3);
            return taskM9515j;
        }
        x11 x11Var = null;
        String str4 = null;
        if (c0618a != null) {
            x11 x11Var2 = c0618a.f2643c;
            wv0 wv0Var2 = wv0.f18561a;
            c0618a.m2200a();
            x11Var2.getClass();
            String str5 = x11Var2.f18661b;
            String str6 = x11Var2.f18664e;
            wv0Var2.getClass();
            str2.getClass();
            if (nz1.m7903b(str6, str2)) {
                str5.getClass();
                if (nz1.m7903b(wv0.m11094a(str5), str2)) {
                    Task taskM2564d = ((FirebaseMessaging) c0618a.m2202c(FirebaseMessaging.class)).m2564d();
                    taskM2564d.getClass();
                    try {
                        Tasks.await(taskM2564d);
                        e = null;
                    } catch (ExecutionException e) {
                        e = e;
                        Exception exception = taskM2564d.getException();
                        if (exception != null) {
                            e = exception;
                        }
                    }
                    if (e == null) {
                        return taskM2564d;
                    }
                    wv0.f18561a.getClass();
                    for (Throwable th : tw3.m10159R(vv0.f17880a, e)) {
                        if (th instanceof IOException) {
                            str = "FIS_AUTH_ERROR";
                            if (!nz1.m7903b(th.getMessage(), "FIS_AUTH_ERROR")) {
                                if ((th instanceof n11) || ((n11) th).f10920a != 1) {
                                    str = null;
                                } else {
                                    str = "BAD_CONFIG";
                                }
                            }
                        } else if (th instanceof n11) {
                            str = null;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            str4 = str;
                            break;
                        }
                    }
                    if (str4 == null) {
                        return taskM2564d;
                    }
                    wv0 wv0Var3 = wv0.f18561a;
                    c0618a.m2200a();
                    wv0Var3.getClass();
                    StringBuilder sb = new StringBuilder("FCM legacy token registration through the default FirebaseApp (gcmSenderId=");
                    sb.append(str6);
                    sb.append(", applicationId=");
                    String strM1380s = ba0.m1380s(sb, str5, ") was rejected by Firebase with ", str4, " because its API key or application id is invalid. Using OneSignal's FirebaseApp instead. Check the api_key and mobilesdk_app_id in google-services.json.");
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, strM1380s, e);
                    ri3Var.f14788j = c0618a;
                    ri3Var.f14789k = str4;
                    Task taskM9515j2 = ri3Var.m9515j(str2);
                    wv0.m11095b(taskM9515j2, "Firebase rejected the default FirebaseApp credentials (" + str4 + ')');
                    return taskM9515j2;
                }
            }
        }
        wv0 wv0Var4 = wv0.f18561a;
        if (c0618a != null) {
            c0618a.m2200a();
            x11Var = c0618a.f2643c;
        }
        wv0Var4.getClass();
        str2.getClass();
        if (x11Var == null) {
            strM7633i = "the default FirebaseApp is absent";
        } else {
            String str7 = x11Var.f18661b;
            String str8 = x11Var.f18664e;
            if (nz1.m7903b(str8, str2)) {
                str7.getClass();
                strM7633i = wv0.m11094a(str7) == null ? n32.m7633i("its applicationId (", str7, ") has no parseable project number") : "its applicationId project number (" + wv0.m11094a(str7) + ") does not match " + str2;
            } else {
                strM7633i = n32.m7634j("its gcmSenderId (", str8, ") does not match ", str2);
            }
        }
        qd2.m9189d("FCM legacy token registration is using OneSignal's FirebaseApp because " + strM7633i + '.');
        return ri3Var.m9515j(str2);
    }
}
