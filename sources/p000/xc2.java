package p000;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.PlaybackException;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xc2 implements hz5, py5, rp0 {

    /* JADX INFO: renamed from: c */
    public static final Object f18890c = new Object();

    /* JADX INFO: renamed from: d */
    public static volatile xc2 f18891d;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18892a;

    /* JADX INFO: renamed from: b */
    public int f18893b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0060 -> B:16:0x0061). Please report as a decompilation issue!!! */
    public xc2(String str) {
        ?? r0 = 3;
        r0 = 3;
        r0 = 3;
        ?? r1 = 3;
        this.f18892a = 3;
        try {
            List listM3553d = f55.m3549e().m3553d(str);
            if (listM3553d.size() == 1) {
                str = Integer.parseInt(str);
            } else if (listM3553d.size() >= 3) {
                str = Integer.parseInt((String) listM3553d.get(2)) + (Integer.parseInt((String) listM3553d.get(1)) * 1000) + (Integer.parseInt((String) listM3553d.get(0)) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
            } else {
                str = -1;
                r0 = r1;
            }
        } catch (IllegalArgumentException e) {
            boolean zIsLoggable = Log.isLoggable("LibraryVersionContainer", r0);
            r1 = zIsLoggable;
            if (zIsLoggable) {
                Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", str, e));
                r1 = "Version code parsing failed for: %s with exception %s.";
            }
        }
        this.f18893b = str;
    }

    /* JADX INFO: renamed from: h */
    public static xc2 m11246h() {
        xc2 xc2Var;
        synchronized (f18890c) {
            try {
                if (f18891d == null) {
                    f18891d = new xc2(3, 0);
                }
                xc2Var = f18891d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xc2Var;
    }

    /* JADX INFO: renamed from: j */
    public static String m11247j(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public static xc2 m11248l() throws Throwable {
        InputStream resourceAsStream;
        String str;
        r62 r62Var = r62.f14610c;
        r62Var.getClass();
        xd1 xd1Var = r62.f14609b;
        lh0.m7226i("firebase-auth", "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = r62Var.f14611a;
        if (concurrentHashMap.containsKey("firebase-auth")) {
            str = (String) concurrentHashMap.get("firebase-auth");
        } else {
            Properties properties = new Properties();
            InputStream inputStream = null;
            property = null;
            String property = null;
            inputStream = null;
            try {
                try {
                    resourceAsStream = r62.class.getResourceAsStream("/firebase-auth.properties");
                    try {
                        if (resourceAsStream != null) {
                            properties.load(resourceAsStream);
                            property = properties.getProperty("version", null);
                            StringBuilder sb = new StringBuilder(25 + String.valueOf(property).length());
                            sb.append("firebase-auth version is ");
                            sb.append(property);
                            String string = sb.toString();
                            if (Log.isLoggable(xd1Var.f18910a, 2)) {
                                String str2 = xd1Var.f18911b;
                                if (str2 != null) {
                                    string = str2.concat(string);
                                }
                                Log.v("LibraryVersion", string);
                            }
                        } else {
                            StringBuilder sb2 = new StringBuilder(56);
                            sb2.append("Failed to get app version for libraryName: firebase-auth");
                            String string2 = sb2.toString();
                            if (Log.isLoggable(xd1Var.f18910a, 5)) {
                                String str3 = xd1Var.f18911b;
                                if (str3 != null) {
                                    string2 = str3.concat(string2);
                                }
                                Log.w("LibraryVersion", string2);
                            }
                        }
                    } catch (IOException e) {
                        e = e;
                        inputStream = resourceAsStream;
                        StringBuilder sb3 = new StringBuilder(56);
                        sb3.append("Failed to get app version for libraryName: firebase-auth");
                        String string3 = sb3.toString();
                        if (Log.isLoggable(xd1Var.f18910a, 6)) {
                            String str4 = xd1Var.f18911b;
                            if (str4 != null) {
                                string3 = str4.concat(string3);
                            }
                            Log.e("LibraryVersion", string3, e);
                        }
                        resourceAsStream = inputStream;
                        property = null;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = resourceAsStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                }
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                }
                if (property == null) {
                    if (Log.isLoggable(xd1Var.f18910a, 3)) {
                        String str5 = xd1Var.f18911b;
                        Log.d("LibraryVersion", str5 != null ? str5.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used") : ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                    }
                    str = "UNKNOWN";
                } else {
                    str = property;
                }
                concurrentHashMap.put("firebase-auth", str);
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (TextUtils.isEmpty(str) || str.equals("UNKNOWN")) {
            str = "-1";
        }
        return new xc2(str);
    }

    @Override // p000.rp0
    /* JADX INFO: renamed from: a */
    public int mo1597a(Context context, String str, boolean z) {
        return 0;
    }

    @Override // p000.py5
    /* JADX INFO: renamed from: b */
    public byte[] mo9013b(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr2.length < i) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        if (bArr.length != this.f18893b) {
            nl5.m7797e("invalid key size");
            return null;
        }
        SecretKeySpec secretKeySpecM9651c = rs5.m9651c(bArr);
        int i2 = i + 12;
        if (bArr2.length < i + 28) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArr2, i, 12);
        Cipher cipherM9650b = rs5.m9650b();
        cipherM9650b.init(2, secretKeySpecM9651c, algorithmParameterSpecM9649a);
        return cipherM9650b.doFinal(bArr2, i2, (bArr2.length - i) - 12);
    }

    /* JADX INFO: renamed from: c */
    public void m11249c(String str, String str2) {
        if (this.f18893b <= 3) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m11250d(String str, String str2) {
        if (this.f18893b <= 6) {
            Log.e(str, str2);
        }
    }

    @Override // p000.hz5
    /* JADX INFO: renamed from: e */
    public byte[] mo3435e(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != this.f18893b) {
            throw new InvalidAlgorithmParameterException(n32.m7629e(bArr.length, "Unexpected key length: "));
        }
        if (!vc4.m10650c(2)) {
            nl5.m7797e("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return null;
        }
        SecretKeySpec secretKeySpecM9651c = rs5.m9651c(bArr);
        if (bArr2.length != 12) {
            nl5.m7797e("iv is wrong size");
            return null;
        }
        if (bArr3.length < i + 16) {
            nl5.m7797e("ciphertext too short");
            return null;
        }
        AlgorithmParameterSpec algorithmParameterSpecM9649a = rs5.m9649a(bArr2, 0, bArr2.length);
        Cipher cipherM9650b = rs5.m9650b();
        cipherM9650b.init(2, secretKeySpecM9651c, algorithmParameterSpecM9649a);
        if (bArr4.length != 0) {
            cipherM9650b.updateAAD(bArr4);
        }
        return cipherM9650b.doFinal(bArr3, i, bArr3.length - i);
    }

    /* JADX INFO: renamed from: f */
    public void m11251f(String str, String str2, Throwable th) {
        if (this.f18893b <= 6) {
            Log.e(str, str2, th);
        }
    }

    @Override // p000.rp0
    /* JADX INFO: renamed from: g */
    public int mo1602g(Context context, String str) {
        return this.f18893b;
    }

    /* JADX INFO: renamed from: i */
    public void m11252i(String str, String str2) {
        if (this.f18893b <= 4) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m11253k(String str, String str2) {
        if (this.f18893b <= 5) {
            Log.w(str, str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public String m11254m() {
        return n32.m7632h("X", Integer.toString(this.f18893b));
    }

    @Override // p000.hz5
    public int zza() {
        switch (this.f18892a) {
            case 4:
                break;
        }
        return this.f18893b;
    }

    @Override // p000.hz5
    public byte[] zzc() throws GeneralSecurityException {
        int i = this.f18893b;
        if (i == 16) {
            return yz5.f20171i;
        }
        if (i == 32) {
            return yz5.f20172j;
        }
        nl5.m7797e("Could not determine HPKE AEAD ID");
        return null;
    }

    public /* synthetic */ xc2(int i, int i2) {
        this.f18892a = i2;
        this.f18893b = i;
    }

    public xc2(gp5 gp5Var) throws GeneralSecurityException {
        this.f18892a = 5;
        if (gp5Var.f6064b == 12) {
            if (gp5Var.f6065c == 16) {
                if (gp5Var.f6066d == zm5.f20641y) {
                    this.f18893b = gp5Var.f6063a;
                    return;
                } else {
                    nl5.m7797e("invalid variant");
                    throw null;
                }
            }
            nl5.m7797e("invalid tag size");
            throw null;
        }
        nl5.m7797e("invalid IV size");
        throw null;
    }

    public xc2(int i) throws InvalidAlgorithmParameterException {
        this.f18892a = 4;
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(n32.m7629e(i, "Unsupported key length: "));
        }
        this.f18893b = i;
    }
}
