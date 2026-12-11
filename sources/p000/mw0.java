package p000;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Random;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import p008j$.util.DesugarTimeZone;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mw0 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10843a;

    public /* synthetic */ mw0(int i) {
        this.f10843a = i;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:81:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SecureRandom secureRandom;
        Provider provider = null;
        switch (this.f10843a) {
            case 0:
                return new Random();
            case 1:
                return Boolean.FALSE;
            case 2:
                e85 e85Var = new e85();
                e85Var.f4151a = 0;
                return e85Var;
            case 3:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("UTC"));
                gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
                simpleDateFormat.setCalendar(gregorianCalendar);
                return simpleDateFormat;
            case 4:
                return 0L;
            case 5:
                try {
                    return (Cipher) wg6.f18310b.f18315a.zza("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    a34.m140m(e);
                    return null;
                }
            case 6:
                try {
                    Cipher cipher = (Cipher) wg6.f18310b.f18315a.zza("AES/GCM-SIV/NoPadding");
                    if (et5.m3450c(cipher)) {
                        return cipher;
                    }
                    return null;
                } catch (GeneralSecurityException e2) {
                    a34.m140m(e2);
                    return null;
                }
            case 7:
                Provider providerM4202Q = gk5.m4202Q();
                if (providerM4202Q == null) {
                    provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider != null) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", providerM4202Q);
                    } catch (GeneralSecurityException unused) {
                        try {
                            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (Throwable unused2) {
                        }
                        if (provider != null) {
                            try {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                            } catch (GeneralSecurityException unused3) {
                                secureRandom = new SecureRandom();
                            }
                        } else {
                            secureRandom = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom.nextLong();
                return secureRandom;
            case 8:
                try {
                    return (Cipher) wg6.f18310b.f18315a.zza("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e3) {
                    a34.m140m(e3);
                    return null;
                }
            case 9:
                g36.m4039z(Thread.currentThread());
                lc6 lc6Var = new lc6();
                lc6Var.f9795a = false;
                lc6Var.f9796b = null;
                Thread threadCurrentThread = Thread.currentThread();
                WeakHashMap weakHashMap = fb6.f4935c;
                synchronized (weakHashMap) {
                    weakHashMap.put(threadCurrentThread, lc6Var);
                    break;
                }
                return lc6Var;
            case 10:
                return new Random();
            case 11:
                try {
                    return (Cipher) wg6.f18310b.f18315a.zza("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e4) {
                    a34.m140m(e4);
                    return null;
                }
            case 12:
                try {
                    return (Cipher) wg6.f18310b.f18315a.zza("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    a34.m140m(e5);
                    return null;
                }
            default:
                try {
                    return (Cipher) wg6.f18310b.f18315a.zza("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e6) {
                    a34.m140m(e6);
                    return null;
                }
        }
    }
}
