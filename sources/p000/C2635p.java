package p000;

import io.flutter.plugins.firebase.auth.Constants;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: p */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2635p implements t81, mb5 {

    /* JADX INFO: renamed from: a */
    public boolean f13038a = true;

    /* JADX INFO: renamed from: b */
    public Object f13039b;

    /* JADX INFO: renamed from: c */
    public Object f13040c;

    /* JADX INFO: renamed from: d */
    public Object f13041d;

    /* JADX INFO: renamed from: e */
    public Object f13042e;

    /* JADX WARN: Code duplicated, block: B:110:0x0278  */
    /* JADX WARN: Code duplicated, block: B:111:0x027b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0281  */
    /* JADX WARN: Code duplicated, block: B:116:0x0299  */
    /* JADX WARN: Code duplicated, block: B:118:0x029e  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:161:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    public C2635p(n06 n06Var, tj3 tj3Var) throws Throwable {
        zm3 zm3VarM7545a;
        Throwable th;
        char c;
        long j;
        long j2;
        String str;
        int i = 1;
        b06 b06Var = n06Var.f10918a;
        wz5 wz5Var = n06Var.f10919b;
        if (b06Var.f1242a.isEmpty()) {
            wz5.m11139A().equals(wz5Var);
        }
        this.f13039b = wz5Var.m11141t();
        this.f13040c = wz5Var.m11142u();
        wz5Var.getClass();
        wz5Var.getClass();
        Throwable th2 = null;
        Map mapM11146y = wz5Var.m11145x() == 0 ? null : wz5Var.m11146y();
        if (mapM11146y != null) {
            xr1.m11376j(mapM11146y.keySet());
        } else {
            Object[] objArr = bn3.f1642x;
        }
        int iM11145x = wz5Var.m11145x();
        b06 b06Var2 = n06Var.f10918a;
        char c2 = 3;
        if (iM11145x > 0) {
            Collection<nz5> collectionValues = wz5Var.m11146y().values();
            if (collectionValues == null) {
                zm3VarM7545a = zm3.f20622v;
            } else {
                mr1 mr1VarM7815a = nr1.m7815a();
                for (nz5 nz5Var : collectionValues) {
                    int iM7929H = nz5Var.m7929H();
                    int i2 = iM7929H - 1;
                    if (iM7929H == 0) {
                        throw null;
                    }
                    if (i2 == 0) {
                        mr1VarM7815a.m7546b(nz5Var.m7930t(), Long.valueOf(nz5Var.m7931u()));
                    } else if (i2 == 1) {
                        mr1VarM7815a.m7546b(nz5Var.m7930t(), Boolean.valueOf(nz5Var.m7932v()));
                    } else if (i2 == 2) {
                        mr1VarM7815a.m7546b(nz5Var.m7930t(), Double.valueOf(nz5Var.m7933w()));
                    } else if (i2 == 3) {
                        mr1VarM7815a.m7546b(nz5Var.m7930t(), nz5Var.m7934x());
                    } else {
                        if (i2 != 4) {
                            C0522cg.m1953m("Could not serialize Flag for override: ".concat(String.valueOf(nz5Var.m7930t())));
                            throw null;
                        }
                        mr1VarM7815a.m7546b(nz5Var.m7930t(), nz5Var.m7935y().m10622j());
                    }
                }
                zm3VarM7545a = mr1VarM7815a.m7545a(false);
            }
            if (!zm3VarM7545a.isEmpty()) {
                HashMap map = new HashMap(zm3VarM7545a);
                cs1 cs1Var = b06Var2.f1242a;
                zr1 zr1Var = new zr1();
                mo4 it = cs1Var.iterator();
                while (true) {
                    AbstractC2983x0 abstractC2983x0 = (AbstractC2983x0) it;
                    if (!abstractC2983x0.hasNext()) {
                        for (String str2 : map.keySet()) {
                            Object obj = map.get(str2);
                            int length = str2.length();
                            if (length <= 19) {
                                if (length == 0) {
                                    th = th2;
                                    c = c2;
                                } else {
                                    th = th2;
                                    c = c2;
                                    long jCharAt = str2.charAt(0) - '0';
                                    if (jCharAt >= 1) {
                                        if (jCharAt <= 9) {
                                            int i3 = i;
                                            while (true) {
                                                if (i3 >= length) {
                                                    j = 0;
                                                    if (jCharAt >= 0 && jCharAt <= 2305843009213693951L) {
                                                        j2 = jCharAt;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                int iCharAt = str2.charAt(i3) - '0';
                                                j = 0;
                                                if (!((iCharAt < 0) | (iCharAt > 9))) {
                                                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                                                    i3++;
                                                }
                                            }
                                        }
                                        if (j2 == j) {
                                            str = str2;
                                        } else {
                                            str = th;
                                        }
                                        if (obj instanceof String) {
                                            zr1Var.m12027c(new a06(4, j2, 0L, obj, str));
                                        } else if (obj instanceof byte[]) {
                                            zr1Var.m12027c(new a06(5, j2, 0L, obj, str));
                                        } else if (obj instanceof Boolean) {
                                            zr1Var.m12027c(new a06(((Boolean) obj).booleanValue() ? 1 : 0, j2, 0L, null, str));
                                        } else if (obj instanceof Long) {
                                            zr1Var.m12027c(new a06(2, j2, ((Long) obj).longValue(), null, str));
                                        } else {
                                            if (obj instanceof Double) {
                                                String strValueOf = String.valueOf(obj);
                                                C0522cg.m1953m(ba0.m1380s(new StringBuilder(str2.length() + 28 + strValueOf.length()), "Cannot serialize override ", str2, ": ", strValueOf));
                                                throw th;
                                            }
                                            zr1Var.m12027c(new a06(3, j2, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null, str));
                                        }
                                        c2 = c;
                                        th2 = th;
                                        i = 1;
                                    }
                                    j2 = j;
                                    if (j2 == j) {
                                        str = str2;
                                    } else {
                                        str = th;
                                    }
                                    if (obj instanceof String) {
                                        zr1Var.m12027c(new a06(4, j2, 0L, obj, str));
                                    } else if (obj instanceof byte[]) {
                                        zr1Var.m12027c(new a06(5, j2, 0L, obj, str));
                                    } else if (obj instanceof Boolean) {
                                        zr1Var.m12027c(new a06(((Boolean) obj).booleanValue() ? 1 : 0, j2, 0L, null, str));
                                    } else if (obj instanceof Long) {
                                        zr1Var.m12027c(new a06(2, j2, ((Long) obj).longValue(), null, str));
                                    } else {
                                        if (obj instanceof Double) {
                                            String strValueOf2 = String.valueOf(obj);
                                            C0522cg.m1953m(ba0.m1380s(new StringBuilder(str2.length() + 28 + strValueOf2.length()), "Cannot serialize override ", str2, ": ", strValueOf2));
                                            throw th;
                                        }
                                        zr1Var.m12027c(new a06(3, j2, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null, str));
                                    }
                                    c2 = c;
                                    th2 = th;
                                    i = 1;
                                }
                                j = 0;
                                j2 = 0;
                                if (j2 == j) {
                                    str = str2;
                                } else {
                                    str = th;
                                }
                                if (obj instanceof String) {
                                    zr1Var.m12027c(new a06(4, j2, 0L, obj, str));
                                } else if (obj instanceof byte[]) {
                                    zr1Var.m12027c(new a06(5, j2, 0L, obj, str));
                                } else if (obj instanceof Boolean) {
                                    zr1Var.m12027c(new a06(((Boolean) obj).booleanValue() ? 1 : 0, j2, 0L, null, str));
                                } else if (obj instanceof Long) {
                                    zr1Var.m12027c(new a06(2, j2, ((Long) obj).longValue(), null, str));
                                } else {
                                    if (obj instanceof Double) {
                                        String strValueOf3 = String.valueOf(obj);
                                        C0522cg.m1953m(ba0.m1380s(new StringBuilder(str2.length() + 28 + strValueOf3.length()), "Cannot serialize override ", str2, ": ", strValueOf3));
                                        throw th;
                                    }
                                    zr1Var.m12027c(new a06(3, j2, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null, str));
                                }
                                c2 = c;
                                th2 = th;
                                i = 1;
                            } else {
                                th = th2;
                                c = c2;
                            }
                            j = 0;
                            j2 = j;
                            if (j2 == j) {
                                str = str2;
                            } else {
                                str = th;
                            }
                            if (obj instanceof String) {
                                zr1Var.m12027c(new a06(4, j2, 0L, obj, str));
                            } else if (obj instanceof byte[]) {
                                zr1Var.m12027c(new a06(5, j2, 0L, obj, str));
                            } else if (obj instanceof Boolean) {
                                zr1Var.m12027c(new a06(((Boolean) obj).booleanValue() ? 1 : 0, j2, 0L, null, str));
                            } else if (obj instanceof Long) {
                                zr1Var.m12027c(new a06(2, j2, ((Long) obj).longValue(), null, str));
                            } else {
                                if (obj instanceof Double) {
                                    String strValueOf4 = String.valueOf(obj);
                                    C0522cg.m1953m(ba0.m1380s(new StringBuilder(str2.length() + 28 + strValueOf4.length()), "Cannot serialize override ", str2, ": ", strValueOf4));
                                    throw th;
                                }
                                zr1Var.m12027c(new a06(3, j2, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null, str));
                            }
                            c2 = c;
                            th2 = th;
                            i = 1;
                        }
                        b06Var2 = new b06(zr1Var.m12032i());
                        break;
                    }
                    a06 a06Var = (a06) abstractC2983x0.next();
                    Object obj2 = a06Var.f15b;
                    long j3 = a06Var.f14a;
                    Object objRemove = map.remove(obj2 == null ? Long.toString(j3) : obj2);
                    if (objRemove == null) {
                        zr1Var.m12027c(a06Var);
                    } else if (objRemove instanceof String) {
                        zr1Var.m12027c(new a06(4, a06Var.f14a, 0L, objRemove, a06Var.f15b));
                    } else if (objRemove instanceof byte[]) {
                        zr1Var.m12027c(new a06(5, a06Var.f14a, 0L, objRemove, a06Var.f15b));
                    } else if (objRemove instanceof Boolean) {
                        zr1Var.m12027c(new a06(((Boolean) objRemove).booleanValue() ? 1 : 0, a06Var.f14a, 0L, null, a06Var.f15b));
                    } else if (objRemove instanceof Long) {
                        zr1Var.m12027c(new a06(2, a06Var.f14a, ((Long) objRemove).longValue(), null, a06Var.f15b));
                    } else {
                        if (!(objRemove instanceof Double)) {
                            String string = a06Var.f15b;
                            string = string == null ? Long.toString(j3) : string;
                            String string2 = objRemove.toString();
                            throw new IllegalStateException(ba0.m1380s(new StringBuilder(String.valueOf(string).length() + 46 + string2.length()), "Cannot serialize override for existing flag ", string, ": ", string2));
                        }
                        zr1Var.m12027c(new a06(3, a06Var.f14a, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null, a06Var.f15b));
                    }
                }
            }
        }
        int size = ((cn3) b06Var2.f1242a).f2364v.size() + 3;
        dc0.m2970K(size, "expectedSize");
        mr1 mr1Var = new mr1(size);
        mo4 it2 = b06Var2.f1242a.iterator();
        while (true) {
            AbstractC2983x0 abstractC2983x1 = (AbstractC2983x0) it2;
            if (!abstractC2983x1.hasNext()) {
                mr1Var.m7546b("__phenotype_server_token", wz5Var.m11143v());
                mr1Var.m7546b("__phenotype_snapshot_token", wz5Var.m11141t());
                mr1Var.m7546b("__phenotype_configuration_version", Long.valueOf(wz5Var.m11144w()));
                this.f13041d = mr1Var.m7545a(false);
                this.f13042e = tj3Var;
                return;
            }
            a06 a06Var2 = (a06) abstractC2983x1.next();
            String string3 = a06Var2.f15b;
            if (string3 == null) {
                string3 = Long.toString(a06Var2.f14a);
            }
            mr1Var.m7546b(string3, a06Var2.m5a());
        }
    }

    @Override // p000.t81
    public void close() {
        this.f13038a = true;
        jd1.m6401A(((byte[]) this.f13041d) != null, "Lack of request message. GET request is only supported for unary requests");
        ((h23) ((AbstractC2724r) this.f13042e)).f6307m.m4281A((fl2) this.f13039b, (byte[]) this.f13041d);
        this.f13041d = null;
        this.f13039b = null;
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: d */
    public void mo8156d(hh3 hh3Var) {
        h64 h64Var = (h64) this.f13040c;
        jd1.m6401A(((byte[]) this.f13041d) == null, "writePayload should not be called multiple times");
        try {
            this.f13041d = AbstractC0446au.m1236b(hh3Var);
            nz1[] nz1VarArr = h64Var.f6392a;
            nz1[] nz1VarArr2 = h64Var.f6392a;
            for (nz1 nz1Var : nz1VarArr) {
                nz1Var.mo7416B(0);
            }
            byte[] bArr = (byte[]) this.f13041d;
            long length = bArr.length;
            long length2 = bArr.length;
            for (nz1 nz1Var2 : h64Var.f6392a) {
                nz1Var2.mo7417C(0, length, length2);
            }
            long length3 = ((byte[]) this.f13041d).length;
            for (nz1 nz1Var3 : nz1VarArr2) {
                nz1Var3.mo7418D(length3);
            }
            long length4 = ((byte[]) this.f13041d).length;
            for (nz1 nz1Var4 : nz1VarArr2) {
                nz1Var4.mo3154E(length4);
            }
        } catch (IOException e) {
            qg1.m9205m(e);
        }
    }

    /* JADX INFO: renamed from: e */
    public sl2 m8713e() {
        return new sl2((rl2) this.f13041d, (String) this.f13042e, (ih3) this.f13039b, (ih3) this.f13040c, this.f13038a);
    }

    @Override // p000.t81
    public boolean isClosed() {
        return this.f13038a;
    }

    @Override // p000.mb5
    /* JADX INFO: renamed from: zza */
    public String mo12156zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.EMAIL, (String) this.f13039b);
        jSONObject.put("password", (String) this.f13040c);
        jSONObject.put("returnSecureToken", this.f13038a);
        String str = (String) this.f13041d;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = (String) this.f13042e;
        if (str2 != null) {
            tx3.m10174L(jSONObject, "captchaResponse", str2);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }

    @Override // p000.t81
    public void flush() {
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: a */
    public void mo8153a(int i) {
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: b */
    public t81 mo8154b(boolean z) {
        return this;
    }

    @Override // p000.t81
    /* JADX INFO: renamed from: c */
    public t81 mo8155c(v00 v00Var) {
        return this;
    }

    public C2635p(n56 n56Var, tj3 tj3Var) {
        n56.m7657A().equals(n56Var);
        this.f13039b = n56Var.m7664t();
        this.f13040c = n56Var.m7665u();
        int i = xr1.f19133c;
        Object[] objArr = bn3.f1642x;
        int iM7669y = n56Var.m7669y() + 3;
        dc0.m2970K(iM7669y, "expectedSize");
        mr1 mr1Var = new mr1(iM7669y);
        for (p56 p56Var : n56Var.m7668x()) {
            int iM8747G = p56Var.m8747G();
            int i2 = iM8747G - 1;
            if (iM8747G == 0) {
                throw null;
            }
            if (i2 == 0) {
                mr1Var.m7546b(p56Var.m8748t(), Long.valueOf(p56Var.m8749u()));
            } else if (i2 == 1) {
                mr1Var.m7546b(p56Var.m8748t(), Boolean.valueOf(p56Var.m8750v()));
            } else if (i2 == 2) {
                mr1Var.m7546b(p56Var.m8748t(), Double.valueOf(p56Var.m8751w()));
            } else if (i2 == 3) {
                mr1Var.m7546b(p56Var.m8748t(), p56Var.m8752x());
            } else if (i2 == 4) {
                mr1Var.m7546b(p56Var.m8748t(), p56Var.m8753y().m10622j());
            }
        }
        mr1Var.m7546b("__phenotype_server_token", n56Var.m7666v());
        mr1Var.m7546b("__phenotype_snapshot_token", n56Var.m7664t());
        mr1Var.m7546b("__phenotype_configuration_version", Long.valueOf(n56Var.m7667w()));
        this.f13041d = mr1Var.m7545a(false);
        this.f13042e = tj3Var;
    }
}
