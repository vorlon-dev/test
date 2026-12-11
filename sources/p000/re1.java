package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import androidx.media3.extractor.p003ts.TsExtractor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class re1 {

    /* JADX INFO: renamed from: c */
    public static re1 f14713c;

    /* JADX INFO: renamed from: a */
    public final Context f14714a;

    /* JADX INFO: renamed from: b */
    public volatile String f14715b;

    public re1(Context context) {
        this.f14714a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static re1 m9504a(Context context) {
        lh0.m7228k(context);
        synchronized (re1.class) {
            if (f14713c == null) {
                hn5 hn5Var = y16.f19333a;
                synchronized (y16.class) {
                    if (y16.f19337e == null) {
                        y16.f19337e = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f14713c = new re1(context);
            }
        }
        return f14713c;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m9505c(PackageInfo packageInfo, boolean z) {
        yf5 yf5Var;
        int i;
        if (packageInfo != null) {
            if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & TsExtractor.TS_STREAM_TYPE_AC3) == 0) ? false : true;
            }
            try {
                yf5 yf5Var2 = z ? h06.f6279c : h06.f6278b;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] byteArray = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        byteArray = signatureArr[0].toByteArray();
                    }
                    if (byteArray != null) {
                        fa5 fa5Var = hd5.f6543d;
                        Object[] objArr = {byteArray};
                        nz1.m7898N(1, objArr);
                        yf5Var = new yf5(1, objArr);
                    } else {
                        fa5 fa5Var2 = hd5.f6543d;
                        yf5Var = yf5.f19651v;
                    }
                } else {
                    if (i2 < 28) {
                        throw new IllegalStateException();
                    }
                    SigningInfo signingInfo = packageInfo.signingInfo;
                    if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                        fa5 fa5Var3 = hd5.f6543d;
                        yf5Var = yf5.f19651v;
                    } else {
                        fa5 fa5Var4 = hd5.f6543d;
                        Object[] objArrCopyOf = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i3 = 0;
                        int i4 = 0;
                        while (i3 < length) {
                            byte[] byteArray2 = signingCertificateHistory[i3].toByteArray();
                            byteArray2.getClass();
                            int length2 = objArrCopyOf.length;
                            int i5 = i4 + 1;
                            if (i5 < 0) {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                            if (i5 <= length2) {
                                i = length2;
                            } else {
                                i = (length2 >> 1) + length2 + 1;
                                if (i < i5) {
                                    int iHighestOneBit = Integer.highestOneBit(i4);
                                    i = iHighestOneBit + iHighestOneBit;
                                }
                                if (i < 0) {
                                    i = Integer.MAX_VALUE;
                                }
                            }
                            if (i > length2) {
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i);
                            }
                            objArrCopyOf[i4] = byteArray2;
                            i3++;
                            i4 = i5;
                        }
                        yf5Var = i4 == 0 ? yf5.f19651v : new yf5(i4, objArrCopyOf);
                    }
                }
                if (yf5Var.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                hd5 hd5VarMo3355i = yf5Var.mo3355i();
                int size = hd5VarMo3355i.size();
                int i6 = 0;
                while (i6 < size) {
                    byte[] bArr = (byte[]) hd5VarMo3355i.get(i6);
                    fa5 fa5VarM4497k = yf5Var2.listIterator(0);
                    do {
                        int i7 = i6 + 1;
                        if (!fa5VarM4497k.hasNext()) {
                            i6 = i7;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) fa5VarM4497k.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if ((z ? m9506d(packageInfo, h06.f6277a) : m9506d(packageInfo, h06.f6277a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static dv5 m9506d(PackageInfo packageInfo, dv5... dv5VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            lw5 lw5Var = new lw5(packageInfo.signatures[0].toByteArray());
            for (int i = 0; i < dv5VarArr.length; i++) {
                if (dv5VarArr[i].equals(lw5Var)) {
                    return dv5VarArr[i];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x01c6  */
    /* JADX INFO: renamed from: b */
    public final boolean m9507b(int i) {
        pe6 pe6VarM8888f;
        int length;
        ApplicationInfo applicationInfo;
        String[] packagesForUid = this.f14714a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (length = packagesForUid.length) == 0) {
            pe6VarM8888f = pe6.m8888f("no pkgs");
        } else {
            pe6VarM8888f = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    lh0.m7228k(pe6VarM8888f);
                    break;
                }
                String str = packagesForUid[i2];
                if (str == null) {
                    pe6VarM8888f = pe6.m8888f("null pkg");
                } else if (str.equals(this.f14715b)) {
                    pe6VarM8888f = pe6.f13392d;
                } else {
                    hn5 hn5Var = y16.f19333a;
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            y16.m11456a();
                            boolean zM4836V = ((i75) y16.f19335c).m4836V();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            if (zM4836V) {
                                boolean zM8111a = oe1.m8111a(this.f14714a);
                                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads2 = StrictMode.allowThreadDiskReads();
                                try {
                                    lh0.m7228k(y16.f19337e);
                                    try {
                                        y16.m11456a();
                                        lh0.m7228k(y16.f19337e);
                                        Context context = (Context) o13.m7943U(o13.m7942T(new o13(y16.f19337e)));
                                        try {
                                            i75 i75Var = (i75) y16.f19335c;
                                            Parcel parcelM7045S = i75Var.m7045S();
                                            int i3 = bm5.f1639a;
                                            parcelM7045S.writeInt(1);
                                            int iM10305v0 = u30.m10305v0(parcelM7045S, 20293);
                                            u30.m10277f0(parcelM7045S, 1, str);
                                            u30.m10303u0(parcelM7045S, 2, 4);
                                            parcelM7045S.writeInt(zM8111a ? 1 : 0);
                                            u30.m10303u0(parcelM7045S, 3, 4);
                                            parcelM7045S.writeInt(0);
                                            u30.m10267a0(parcelM7045S, 4, new o13(context));
                                            u30.m10303u0(parcelM7045S, 5, 4);
                                            parcelM7045S.writeInt(0);
                                            u30.m10303u0(parcelM7045S, 6, 4);
                                            parcelM7045S.writeInt(1);
                                            u30.m10303u0(parcelM7045S, 8, 4);
                                            parcelM7045S.writeInt(0);
                                            u30.m10313z0(parcelM7045S, iM10305v0);
                                            Parcel parcelM7043Q = i75Var.m7043Q(parcelM7045S, 6);
                                            r56 r56Var = (r56) bm5.m1576a(parcelM7043Q, r56.CREATOR);
                                            parcelM7043Q.recycle();
                                            if (r56Var.f14601a) {
                                                lh0.m7216Q(r56Var.f14604d);
                                                pe6VarM8888f = new pe6(true, null, null);
                                            } else {
                                                String str2 = r56Var.f14602b;
                                                PackageManager.NameNotFoundException nameNotFoundException = gk5.m4195J(r56Var.f14603c) == 4 ? new PackageManager.NameNotFoundException() : null;
                                                if (str2 == null) {
                                                    str2 = "error checking package certificate";
                                                }
                                                lh0.m7216Q(r56Var.f14604d);
                                                gk5.m4195J(r56Var.f14603c);
                                                pe6VarM8888f = new pe6(false, str2, nameNotFoundException);
                                            }
                                        } catch (RemoteException e) {
                                            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                                            pe6VarM8888f = pe6.m8889g("module call", e);
                                        }
                                    } catch (qp0 e2) {
                                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                                        pe6VarM8888f = pe6.m8889g("module init: ".concat(String.valueOf(e2.getMessage())), e2);
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                } catch (Throwable th) {
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads2);
                                    throw th;
                                }
                            } else {
                                try {
                                    PackageInfo packageInfo = this.f14714a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                    boolean zM8111a2 = oe1.m8111a(this.f14714a);
                                    if (packageInfo == null) {
                                        pe6VarM8888f = pe6.m8888f("null pkg");
                                    } else {
                                        Signature[] signatureArr = packageInfo.signatures;
                                        if (signatureArr == null || signatureArr.length != 1) {
                                            pe6VarM8888f = pe6.m8888f("single cert required");
                                        } else {
                                            lw5 lw5Var = new lw5(packageInfo.signatures[0].toByteArray());
                                            String str3 = packageInfo.packageName;
                                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads3 = StrictMode.allowThreadDiskReads();
                                            try {
                                                pe6 pe6VarM11457b = y16.m11457b(str3, lw5Var, zM8111a2, false);
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                if (pe6VarM11457b.f13393a && (applicationInfo = packageInfo.applicationInfo) != null && (applicationInfo.flags & 2) != 0) {
                                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads4 = StrictMode.allowThreadDiskReads();
                                                    try {
                                                        pe6 pe6VarM11457b2 = y16.m11457b(str3, lw5Var, false, true);
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        if (pe6VarM11457b2.f13393a) {
                                                            pe6VarM8888f = pe6.m8888f("debuggable release cert app rejected");
                                                        }
                                                    } catch (Throwable th2) {
                                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads4);
                                                        throw th2;
                                                    }
                                                }
                                                pe6VarM8888f = pe6VarM11457b;
                                            } catch (Throwable th3) {
                                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads3);
                                                throw th3;
                                            }
                                        }
                                    }
                                    if (pe6VarM8888f.f13393a) {
                                        this.f14715b = str;
                                    }
                                } catch (PackageManager.NameNotFoundException e3) {
                                    pe6VarM8888f = pe6.m8889g("no pkg ".concat(str), e3);
                                }
                            }
                        } catch (Throwable th4) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th4;
                        }
                    } catch (RemoteException | qp0 e4) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e4);
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                    if (pe6VarM8888f.f13393a) {
                        this.f14715b = str;
                    }
                }
                if (pe6VarM8888f.f13393a) {
                    break;
                }
                i2++;
            }
        }
        if (!pe6VarM8888f.f13393a && Log.isLoggable("GoogleCertificatesRslt", 3)) {
            Throwable th5 = (Throwable) pe6VarM8888f.f13395c;
            if (th5 != null) {
                Log.d("GoogleCertificatesRslt", pe6VarM8888f.mo8894e(), th5);
            } else {
                Log.d("GoogleCertificatesRslt", pe6VarM8888f.mo8894e());
            }
        }
        return pe6VarM8888f.f13393a;
    }
}
