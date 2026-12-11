package p000;

import com.onesignal.common.AndroidUtils;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mi3 implements no1, oo1 {
    public static final C2524a Companion = new C2524a(null);

    /* JADX INFO: renamed from: a */
    public final xk1 f10623a;

    /* JADX INFO: renamed from: b */
    public final g60 f10624b;

    /* JADX INFO: renamed from: c */
    public final le1 f10625c;

    public mi3(xk1 xk1Var, g60 g60Var, le1 le1Var) {
        xk1Var.getClass();
        g60Var.getClass();
        le1Var.getClass();
        this.f10623a = xk1Var;
        this.f10624b = g60Var;
        this.f10625c = le1Var;
    }

    @Override // p000.oo1
    /* JADX INFO: renamed from: a */
    public final Object mo7245a(String str) throws Exception {
        throw new Exception("Google has no callback mechanism for push registration!");
    }

    @Override // p000.no1
    /* JADX INFO: renamed from: b */
    public final Object mo7246b(Continuation continuation) {
        g60 g60Var = this.f10624b;
        if (!((e60) g60Var.m10556a()).isInitializedWithRemote()) {
            return new mo1(null, o94.FIREBASE_FCM_INIT_ERROR, false, 4, null);
        }
        String strMo7509g = mo7509g(((e60) g60Var.m10556a()).getGoogleProjectNumber());
        if (strMo7509g != null) {
            Float fValueOf = null;
            try {
                if (u74.m10332F0(strMo7509g)) {
                    fValueOf = Float.valueOf(Float.parseFloat(strMo7509g));
                }
            } catch (NumberFormatException unused) {
            }
            if (fValueOf != null) {
                return m7507e(strMo7509g, (z80) continuation);
            }
        }
        qd2.m9189d("Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.");
        return new mo1(null, o94.INVALID_FCM_SENDER_ID, false, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x012b, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public final Object m7505c(String str, int i, z80 z80Var) {
        ni3 ni3Var;
        o94 o94Var;
        int i2;
        Throwable th;
        yv0 e;
        String message;
        Throwable cause;
        String message2;
        o94 o94Var2;
        o94 o94Var3;
        Throwable cause2;
        String message3;
        Exception exc;
        mi3 mi3Var = this;
        if (z80Var instanceof ni3) {
            ni3Var = (ni3) z80Var;
            int i3 = ni3Var.f11179e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ni3Var.f11179e = i3 - Integer.MIN_VALUE;
            } else {
                ni3Var = new ni3(mi3Var, z80Var);
            }
        } else {
            ni3Var = new ni3(mi3Var, z80Var);
        }
        Object objMo7506d = ni3Var.f11177c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = ni3Var.f11179e;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i5 = ni3Var.f11176b;
                mi3 mi3Var2 = ni3Var.f11175a;
                try {
                    AbstractC2425a.m6890b(objMo7506d);
                    i2 = i5;
                    mi3Var = mi3Var2;
                    String str2 = (String) objMo7506d;
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, "Device registered, push token = " + str2, null);
                    return new mo1(str2, o94.SUBSCRIBED, false, 4, null);
                } catch (IOException e2) {
                    e = e2;
                    i2 = i5;
                    mi3Var = mi3Var2;
                    mi3Var.getClass();
                    AndroidUtils.f3031a.getClass();
                    cause = e;
                    while (cause.getCause() != null) {
                        cause = cause.getCause();
                        cause.getClass();
                    }
                    message2 = cause.getMessage();
                    if (nz1.m7903b(message2, "SERVICE_NOT_AVAILABLE")) {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
                    } else if (nz1.m7903b(message2, "AUTHENTICATION_FAILED")) {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
                    } else {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
                    }
                    o94Var3 = o94Var2;
                    cause2 = e;
                    while (cause2.getCause() != null) {
                        cause2 = cause2.getCause();
                        cause2.getClass();
                    }
                    message3 = cause2.getMessage();
                    if ("SERVICE_NOT_AVAILABLE".equals(message3)) {
                    }
                    exc = new Exception(e);
                    if (i2 >= 4) {
                        qd2 qd2Var2 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Retry count of 5 exceed! Could not get a FCM Token.", exc);
                    } else {
                        String str3 = "'Google Play services' returned " + message3 + " error. Current retry count: " + i2;
                        qd2 qd2Var3 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, str3, exc);
                        if (i2 == 2) {
                            return new mo1(null, o94Var3, false, 4, null);
                        }
                    }
                    return null;
                } catch (yv0 e3) {
                    e = e3;
                    mi3Var = mi3Var2;
                    mi3Var.getClass();
                    message = e.getMessage();
                    if (message == null) {
                        message = "FCM sender ID mismatch";
                    }
                    qd2 qd2Var4 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, message, e);
                    return new mo1(null, o94.INVALID_FCM_SENDER_ID, true);
                } catch (Throwable th2) {
                    th = th2;
                    mi3Var = mi3Var2;
                    mi3Var.getClass();
                    qd2 qd2Var5 = qd2.f14085a;
                    qd2.m9188c(gc2.ERROR, "Unknown error getting FCM Token", th);
                    return new mo1(null, o94.FIREBASE_FCM_ERROR_MISC_EXCEPTION, false, 4, null);
                }
            }
            AbstractC2425a.m6890b(objMo7506d);
            try {
                try {
                    ni3Var.f11175a = mi3Var;
                    i2 = i;
                    try {
                        ni3Var.f11176b = i2;
                        ni3Var.f11179e = 1;
                        objMo7506d = mo7506d(str);
                        if (objMo7506d == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str4 = (String) objMo7506d;
                        qd2 qd2Var6 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, "Device registered, push token = " + str4, null);
                        return new mo1(str4, o94.SUBSCRIBED, false, 4, null);
                    } catch (IOException e4) {
                        e = e4;
                        mi3Var.getClass();
                        AndroidUtils.f3031a.getClass();
                        cause = e;
                        while (cause.getCause() != null && cause.getCause() != cause) {
                            cause = cause.getCause();
                            cause.getClass();
                        }
                        message2 = cause.getMessage();
                        if (nz1.m7903b(message2, "SERVICE_NOT_AVAILABLE")) {
                            o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
                        } else if (nz1.m7903b(message2, "AUTHENTICATION_FAILED")) {
                            o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
                        } else {
                            o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
                        }
                        o94Var3 = o94Var2;
                        cause2 = e;
                        while (cause2.getCause() != null && cause2.getCause() != cause2) {
                            cause2 = cause2.getCause();
                            cause2.getClass();
                        }
                        message3 = cause2.getMessage();
                        if ("SERVICE_NOT_AVAILABLE".equals(message3) && !"AUTHENTICATION_FAILED".equals(message3)) {
                            Exception exc2 = new Exception(e);
                            qd2 qd2Var7 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, "Error Getting FCM Token", exc2);
                            return new mo1(null, o94Var3, false, 4, null);
                        }
                        exc = new Exception(e);
                        if (i2 >= 4) {
                            qd2 qd2Var8 = qd2.f14085a;
                            qd2.m9188c(gc2.ERROR, "Retry count of 5 exceed! Could not get a FCM Token.", exc);
                        } else {
                            String str5 = "'Google Play services' returned " + message3 + " error. Current retry count: " + i2;
                            qd2 qd2Var9 = qd2.f14085a;
                            qd2.m9188c(gc2.INFO, str5, exc);
                            if (i2 == 2) {
                                return new mo1(null, o94Var3, false, 4, null);
                            }
                        }
                        return null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    i2 = i;
                    mi3Var.getClass();
                    AndroidUtils.f3031a.getClass();
                    cause = e;
                    while (cause.getCause() != null) {
                        cause = cause.getCause();
                        cause.getClass();
                    }
                    message2 = cause.getMessage();
                    if (nz1.m7903b(message2, "SERVICE_NOT_AVAILABLE")) {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
                    } else if (nz1.m7903b(message2, "AUTHENTICATION_FAILED")) {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED;
                    } else {
                        o94Var2 = o94.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
                    }
                    o94Var3 = o94Var2;
                    cause2 = e;
                    while (cause2.getCause() != null) {
                        cause2 = cause2.getCause();
                        cause2.getClass();
                    }
                    message3 = cause2.getMessage();
                    if ("SERVICE_NOT_AVAILABLE".equals(message3)) {
                    }
                    exc = new Exception(e);
                    if (i2 >= 4) {
                        qd2 qd2Var10 = qd2.f14085a;
                        qd2.m9188c(gc2.ERROR, "Retry count of 5 exceed! Could not get a FCM Token.", exc);
                    } else {
                        String str6 = "'Google Play services' returned " + message3 + " error. Current retry count: " + i2;
                        qd2 qd2Var11 = qd2.f14085a;
                        qd2.m9188c(gc2.INFO, str6, exc);
                        if (i2 == 2) {
                            return new mo1(null, o94Var3, false, 4, null);
                        }
                    }
                    return null;
                }
            } catch (yv0 e6) {
                e = e6;
                mi3Var.getClass();
                message = e.getMessage();
                if (message == null) {
                    message = "FCM sender ID mismatch";
                }
                qd2 qd2Var12 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, message, e);
                return new mo1(null, o94.INVALID_FCM_SENDER_ID, true);
            } catch (Throwable th3) {
                th = th3;
                mi3Var.getClass();
                qd2 qd2Var13 = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Unknown error getting FCM Token", th);
                return new mo1(null, o94.FIREBASE_FCM_ERROR_MISC_EXCEPTION, false, 4, null);
            }
        } catch (tv0 e7) {
            String message4 = e7.getMessage();
            if (message4 == null) {
                message4 = "Firebase Installation ID registration failed";
            }
            qd2 qd2Var14 = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, message4, e7);
            int i6 = qi3.f14178a[e7.f16516a.ordinal()];
            if (i6 == 1) {
                o94Var = o94.FIREBASE_FCM_FID_DEFAULT_APP_MISSING;
            } else if (i6 == 2) {
                o94Var = o94.FIREBASE_FCM_FID_REGISTER_API_UNAVAILABLE;
            } else {
                if (i6 != 3 && i6 != 4) {
                    C0522cg.m1945e();
                    return null;
                }
                o94Var = o94.FIREBASE_FCM_FID_REGISTRATION_FAILED;
            }
            return new mo1(null, o94Var, false, 4, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo7506d(String str);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
    
        if (r7.m7186a(r0) == r1) goto L32;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7507e(java.lang.String r7, p000.z80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.oi3
            if (r0 == 0) goto L13
            r0 = r8
            oi3 r0 = (p000.oi3) r0
            int r1 = r0.f11849d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11849d = r1
            goto L18
        L13:
            oi3 r0 = new oi3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f11847b
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11849d
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L38
            if (r2 != r4) goto L31
            mi3 r6 = r0.f11846a
            kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L2e
            goto L68
        L2e:
            r0 = move-exception
            r7 = r0
            goto L79
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L38:
            mi3 r6 = r0.f11846a
            kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L2e
            goto L58
        L3e:
            kotlin.AbstractC2425a.m6890b(r8)
            xk1 r8 = r6.f10623a     // Catch: java.lang.Throwable -> L2e
            jm0 r8 = (p000.jm0) r8     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = "com.google.android.gms"
            boolean r8 = r8.m6545b(r2)     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L5b
            r0.f11846a = r6     // Catch: java.lang.Throwable -> L2e
            r0.f11849d = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = r6.m7508f(r7, r0)     // Catch: java.lang.Throwable -> L2e
            if (r8 != r1) goto L58
            goto L67
        L58:
            mo1 r8 = (p000.mo1) r8     // Catch: java.lang.Throwable -> L2e
            return r8
        L5b:
            le1 r7 = r6.f10625c     // Catch: java.lang.Throwable -> L2e
            r0.f11846a = r6     // Catch: java.lang.Throwable -> L2e
            r0.f11849d = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r7 = r7.m7186a(r0)     // Catch: java.lang.Throwable -> L2e
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            java.lang.String r7 = "'Google Play services' app not installed or disabled on the device."
            p000.qd2.m9189d(r7)     // Catch: java.lang.Throwable -> L2e
            mo1 r0 = new mo1     // Catch: java.lang.Throwable -> L2e
            o94 r2 = p000.o94.OUTDATED_GOOGLE_PLAY_SERVICES_APP     // Catch: java.lang.Throwable -> L2e
            r4 = 4
            r5 = 0
            r1 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L2e
            return r0
        L79:
            r6.getClass()
            qd2 r6 = p000.qd2.f14085a
            gc2 r6 = p000.gc2.WARN
            java.lang.String r8 = "Could not register with FCM due to an issue with your AndroidManifest.xml or with 'Google Play services'."
            p000.qd2.m9188c(r6, r8, r7)
            mo1 r0 = new mo1
            o94 r2 = p000.o94.FIREBASE_FCM_INIT_ERROR
            r4 = 4
            r5 = 0
            r1 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mi3.m7507e(java.lang.String, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (p000.t93.m9976k((r12 + 1) * 10000, r0) == r1) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0073 -> B:29:0x0076). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7508f(java.lang.String r13, p000.z80 r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof p000.pi3
            if (r0 == 0) goto L13
            r0 = r14
            pi3 r0 = (p000.pi3) r0
            int r1 = r0.f13472f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13472f = r1
            goto L18
        L13:
            pi3 r0 = new pi3
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.f13470d
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f13472f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L39
            if (r2 != r3) goto L32
            int r12 = r0.f13469c
            java.lang.String r13 = r0.f13468b
            mi3 r2 = r0.f13467a
            kotlin.AbstractC2425a.m6890b(r14)
            goto L76
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r12)
            r12 = 0
            return r12
        L39:
            int r12 = r0.f13469c
            java.lang.String r13 = r0.f13468b
            mi3 r2 = r0.f13467a
            kotlin.AbstractC2425a.m6890b(r14)
            goto L5d
        L43:
            kotlin.AbstractC2425a.m6890b(r14)
            r14 = 0
        L47:
            r2 = 5
            if (r14 >= r2) goto L7a
            r0.f13467a = r12
            r0.f13468b = r13
            r0.f13469c = r14
            r0.f13472f = r4
            java.lang.Object r2 = r12.m7505c(r13, r14, r0)
            if (r2 != r1) goto L59
            goto L75
        L59:
            r11 = r2
            r2 = r12
            r12 = r14
            r14 = r11
        L5d:
            mo1 r14 = (p000.mo1) r14
            if (r14 == 0) goto L62
            return r14
        L62:
            int r14 = r12 + 1
            int r14 = r14 * 10000
            long r5 = (long) r14
            r0.f13467a = r2
            r0.f13468b = r13
            r0.f13469c = r12
            r0.f13472f = r3
            java.lang.Object r14 = p000.t93.m9976k(r5, r0)
            if (r14 != r1) goto L76
        L75:
            return r1
        L76:
            int r14 = r12 + 1
            r12 = r2
            goto L47
        L7a:
            mo1 r5 = new mo1
            o94 r7 = p000.o94.FIREBASE_FCM_INIT_ERROR
            r9 = 4
            r10 = 0
            r6 = 0
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mi3.m7508f(java.lang.String, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: mi3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2524a {
        public /* synthetic */ C2524a(si0 si0Var) {
            this();
        }

        private C2524a() {
        }
    }

    /* JADX INFO: renamed from: g */
    public String mo7509g(String str) {
        return str;
    }
}
