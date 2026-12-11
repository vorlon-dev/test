package p000;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.common.AndroidUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: t8 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2825t8 {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f15934a;

    /* JADX INFO: renamed from: b */
    public final bb4 f15935b;

    /* JADX INFO: renamed from: c */
    public final bb4 f15936c;

    /* JADX INFO: renamed from: t8$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class b extends o52 implements l91 {
        public b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            AndroidUtils androidUtils = AndroidUtils.f3031a;
            Context context = C2825t8.this.f15934a;
            androidUtils.getClass();
            return AndroidUtils.m2594d(context, "gcm_defaultSenderId", null);
        }
    }

    /* JADX INFO: renamed from: t8$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class c extends o52 implements l91 {
        public c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            String strM9953b;
            String property;
            String str;
            boolean z;
            boolean z2;
            boolean z3;
            a aVar = C2825t8.Companion;
            C2825t8 c2825t8 = C2825t8.this;
            c2825t8.getClass();
            AndroidUtils androidUtils = AndroidUtils.f3031a;
            Context context = c2825t8.f15934a;
            androidUtils.getClass();
            String strM2594d = AndroidUtils.m2594d(context, "google_app_id", null);
            boolean z4 = !(strM2594d == null || o74.m7986g1(strM2594d));
            try {
                InputStream resourceAsStream = context.getClassLoader().getResourceAsStream("META-INF/com/android/build/gradle/app-metadata.properties");
                if (resourceAsStream != null) {
                    try {
                        strM9953b = oq4.m8569I(new BufferedReader(new InputStreamReader(resourceAsStream, C2542my.f10865b), 8192));
                        resourceAsStream.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC3062yw.m11776e(resourceAsStream, th);
                            throw th2;
                        }
                    }
                } else {
                    String str2 = context.getApplicationInfo().sourceDir;
                    if (str2 == null) {
                        strM9953b = null;
                    } else {
                        try {
                            strM9953b = C2825t8.m9953b(str2);
                        } catch (Exception unused) {
                            strM9953b = null;
                        }
                    }
                }
            } catch (Exception unused2) {
            }
            if (strM9953b != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(new StringReader(strM9953b));
                    property = properties.getProperty("androidGradlePluginVersion");
                    if (property == null || o74.m7986g1(property)) {
                        property = null;
                    }
                } catch (Exception unused3) {
                }
                str = property;
            } else {
                str = null;
            }
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                z = bundle != null && bundle.containsKey("firebase_messaging_installation_id_enabled") && bundle.getBoolean("firebase_messaging_installation_id_enabled");
            } catch (Throwable unused4) {
            }
            try {
                FirebaseMessaging.class.getMethod("register", null);
                z2 = true;
            } catch (Throwable unused5) {
                z2 = false;
            }
            try {
                ProviderInfo[] providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
                if (providerInfoArr != null) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        if (nz1.m7903b(providerInfo.name, "com.google.firebase.provider.FirebaseInitProvider")) {
                            z3 = true;
                        }
                    }
                    z3 = false;
                } else {
                    z3 = false;
                }
            } catch (Throwable unused6) {
            }
            return new ay0(z4, str, z, z2, false, z3, Integer.valueOf(context.getApplicationInfo().minSdkVersion), Integer.valueOf(context.getApplicationInfo().targetSdkVersion), null);
        }
    }

    public C2825t8(Context context) {
        context.getClass();
        this.f15934a = context;
        this.f15935b = new bb4(new b());
        this.f15936c = new bb4(new c());
    }

    /* JADX INFO: renamed from: b */
    public static String m9953b(String str) throws IOException {
        ZipFile zipFile = new ZipFile(str);
        try {
            ZipEntry entry = zipFile.getEntry("META-INF/com/android/build/gradle/app-metadata.properties");
            if (entry == null) {
                zipFile.close();
                return null;
            }
            InputStream inputStream = zipFile.getInputStream(entry);
            inputStream.getClass();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C2542my.f10865b), 8192);
            try {
                String strM8569I = oq4.m8569I(bufferedReader);
                bufferedReader.close();
                zipFile.close();
                return strM8569I;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3062yw.m11776e(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC3062yw.m11776e(zipFile, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final ay0 m9954a(String str) {
        ay0 ay0Var = (ay0) this.f15936c.getValue();
        boolean z = false;
        Boolean boolValueOf = null;
        try {
            Object obj = C0618a.f2639k;
            Object objInvoke = C0618a.class.getMethod("getApps", Context.class).invoke(null, this.f15934a);
            List list = objInvoke instanceof List ? (List) objInvoke : null;
            if (list != null) {
                Method method = C0618a.class.getMethod("getName", null);
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (nz1.m7903b(method.invoke(it.next(), null), "[DEFAULT]")) {
                            z = true;
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        boolean z2 = z;
        String str2 = (String) this.f15935b.getValue();
        if (str != null && !o74.m7986g1(str)) {
            boolValueOf = (str2 == null || o74.m7986g1(str2)) ? Boolean.FALSE : Boolean.valueOf(str2.equals(str));
        }
        return new ay0(ay0Var.f1190a, ay0Var.f1191b, ay0Var.f1192c, ay0Var.f1193d, z2, ay0Var.f1195f, ay0Var.f1196g, ay0Var.f1197h, boolValueOf);
    }

    /* JADX INFO: renamed from: t8$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }
}
