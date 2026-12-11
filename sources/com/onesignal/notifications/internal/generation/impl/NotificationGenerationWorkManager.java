package com.onesignal.notifications.internal.generation.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.onesignal.common.AndroidUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.AbstractC2425a;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C0522cg;
import p000.b04;
import p000.bm0;
import p000.cn1;
import p000.dn1;
import p000.g03;
import p000.gc2;
import p000.hf0;
import p000.j13;
import p000.lw2;
import p000.lx4;
import p000.m33;
import p000.n32;
import p000.nz1;
import p000.qd2;
import p000.r53;
import p000.r82;
import p000.si0;
import p000.tx4;
import p000.u82;
import p000.vz1;
import p000.xv2;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationGenerationWorkManager implements dn1 {
    public static final C1098a Companion = new C1098a(null);

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f3075a = new ConcurrentHashMap();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class NotificationGenerationWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationGenerationWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            context.getClass();
            workerParameters.getClass();
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r14v2, types: [v82] */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r14v30 */
        /* JADX WARN: Type inference failed for: r14v31 */
        /* JADX WARN: Type inference failed for: r14v32 */
        @Override // androidx.work.CoroutineWorker
        /* JADX INFO: renamed from: g */
        public final Object mo1170g(z80 z80Var) throws Throwable {
            C1099a c1099a;
            Throwable th;
            ?? r14;
            ?? r15;
            JSONException jSONException;
            String str;
            Throwable th2;
            JSONException jSONException2;
            Object r82Var;
            if (z80Var instanceof C1099a) {
                c1099a = (C1099a) z80Var;
                int i = c1099a.f3079d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c1099a.f3079d = i - Integer.MIN_VALUE;
                } else {
                    c1099a = new C1099a(this, z80Var);
                }
            } else {
                c1099a = new C1099a(this, z80Var);
            }
            C1099a c1099a2 = c1099a;
            Object objM7376h = c1099a2.f3077b;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i2 = c1099a2.f3079d;
            try {
                if (i2 == 0) {
                    AbstractC2425a.m6890b(objM7376h);
                    Context context = this.f17529a;
                    context.getClass();
                    c1099a2.f3076a = this;
                    c1099a2.f3079d = 1;
                    objM7376h = m33.m7376h(context, c1099a2);
                    if (objM7376h != coroutine_suspended) {
                    }
                    this = this;
                    return coroutine_suspended;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = (String) c1099a2.f3076a;
                    try {
                        AbstractC2425a.m6890b(objM7376h);
                        r82Var = u82.m10334a();
                    } catch (JSONException e) {
                        jSONException = e;
                        qd2 qd2Var = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Error occurred doing work for job with id: " + str, jSONException);
                        r82Var = new r82();
                    }
                    C1098a c1098a = NotificationGenerationWorkManager.Companion;
                    str.getClass();
                    c1098a.getClass();
                    C1098a.m2619b(str);
                    return r82Var;
                }
                NotificationGenerationWorker notificationGenerationWorker = (NotificationGenerationWorker) c1099a2.f3076a;
                AbstractC2425a.m6890b(objM7376h);
                r15 = notificationGenerationWorker;
                this = this;
                if (!((Boolean) objM7376h).booleanValue()) {
                    qd2.m9189d("NotificationWorker skipped due to failed OneSignal initialization");
                    return u82.m10334a();
                }
                m33.f10330a.getClass();
                cn1 cn1Var = (cn1) m33.m7373e().mo3527a(cn1.class);
                hf0 hf0Var = r15.f17530b.f992b;
                hf0Var.getClass();
                HashMap map = hf0Var.f6586a;
                String strM4508b = hf0Var.m4508b("os_notif_id");
                if (strM4508b == null) {
                    return new r82();
                }
                try {
                    String str2 = "NotificationWorker running doWork with data: " + hf0Var;
                    try {
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, str2, null);
                        try {
                            Object obj = map.get("android_notif_id");
                            int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
                            JSONObject jSONObject = new JSONObject(hf0Var.m4508b("json_payload"));
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            try {
                                Object obj2 = map.get(Constants.TIMESTAMP);
                                if (obj2 instanceof Long) {
                                    jCurrentTimeMillis = ((Long) obj2).longValue();
                                }
                                Context context2 = r15.f17529a;
                                context2.getClass();
                                try {
                                    NotificationGenerationWorkManager.Companion.getClass();
                                    g03 g03VarM2618a = C1098a.m2618a(hf0Var);
                                    c1099a2.f3076a = strM4508b;
                                    c1099a2.f3079d = 2;
                                    if (((lw2) cn1Var).m7314e(context2, iIntValue, jSONObject, g03VarM2618a, jCurrentTimeMillis, c1099a2) != coroutine_suspended) {
                                        str = strM4508b;
                                        r82Var = u82.m10334a();
                                        C1098a c1098a2 = NotificationGenerationWorkManager.Companion;
                                        str.getClass();
                                        c1098a2.getClass();
                                        C1098a.m2619b(str);
                                        return r82Var;
                                    }
                                    this = this;
                                    return coroutine_suspended;
                                } catch (JSONException e2) {
                                    jSONException2 = e2;
                                    jSONException = jSONException2;
                                    str = strM4508b;
                                    qd2 qd2Var3 = qd2.f14085a;
                                    qd2.m9188c(gc2.ERROR, "Error occurred doing work for job with id: " + str, jSONException);
                                    r82Var = new r82();
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    th = th2;
                                    r14 = strM4508b;
                                    C1098a c1098a3 = NotificationGenerationWorkManager.Companion;
                                    r14.getClass();
                                    c1098a3.getClass();
                                    C1098a.m2619b(r14);
                                    throw th;
                                }
                            } catch (JSONException e3) {
                                jSONException2 = e3;
                            } catch (Throwable th4) {
                                th2 = th4;
                            }
                        } catch (JSONException e4) {
                            jSONException2 = e4;
                        } catch (Throwable th5) {
                            th2 = th5;
                        }
                    } catch (JSONException e5) {
                        jSONException2 = e5;
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                } catch (JSONException e6) {
                    jSONException = e6;
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                this = this;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2617a(Context context, String str, int i, JSONObject jSONObject, long j, g03 g03Var) throws Exception {
        context.getClass();
        xv2.f19215a.getClass();
        String strM11415a = xv2.m11415a(jSONObject);
        if (strM11415a == null) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Notification beginEnqueueingWork with id null", null);
            return false;
        }
        Companion.getClass();
        AndroidUtils.f3031a.getClass();
        if (!TextUtils.isEmpty(strM11415a)) {
            ConcurrentHashMap concurrentHashMap = f3075a;
            if (concurrentHashMap.contains(strM11415a)) {
                String strM7633i = n32.m7633i("OSNotificationWorkManager notification with notificationId: ", strM11415a, " already queued");
                qd2 qd2Var2 = qd2.f14085a;
                gc2 gc2Var = gc2.DEBUG;
                qd2.m9188c(gc2Var, strM7633i, null);
                qd2.m9188c(gc2Var, "Notification beginEnqueueingWork with id duplicated", null);
                return true;
            }
            concurrentHashMap.put(strM11415a, Boolean.TRUE);
        }
        try {
            HashMap map = new HashMap();
            map.put("os_notif_id", strM11415a);
            map.put("android_notif_id", Integer.valueOf(i));
            map.put("json_payload", String.valueOf(jSONObject));
            map.put(Constants.TIMESTAMP, Long.valueOf(j));
            map.put("restore_reason", g03Var != null ? g03Var.name() : null);
            hf0 hf0Var = new hf0(map);
            hf0.m4507c(hf0Var);
            lx4 lx4Var = new lx4(NotificationGenerationWorker.class);
            ((tx4) lx4Var.f10256c).f16563e = hf0Var;
            r53 r53VarM7342r = lx4Var.m7342r();
            String str2 = "NotificationWorkManager enqueueing notification work with notificationId: " + str + " and jsonPayload: " + jSONObject;
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, str2, null);
            ((b04) ((bm0) j13.f8108a.m6225a(context).m5794a(str, 2, r53VarM7342r)).f1637c).get(10000L, TimeUnit.MILLISECONDS);
            return true;
        } catch (Exception e) {
            Companion.getClass();
            C1098a.m2619b(strM11415a);
            throw e;
        } catch (LinkageError e2) {
            Companion.getClass();
            C1098a.m2619b(strM11415a);
            throw e2;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1098a {
        public /* synthetic */ C1098a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static g03 m2618a(hf0 hf0Var) {
            hf0Var.getClass();
            String strM4508b = hf0Var.m4508b("restore_reason");
            g03 g03Var = null;
            if (strM4508b == null) {
                Object obj = hf0Var.f6586a.get("is_restoring");
                if (obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false) {
                    return g03.SHADE_RESTORE;
                }
                return null;
            }
            for (g03 g03Var2 : g03.values()) {
                if (nz1.m7903b(g03Var2.name(), strM4508b)) {
                    g03Var = g03Var2;
                    break;
                }
            }
            if (g03Var == null) {
                qd2.m9189d("Unknown restore_reason \"" + strM4508b + "\", treating it as SHADE_RESTORE");
            }
            return g03Var == null ? g03.SHADE_RESTORE : g03Var;
        }

        /* JADX INFO: renamed from: b */
        public static void m2619b(String str) {
            AndroidUtils.f3031a.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            NotificationGenerationWorkManager.f3075a.remove(str);
        }

        private C1098a() {
        }
    }
}
