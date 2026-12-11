package p000;

import android.content.Context;
import android.preference.PreferenceManager;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ay4 {

    /* JADX INFO: renamed from: a */
    public Context f1204a = null;

    /* JADX INFO: renamed from: b */
    public Object f1205b = null;

    /* JADX INFO: renamed from: c */
    public Object f1206c = null;

    /* JADX INFO: renamed from: d */
    public Object f1207d = null;

    /* JADX INFO: renamed from: e */
    public Object f1208e = null;

    /* JADX INFO: renamed from: f */
    public Object f1209f = null;

    /* JADX INFO: renamed from: g */
    public Object f1210g = null;

    /* JADX INFO: renamed from: h */
    public Object f1211h;

    /* JADX INFO: renamed from: a */
    public static f55 m1292a(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            zd6 zd6VarM11960u = zd6.m11960u(byteArrayInputStream, hh5.f6619a);
            byteArrayInputStream.close();
            zd6 zd6VarM1546W = bm0.m1526C(zd6VarM11960u).m1546W();
            kh5 kh5Var = (kh5) zd6VarM1546W.mo1410d(5);
            kh5Var.m6824a(zd6VarM1546W);
            return new f55((xd6) kh5Var, 8);
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized r55 m1293b() {
        r55 r55Var;
        try {
            if (((String) this.f1205b) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            od6 od6Var = (od6) this.f1210g;
            if (od6Var != null && ((l95) this.f1209f) == null) {
                this.f1209f = new l95(jd1.m6432i0(od6Var.m9843c()), 3);
            }
            synchronized (r55.f14597e) {
                try {
                    Context context = this.f1204a;
                    String str = (String) this.f1205b;
                    String str2 = (String) this.f1206c;
                    byte[] bArrM4975E = null;
                    if (str != null) {
                        Context applicationContext = context.getApplicationContext();
                        try {
                            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                            if (string != null) {
                                bArrM4975E = im4.m4975E(string);
                            }
                        } catch (ClassCastException | IllegalArgumentException unused) {
                            throw new CharConversionException(n32.m7633i("can't read keyset; the pref value ", str, " is not a valid hex string"));
                        }
                    } else {
                        C0522cg.m1952l("keysetName cannot be null");
                    }
                    String str3 = (String) this.f1207d;
                    if (bArrM4975E == null) {
                        if (str3 != null) {
                            this.f1208e = m1295d();
                        }
                        l95 l95Var = (l95) this.f1209f;
                        if (l95Var == null) {
                            throw new GeneralSecurityException("cannot read or generate keyset");
                        }
                        bm0 bm0VarM1525B = bm0.m1525B(l95Var);
                        wx4 wx4Var = new wx4(this.f1204a, (String) this.f1205b, (String) this.f1206c);
                        g16 g16Var = (g16) this.f1208e;
                        try {
                            if (g16Var != null) {
                                bm0VarM1525B.m1538N(wx4Var, g16Var, new byte[0]);
                            } else {
                                wx4Var.m11115F(bm0VarM1525B.m1546W());
                            }
                            zd6 zd6VarM1546W = bm0VarM1525B.m1546W();
                            kh5 kh5Var = (kh5) zd6VarM1546W.mo1410d(5);
                            kh5Var.m6824a(zd6VarM1546W);
                            this.f1211h = new f55((xd6) kh5Var, 8);
                        } catch (IOException e) {
                            throw new GeneralSecurityException(e);
                        }
                    } else if (str3 != null) {
                        this.f1211h = m1294c(bArrM4975E);
                    } else {
                        this.f1211h = m1292a(bArrM4975E);
                    }
                    r55Var = new r55(this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return r55Var;
    }

    /* JADX INFO: renamed from: c */
    public f55 m1294c(byte[] bArr) {
        try {
            this.f1208e = j16.m6226a((String) this.f1207d);
            try {
                zd6 zd6VarM1546W = bm0.m1524A(new v45(new ByteArrayInputStream(bArr), 7), (g16) this.f1208e, new byte[0]).m1546W();
                kh5 kh5Var = (kh5) zd6VarM1546W.mo1410d(5);
                kh5Var.m6824a(zd6VarM1546W);
                return new f55((xd6) kh5Var, 8);
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return m1292a(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            try {
                f55 f55VarM1292a = m1292a(bArr);
                Object obj = r55.f14597e;
                Log.w("r55", "cannot use Android Keystore, it'll be disabled", e2);
                return f55VarM1292a;
            } catch (IOException unused2) {
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public g16 m1295d() throws KeyStoreException {
        Object obj = r55.f14597e;
        try {
            boolean zM6227b = j16.m6227b((String) this.f1207d);
            try {
                return j16.m6226a((String) this.f1207d);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zM6227b) {
                    throw new KeyStoreException(n32.m7633i("the master key ", (String) this.f1207d, " exists but is unusable"), e);
                }
                Object obj2 = r55.f14597e;
                Log.w("r55", "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            Object obj3 = r55.f14597e;
            Log.w("r55", "cannot use Android Keystore, it'll be disabled", e2);
            return null;
        }
    }
}
