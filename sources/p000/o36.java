package p000;

import com.google.android.gms.measurement.internal.C0538b;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class o36 implements gs5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11580a;

    /* JADX INFO: renamed from: b */
    public Object f11581b;

    /* JADX INFO: renamed from: c */
    public Object f11582c;

    /* JADX INFO: renamed from: d */
    public Object f11583d;

    public /* synthetic */ o36(C0538b c0538b, String str, Object obj, int i) {
        this.f11580a = i;
        this.f11581b = str;
        this.f11583d = obj;
        this.f11582c = c0538b;
    }

    /* JADX INFO: renamed from: a */
    public k56 m7952a() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1835a;
        w56 w56Var = (w56) this.f11581b;
        if (w56Var == null || (v45Var = (v45) this.f11583d) == null) {
            nl5.m7797e("Cannot build without parameters and/or key material");
            return null;
        }
        if (w56Var.f18072a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (w56Var.mo2830a() && ((Integer) this.f11582c) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((w56) this.f11581b).mo2830a() && ((Integer) this.f11582c) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        qo5 qo5Var = ((w56) this.f11581b).f18074c;
        if (qo5Var == qo5.f14289H) {
            e75VarM1835a = c46.f2050a;
        } else if (qo5Var == qo5.f14288G || qo5Var == qo5.f14287F) {
            e75VarM1835a = c46.m1835a(((Integer) this.f11582c).intValue());
        } else {
            if (qo5Var != qo5.f14286E) {
                C0522cg.m1953m("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(qo5Var)));
                return null;
            }
            e75VarM1835a = c46.m1836b(((Integer) this.f11582c).intValue());
        }
        return new k56((w56) this.f11581b, (v45) this.f11583d, e75VarM1835a, (Integer) this.f11582c);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0063 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0067 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x006b A[Catch: all -> 0x0023, PHI: r10
  0x006b: PHI (r10v7 int) = (r10v1 int), (r10v0 int) binds: [B:14:0x0030, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0023, blocks: (B:6:0x0020, B:21:0x006b, B:24:0x008f, B:15:0x0032, B:17:0x0058, B:19:0x0063, B:20:0x0067), top: B:31:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008e  */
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
    @Override // p000.gs5
    /* JADX INFO: renamed from: b */
    public void mo3552b(String str, int i, Throwable th, byte[] bArr, Map map) {
        ls5 ls5Var;
        qj5 qj5Var;
        String strSubstring;
        Object obj;
        switch (this.f11580a) {
            case 0:
                ((C0538b) this.f11582c).m2123z(true, i, th, bArr, (String) this.f11581b, (ArrayList) this.f11583d, map);
                return;
            default:
                long j = ((b46) this.f11583d).f1311a;
                C0538b c0538b = (C0538b) this.f11582c;
                String str2 = (String) this.f11581b;
                c0538b.mo2084c().mo1242N();
                c0538b.m2105m0();
                if (bArr == null) {
                    try {
                        bArr = new byte[0];
                    } finally {
                        c0538b.f2467J = false;
                        c0538b.m2072O();
                    }
                }
                if (i == 200) {
                    if (th == null) {
                        qj5 qj5Var2 = c0538b.f2485c;
                        C0538b.m2059U(qj5Var2);
                        qj5Var2.m9254V(Long.valueOf(j));
                        c0538b.mo2082b().f3244C.m12037c(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                        ls5Var = c0538b.f2484b;
                        C0538b.m2059U(ls5Var);
                        if (ls5Var.m7301S()) {
                            qj5Var = c0538b.f2485c;
                            C0538b.m2059U(qj5Var);
                            if (qj5Var.m9252U(str2)) {
                                c0538b.m2117t(str2);
                            } else {
                                c0538b.m2071N();
                            }
                        } else {
                            c0538b.m2071N();
                        }
                    } else {
                        String str3 = new String(bArr, StandardCharsets.UTF_8);
                        strSubstring = str3.substring(0, Math.min(32, str3.length()));
                        zr5 zr5Var = c0538b.mo2082b().f3253z;
                        Integer numValueOf = Integer.valueOf(i);
                        obj = th;
                        if (th == null) {
                            obj = strSubstring;
                        }
                        zr5Var.m12038d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
                        qj5 qj5Var3 = c0538b.f2485c;
                        C0538b.m2059U(qj5Var3);
                        qj5Var3.m9262a0(Long.valueOf(j));
                        c0538b.m2071N();
                    }
                } else if (i == 204) {
                    i = 204;
                    if (th == null) {
                        qj5 qj5Var4 = c0538b.f2485c;
                        C0538b.m2059U(qj5Var4);
                        qj5Var4.m9254V(Long.valueOf(j));
                        c0538b.mo2082b().f3244C.m12037c(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                        ls5Var = c0538b.f2484b;
                        C0538b.m2059U(ls5Var);
                        if (ls5Var.m7301S()) {
                            qj5Var = c0538b.f2485c;
                            C0538b.m2059U(qj5Var);
                            if (qj5Var.m9252U(str2)) {
                                c0538b.m2117t(str2);
                            } else {
                                c0538b.m2071N();
                            }
                        } else {
                            c0538b.m2071N();
                        }
                    } else {
                        String str4 = new String(bArr, StandardCharsets.UTF_8);
                        strSubstring = str4.substring(0, Math.min(32, str4.length()));
                        zr5 zr5Var2 = c0538b.mo2082b().f3253z;
                        Integer numValueOf2 = Integer.valueOf(i);
                        obj = th;
                        if (th == null) {
                            obj = strSubstring;
                        }
                        zr5Var2.m12038d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf2, obj);
                        qj5 qj5Var5 = c0538b.f2485c;
                        C0538b.m2059U(qj5Var5);
                        qj5Var5.m9262a0(Long.valueOf(j));
                        c0538b.m2071N();
                    }
                } else {
                    String str5 = new String(bArr, StandardCharsets.UTF_8);
                    strSubstring = str5.substring(0, Math.min(32, str5.length()));
                    zr5 zr5Var3 = c0538b.mo2082b().f3253z;
                    Integer numValueOf3 = Integer.valueOf(i);
                    obj = th;
                    if (th == null) {
                        obj = strSubstring;
                    }
                    zr5Var3.m12038d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf3, obj);
                    qj5 qj5Var6 = c0538b.f2485c;
                    C0538b.m2059U(qj5Var6);
                    qj5Var6.m9262a0(Long.valueOf(j));
                    c0538b.m2071N();
                }
                return;
        }
    }

    /* JADX INFO: renamed from: c */
    public w56 m7953c() throws GeneralSecurityException {
        Integer num = (Integer) this.f11581b;
        if (num == null) {
            nl5.m7797e("key size not set");
            return null;
        }
        if (((Integer) this.f11583d) == null) {
            nl5.m7797e("tag size not set");
            return null;
        }
        if (((qo5) this.f11582c) != null) {
            return new w56(num.intValue(), ((Integer) this.f11583d).intValue(), (qo5) this.f11582c);
        }
        nl5.m7797e("variant not set");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public x56 m7954d() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1835a;
        d66 d66Var = (d66) this.f11581b;
        if (d66Var == null || (v45Var = (v45) this.f11583d) == null) {
            nl5.m7797e("Cannot build without parameters and/or key material");
            return null;
        }
        if (d66Var.f3483a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (d66Var.mo2830a() && ((Integer) this.f11582c) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((d66) this.f11581b).mo2830a() && ((Integer) this.f11582c) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ll5 ll5Var = ((d66) this.f11581b).f3485c;
        if (ll5Var == ll5.f10054F) {
            e75VarM1835a = c46.f2050a;
        } else if (ll5Var == ll5.f10053E || ll5Var == ll5.f10052D) {
            e75VarM1835a = c46.m1835a(((Integer) this.f11582c).intValue());
        } else {
            if (ll5Var != ll5.f10051C) {
                C0522cg.m1953m("Unknown HmacParameters.Variant: ".concat(String.valueOf(ll5Var)));
                return null;
            }
            e75VarM1835a = c46.m1836b(((Integer) this.f11582c).intValue());
        }
        return new x56((d66) this.f11581b, (v45) this.f11583d, e75VarM1835a, (Integer) this.f11582c);
    }

    /* JADX INFO: renamed from: e */
    public void m7955e(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i << 3)));
        }
        this.f11581b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: f */
    public void m7956f(int i) {
        if (i < 10 || 16 < i) {
            throw new GeneralSecurityException(n32.m7629e(i, "Invalid tag size for AesCmacParameters: "));
        }
        this.f11583d = Integer.valueOf(i);
    }
}
