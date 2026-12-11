package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yq5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19947a = 4;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f19948b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19949c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f19950d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19951e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19952f;

    public yq5(zx5 zx5Var, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.f19949c = atomicReference;
        this.f19950d = str;
        this.f19951e = str2;
        this.f19948b = z;
        Objects.requireNonNull(zx5Var);
        this.f19952f = zx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0111 A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0168 A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016f A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0193 A[Catch: RuntimeException -> 0x00e2, TryCatch #1 {RuntimeException -> 0x00e2, blocks: (B:54:0x0106, B:56:0x0111, B:59:0x011e, B:61:0x0124, B:63:0x013e, B:66:0x014b, B:68:0x0151, B:71:0x0168, B:73:0x0177, B:72:0x016f, B:74:0x018d, B:76:0x0193, B:78:0x0199, B:80:0x019f, B:82:0x01a7, B:84:0x01af, B:86:0x01b7, B:88:0x01bd, B:89:0x01cf, B:28:0x0099, B:30:0x00a1, B:32:0x00a7, B:34:0x00ad, B:36:0x00b3, B:38:0x00bb, B:40:0x00c3, B:42:0x00cb, B:44:0x00d3, B:48:0x00e9, B:50:0x00f7), top: B:105:0x0099 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundleM6276Q0;
        String str;
        String str2;
        zr5 zr5Var;
        Bundle bundleM6276Q1;
        int i = this.f19947a;
        boolean z = this.f19948b;
        Object obj = this.f19951e;
        Object obj2 = this.f19950d;
        Object obj3 = this.f19949c;
        Object obj4 = this.f19952f;
        switch (i) {
            case 0:
                ((CloudMessagingReceiver) obj3).zza((Intent) obj2, (Context) obj, z, (BroadcastReceiver.PendingResult) obj4);
                break;
            case 1:
                a16 a16VarM4331p = ((AppMeasurementDynamiteService) obj4).f2453a.m4331p();
                a16VarM4331p.mo1242N();
                a16VarM4331p.m11056P();
                a16VarM4331p.m104c0(new bz5(a16VarM4331p, (String) obj2, (String) obj, a16VarM4331p.m106e0(false), this.f19948b, (tm5) obj3));
                break;
            case 2:
                a16 a16VarM4331p2 = ((gu5) ((zx5) obj4).f19021a).m4331p();
                a16VarM4331p2.mo1242N();
                a16VarM4331p2.m11056P();
                a16VarM4331p2.m104c0(new bz5(a16VarM4331p2, (AtomicReference) obj3, (String) obj2, (String) obj, a16VarM4331p2.m106e0(false), this.f19948b));
                break;
            case 3:
                rw0 rw0Var = (rw0) obj4;
                zx5 zx5Var = (zx5) rw0Var.f15050b;
                zx5Var.mo1242N();
                gu5 gu5Var = (gu5) zx5Var.f19021a;
                v45 v45Var = zx5Var.f20817F;
                String str3 = (String) obj;
                Uri uri = (Uri) obj3;
                try {
                    j46 j46Var = gu5Var.f6173x;
                    cs5 cs5Var = gu5Var.f6170f;
                    gu5.m4321k(j46Var);
                    try {
                        String str4 = "utm_medium";
                        if (!TextUtils.isEmpty(str3)) {
                            if (!str3.contains("gclid")) {
                                try {
                                    if (!str3.contains("gbraid") && !str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_id") && !str3.contains("dclid") && !str3.contains("srsltid") && !str3.contains("sfmc_id")) {
                                        cs5 cs5Var2 = ((gu5) j46Var.f19021a).f6170f;
                                        gu5.m4323m(cs5Var2);
                                        cs5Var2.f3243B.m12035a("Activity created with data 'referrer' without required params");
                                    }
                                    str = (String) obj2;
                                    if (z) {
                                        str2 = "Activity created with data 'referrer' without required params";
                                        j46 j46Var2 = gu5Var.f6173x;
                                        gu5.m4321k(j46Var2);
                                        bundleM6276Q1 = j46Var2.m6276Q0(uri);
                                        if (bundleM6276Q1 != null) {
                                            bundleM6276Q1.putString("_cis", "intent");
                                            if (bundleM6276Q1.containsKey("gclid") && bundleM6276Q0 != null && bundleM6276Q0.containsKey("gclid")) {
                                                bundleM6276Q1.putString("_cer", "gclid=" + bundleM6276Q0.getString("gclid"));
                                            }
                                            zx5Var.m12098V(str, "_cmp", bundleM6276Q1);
                                            v45Var.m10577f(bundleM6276Q1, str);
                                        }
                                        if (!TextUtils.isEmpty(str3)) {
                                            gu5.m4323m(cs5Var);
                                            zr5Var = cs5Var.f3243B;
                                            zr5Var.m12036b(str3, "Activity created with referrer");
                                            if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                                if (bundleM6276Q0 != null) {
                                                    zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                                    v45Var.m10577f(bundleM6276Q0, str);
                                                } else {
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                                }
                                                gu5Var.f6175z.getClass();
                                                zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                                            } else if (str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains(str4) && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                                                gu5.m4323m(cs5Var);
                                                zr5Var.m12035a(str2);
                                            } else if (!TextUtils.isEmpty(str3)) {
                                                gu5Var.f6175z.getClass();
                                                zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", str3, true, System.currentTimeMillis());
                                            }
                                        }
                                    } else {
                                        str2 = "Activity created with data 'referrer' without required params";
                                    }
                                    str4 = "utm_medium";
                                    if (!TextUtils.isEmpty(str3)) {
                                        gu5.m4323m(cs5Var);
                                        zr5Var = cs5Var.f3243B;
                                        zr5Var.m12036b(str3, "Activity created with referrer");
                                        if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                            if (str3.contains("gclid")) {
                                            }
                                            gu5.m4323m(cs5Var);
                                            zr5Var.m12035a(str2);
                                        } else {
                                            if (bundleM6276Q0 != null) {
                                                zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                                v45Var.m10577f(bundleM6276Q0, str);
                                            } else {
                                                gu5.m4323m(cs5Var);
                                                zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                            }
                                            gu5Var.f6175z.getClass();
                                            zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                                        }
                                    }
                                } catch (RuntimeException e) {
                                    e = e;
                                    rw0Var = rw0Var;
                                    cs5 cs5Var3 = ((gu5) ((zx5) rw0Var.f15050b).f19021a).f6170f;
                                    gu5.m4323m(cs5Var3);
                                    cs5Var3.f3248f.m12036b(e, "Throwable caught in handleReferrerForOnActivityCreated");
                                    return;
                                }
                                break;
                            }
                            bundleM6276Q0 = j46Var.m6276Q0(Uri.parse("https://google.com/search?".concat(str3)));
                            if (bundleM6276Q0 != null) {
                                bundleM6276Q0.putString("_cis", "referrer");
                            }
                            str = (String) obj2;
                            if (z) {
                                str2 = "Activity created with data 'referrer' without required params";
                                j46 j46Var3 = gu5Var.f6173x;
                                gu5.m4321k(j46Var3);
                                bundleM6276Q1 = j46Var3.m6276Q0(uri);
                                if (bundleM6276Q1 != null) {
                                    bundleM6276Q1.putString("_cis", "intent");
                                    if (bundleM6276Q1.containsKey("gclid")) {
                                    }
                                    zx5Var.m12098V(str, "_cmp", bundleM6276Q1);
                                    v45Var.m10577f(bundleM6276Q1, str);
                                }
                                if (!TextUtils.isEmpty(str3)) {
                                    gu5.m4323m(cs5Var);
                                    zr5Var = cs5Var.f3243B;
                                    zr5Var.m12036b(str3, "Activity created with referrer");
                                    if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                        if (str3.contains("gclid")) {
                                        }
                                        gu5.m4323m(cs5Var);
                                        zr5Var.m12035a(str2);
                                    } else {
                                        if (bundleM6276Q0 != null) {
                                            zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                            v45Var.m10577f(bundleM6276Q0, str);
                                        } else {
                                            gu5.m4323m(cs5Var);
                                            zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                        }
                                        gu5Var.f6175z.getClass();
                                        zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                                    }
                                }
                            } else {
                                str2 = "Activity created with data 'referrer' without required params";
                            }
                            str4 = "utm_medium";
                            if (!TextUtils.isEmpty(str3)) {
                                gu5.m4323m(cs5Var);
                                zr5Var = cs5Var.f3243B;
                                zr5Var.m12036b(str3, "Activity created with referrer");
                                if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                    if (str3.contains("gclid")) {
                                    }
                                    gu5.m4323m(cs5Var);
                                    zr5Var.m12035a(str2);
                                } else {
                                    if (bundleM6276Q0 != null) {
                                        zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                        v45Var.m10577f(bundleM6276Q0, str);
                                    } else {
                                        gu5.m4323m(cs5Var);
                                        zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                    }
                                    gu5Var.f6175z.getClass();
                                    zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                                }
                            }
                            break;
                        }
                        bundleM6276Q0 = null;
                        str = (String) obj2;
                        if (z) {
                            str2 = "Activity created with data 'referrer' without required params";
                            j46 j46Var4 = gu5Var.f6173x;
                            gu5.m4321k(j46Var4);
                            bundleM6276Q1 = j46Var4.m6276Q0(uri);
                            if (bundleM6276Q1 != null) {
                                bundleM6276Q1.putString("_cis", "intent");
                                if (bundleM6276Q1.containsKey("gclid")) {
                                }
                                zx5Var.m12098V(str, "_cmp", bundleM6276Q1);
                                v45Var.m10577f(bundleM6276Q1, str);
                            }
                            if (!TextUtils.isEmpty(str3)) {
                                gu5.m4323m(cs5Var);
                                zr5Var = cs5Var.f3243B;
                                zr5Var.m12036b(str3, "Activity created with referrer");
                                if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                    if (str3.contains("gclid")) {
                                    }
                                    gu5.m4323m(cs5Var);
                                    zr5Var.m12035a(str2);
                                } else {
                                    if (bundleM6276Q0 != null) {
                                        zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                        v45Var.m10577f(bundleM6276Q0, str);
                                    } else {
                                        gu5.m4323m(cs5Var);
                                        zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                    }
                                    gu5Var.f6175z.getClass();
                                    zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                                }
                            }
                        } else {
                            str2 = "Activity created with data 'referrer' without required params";
                        }
                        str4 = "utm_medium";
                        if (!TextUtils.isEmpty(str3)) {
                            gu5.m4323m(cs5Var);
                            zr5Var = cs5Var.f3243B;
                            zr5Var.m12036b(str3, "Activity created with referrer");
                            if (!gu5Var.f6168d.m3630Z(null, tq5.f16350G0)) {
                                if (str3.contains("gclid")) {
                                }
                                gu5.m4323m(cs5Var);
                                zr5Var.m12035a(str2);
                            } else {
                                if (bundleM6276Q0 != null) {
                                    zx5Var.m12098V(str, "_cmp", bundleM6276Q0);
                                    v45Var.m10577f(bundleM6276Q0, str);
                                } else {
                                    gu5.m4323m(cs5Var);
                                    zr5Var.m12036b(str3, "Referrer does not contain valid parameters");
                                }
                                gu5Var.f6175z.getClass();
                                zx5Var.m12101Y(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true, System.currentTimeMillis());
                            }
                        }
                    } catch (RuntimeException e2) {
                        e = e2;
                        cs5 cs5Var4 = ((gu5) ((zx5) rw0Var.f15050b).f19021a).f6170f;
                        gu5.m4323m(cs5Var4);
                        cs5Var4.f3248f.m12036b(e, "Throwable caught in handleReferrerForOnActivityCreated");
                        return;
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                }
                break;
            default:
                a16 a16Var = (a16) obj4;
                zq5 zq5Var = a16Var.f29d;
                gu5 gu5Var2 = (gu5) a16Var.f19021a;
                if (zq5Var == null) {
                    cs5 cs5Var5 = gu5Var2.f6170f;
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3248f.m12035a("Failed to send default event parameters to service");
                } else {
                    t56 t56Var = (t56) obj3;
                    if (gu5Var2.f6168d.m3630Z(null, tq5.f16382W0)) {
                        a16Var.m108g0(zq5Var, z ? null : (pk5) obj2, t56Var);
                    } else {
                        try {
                            zq5Var.mo5755A((Bundle) obj, t56Var);
                            a16Var.m103b0();
                        } catch (RemoteException e4) {
                            cs5 cs5Var6 = gu5Var2.f6170f;
                            gu5.m4323m(cs5Var6);
                            cs5Var6.f3248f.m12036b(e4, "Failed to send default event parameters to service");
                        }
                    }
                }
                break;
        }
    }

    public yq5(rw0 rw0Var, boolean z, Uri uri, String str, String str2) {
        this.f19948b = z;
        this.f19949c = uri;
        this.f19950d = str;
        this.f19951e = str2;
        this.f19952f = rw0Var;
    }

    public yq5(AppMeasurementDynamiteService appMeasurementDynamiteService, tm5 tm5Var, String str, String str2, boolean z) {
        this.f19949c = tm5Var;
        this.f19950d = str;
        this.f19951e = str2;
        this.f19948b = z;
        this.f19952f = appMeasurementDynamiteService;
    }

    public /* synthetic */ yq5(CloudMessagingReceiver cloudMessagingReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.f19949c = cloudMessagingReceiver;
        this.f19950d = intent;
        this.f19951e = context;
        this.f19948b = z;
        this.f19952f = pendingResult;
    }

    public yq5(a16 a16Var, t56 t56Var, boolean z, pk5 pk5Var, Bundle bundle) {
        this.f19949c = t56Var;
        this.f19948b = z;
        this.f19950d = pk5Var;
        this.f19951e = bundle;
        Objects.requireNonNull(a16Var);
        this.f19952f = a16Var;
    }
}
