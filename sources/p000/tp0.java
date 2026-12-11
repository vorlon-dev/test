package p000;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.extractor.p003ts.TsExtractor;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.ryanheise.just_audio.AudioPlayer;
import io.ktor.sse.ServerSentEventKt;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tp0 {

    /* JADX INFO: renamed from: e */
    public static Boolean f16313e = null;

    /* JADX INFO: renamed from: f */
    public static String f16314f = null;

    /* JADX INFO: renamed from: g */
    public static boolean f16315g = false;

    /* JADX INFO: renamed from: h */
    public static int f16316h = -1;

    /* JADX INFO: renamed from: i */
    public static Boolean f16317i;

    /* JADX INFO: renamed from: m */
    public static q36 f16321m;

    /* JADX INFO: renamed from: n */
    public static r46 f16322n;

    /* JADX INFO: renamed from: a */
    public final Context f16323a;

    /* JADX INFO: renamed from: j */
    public static final ThreadLocal f16318j = new ThreadLocal();

    /* JADX INFO: renamed from: k */
    public static final mw0 f16319k = new mw0(4);

    /* JADX INFO: renamed from: l */
    public static final bp5 f16320l = new bp5(5);

    /* JADX INFO: renamed from: b */
    public static final dp5 f16310b = new dp5(15);

    /* JADX INFO: renamed from: c */
    public static final dp5 f16311c = new dp5(21);

    /* JADX INFO: renamed from: d */
    public static final dp5 f16312d = new dp5(22);

    public tp0(Context context) {
        this.f16323a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m10091a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(str.length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (im4.m4992k(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + str.length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(str.length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023c A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x024d A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0263 A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x026c A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0274 A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x027e A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x028c  */
    /* JADX WARN: Code duplicated, block: B:136:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:137:0x0300  */
    /* JADX WARN: Code duplicated, block: B:140:0x0309  */
    /* JADX WARN: Code duplicated, block: B:145:0x031a A[Catch: all -> 0x00b8, TryCatch #11 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:32:0x00ed, B:120:0x0299, B:121:0x02a0, B:129:0x02af, B:131:0x02d7, B:133:0x02e6, B:143:0x0312, B:144:0x0319, B:124:0x02a3, B:125:0x02a4, B:126:0x02ab, B:145:0x031a, B:146:0x033a, B:147:0x033b, B:148:0x0388), top: B:169:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00c3 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #11 {all -> 0x00b8, blocks: (B:5:0x0042, B:9:0x00b1, B:16:0x00bd, B:19:0x00c3, B:32:0x00ed, B:120:0x0299, B:121:0x02a0, B:129:0x02af, B:131:0x02d7, B:133:0x02e6, B:143:0x0312, B:144:0x0319, B:124:0x02a3, B:125:0x02a4, B:126:0x02ab, B:145:0x031a, B:146:0x033a, B:147:0x033b, B:148:0x0388), top: B:169:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00db  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8 A[Catch: all -> 0x0288, TryCatch #4 {all -> 0x0288, blocks: (B:35:0x00f2, B:37:0x00f8, B:38:0x00fa), top: B:163:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TRY_ENTER, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0104 A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0139 A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TRY_ENTER, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ba A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c5 A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8 A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x020a A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0212 A[Catch: all -> 0x0174, qp0 -> 0x0179, RemoteException -> 0x017e, TRY_LEAVE, TryCatch #10 {RemoteException -> 0x017e, qp0 -> 0x0179, all -> 0x0174, blocks: (B:34:0x00f1, B:40:0x00fd, B:42:0x0104, B:43:0x0133, B:47:0x0139, B:49:0x0141, B:51:0x0145, B:52:0x0153, B:59:0x015e, B:67:0x0198, B:69:0x01a0, B:70:0x01a7, B:71:0x01ae, B:66:0x0183, B:74:0x01b1, B:75:0x01b2, B:76:0x01b9, B:77:0x01ba, B:78:0x01c1, B:81:0x01c4, B:82:0x01c5, B:84:0x01f8, B:86:0x020a, B:88:0x0212), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x022e A[Catch: all -> 0x0225, qp0 -> 0x0228, RemoteException -> 0x022b, TryCatch #11 {RemoteException -> 0x022b, qp0 -> 0x0228, all -> 0x0225, blocks: (B:90:0x0216, B:103:0x025d, B:105:0x0263, B:106:0x026c, B:107:0x0273, B:97:0x022e, B:98:0x0237, B:101:0x023c, B:102:0x024d, B:108:0x0274, B:109:0x027d, B:110:0x027e, B:111:0x0287, B:119:0x0298), top: B:168:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0238  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r30v0, types: [dp5] */
    /* JADX INFO: renamed from: c */
    public static tp0 m10092c(Context context, dp5 dp5Var, String str) throws qp0 {
        ?? r10;
        int i;
        tp0 tp0Var;
        Cursor cursor;
        int i2;
        Boolean bool;
        q36 q36VarM10097h;
        int i3;
        yn1 yn1VarM9029V;
        Object objM7943U;
        j06 j06Var;
        r46 r46Var;
        j06 j06Var2;
        boolean z;
        yn1 yn1VarM9449V;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new qp0("null application Context");
        }
        ThreadLocal threadLocal = f16318j;
        j06 j06Var3 = (j06) threadLocal.get();
        j06 j06Var4 = new j06();
        threadLocal.set(j06Var4);
        mw0 mw0Var = f16319k;
        Long l = (Long) mw0Var.get();
        long jLongValue = l.longValue();
        try {
            mw0Var.set(Long.valueOf(SystemClock.uptimeMillis()));
            sp0 sp0VarM3144a = dp5Var.m3144a(context, str, f16320l);
            String str2 = "DynamiteModule";
            int i4 = sp0VarM3144a.f15623a;
            int i5 = sp0VarM3144a.f15624b;
            StringBuilder sb = new StringBuilder(str.length() + 26 + String.valueOf(i4).length() + 19 + str.length() + 1 + String.valueOf(i5).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(ServerSentEventKt.COLON);
            sb.append(i4);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(ServerSentEventKt.COLON);
            sb.append(i5);
            Log.i("DynamiteModule", sb.toString());
            int i6 = sp0VarM3144a.f15625c;
            if (i6 != 0) {
                if (i6 != -1) {
                    if (i6 == 1 || sp0VarM3144a.f15624b != 0) {
                        if (i6 == -1) {
                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                            tp0 tp0Var2 = new tp0(applicationContext);
                            if (jLongValue == 0) {
                                mw0Var.remove();
                            } else {
                                mw0Var.set(l);
                            }
                            cursor2 = j06Var4.f8098a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(j06Var3);
                            return tp0Var2;
                        }
                        if (i6 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i6).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i6);
                            throw new qp0(sb2.toString());
                        }
                        try {
                            try {
                                i2 = sp0VarM3144a.f15624b;
                                try {
                                    try {
                                        try {
                                            synchronized (tp0.class) {
                                                try {
                                                    if (m10094e(context)) {
                                                        throw new qp0("Remote loading disabled");
                                                    }
                                                    bool = f16313e;
                                                    if (bool != null) {
                                                        throw new qp0("Failed to determine which loading route to use.");
                                                    }
                                                    if (bool.booleanValue()) {
                                                        StringBuilder sb3 = new StringBuilder(str.length() + 40 + String.valueOf(i2).length());
                                                        sb3.append("Selected remote version of ");
                                                        sb3.append(str);
                                                        sb3.append(", version >= ");
                                                        sb3.append(i2);
                                                        Log.i("DynamiteModule", sb3.toString());
                                                        synchronized (tp0.class) {
                                                            r46Var = f16322n;
                                                        }
                                                        if (r46Var != null) {
                                                            throw new qp0("DynamiteLoaderV2 was not cached.");
                                                        }
                                                        j06Var2 = (j06) threadLocal.get();
                                                        if (j06Var2 != null || j06Var2.f8098a == null) {
                                                            throw new qp0("No result cursor");
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = j06Var2.f8098a;
                                                        new o13(null);
                                                        synchronized (tp0.class) {
                                                            z = f16316h >= 2;
                                                        }
                                                        if (z) {
                                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                            yn1VarM9449V = r46Var.m9450W(new o13(applicationContext2), str, i2, new o13(cursor3));
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                            yn1VarM9449V = r46Var.m9449V(new o13(applicationContext2), str, i2, new o13(cursor3));
                                                        }
                                                        Context context2 = (Context) o13.m7943U(yn1VarM9449V);
                                                        if (context2 == null) {
                                                            throw new qp0("Failed to get module context");
                                                        }
                                                        tp0Var = new tp0(context2);
                                                    } else {
                                                        StringBuilder sb4 = new StringBuilder(str.length() + 40 + String.valueOf(i2).length());
                                                        sb4.append("Selected remote version of ");
                                                        sb4.append(str);
                                                        sb4.append(", version >= ");
                                                        sb4.append(i2);
                                                        Log.i("DynamiteModule", sb4.toString());
                                                        q36VarM10097h = m10097h(context);
                                                        if (q36VarM10097h != null) {
                                                            throw new qp0("Failed to create IDynamiteLoader.");
                                                        }
                                                        Parcel parcelM7043Q = q36VarM10097h.m7043Q(q36VarM10097h.m7045S(), 6);
                                                        i3 = parcelM7043Q.readInt();
                                                        parcelM7043Q.recycle();
                                                        if (i3 >= 3) {
                                                            j06Var = (j06) threadLocal.get();
                                                            if (j06Var != null) {
                                                                throw new qp0("No cached result cursor holder");
                                                            }
                                                            yn1VarM9029V = q36VarM10097h.m9032Y(new o13(context), str, i2, new o13(j06Var.f8098a));
                                                        } else if (i3 == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            yn1VarM9029V = q36VarM10097h.m9030W(new o13(context), str, i2);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            yn1VarM9029V = q36VarM10097h.m9029V(new o13(context), str, i2);
                                                        }
                                                        objM7943U = o13.m7943U(yn1VarM9029V);
                                                        if (objM7943U != null) {
                                                            throw new qp0("Failed to load remote module.");
                                                        }
                                                        tp0Var = new tp0((Context) objM7943U);
                                                    }
                                                    if (jLongValue == 0) {
                                                        f16319k.remove();
                                                    } else {
                                                        f16319k.set(l);
                                                    }
                                                    cursor = j06Var4.f8098a;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    f16318j.set(j06Var3);
                                                    return tp0Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (RemoteException e) {
                                        e = e;
                                        throw new qp0("Failed to load remote module.", e);
                                    } catch (qp0 e2) {
                                        throw e2;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        throw new qp0("Failed to load remote module.", th);
                                    }
                                } catch (RemoteException e3) {
                                    e = e3;
                                    throw new qp0("Failed to load remote module.", e);
                                } catch (qp0 e4) {
                                    throw e4;
                                } catch (Throwable th4) {
                                    th = th4;
                                    throw new qp0("Failed to load remote module.", th);
                                }
                            } catch (qp0 e5) {
                                e = e5;
                                r10 = str2;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i = sp0VarM3144a.f15623a;
                                if (i != 0 || dp5Var.m3144a(r10, str, new xc2(i, 6)).f15625c != -1) {
                                    throw new qp0("Remote load failed. No local fallback found.", e);
                                }
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                tp0Var = new tp0(applicationContext);
                            }
                        } catch (qp0 e6) {
                            e = e6;
                            r10 = context;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i = sp0VarM3144a.f15623a;
                            if (i != 0) {
                            }
                            throw new qp0("Remote load failed. No local fallback found.", e);
                        }
                    }
                } else if (sp0VarM3144a.f15623a != 0) {
                    i6 = -1;
                    if (i6 == 1) {
                    }
                    if (i6 == -1) {
                        Log.i("DynamiteModule", "Selected local version of ".concat(str));
                        tp0 tp0Var3 = new tp0(applicationContext);
                        if (jLongValue == 0) {
                            mw0Var.remove();
                        } else {
                            mw0Var.set(l);
                        }
                        cursor2 = j06Var4.f8098a;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(j06Var3);
                        return tp0Var3;
                    }
                    if (i6 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i6).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i6);
                        throw new qp0(sb7.toString());
                    }
                    i2 = sp0VarM3144a.f15624b;
                    synchronized (tp0.class) {
                        if (m10094e(context)) {
                            throw new qp0("Remote loading disabled");
                        }
                        bool = f16313e;
                        if (bool != null) {
                            throw new qp0("Failed to determine which loading route to use.");
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(str.length() + 40 + String.valueOf(i2).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i2);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (tp0.class) {
                                r46Var = f16322n;
                                if (r46Var != null) {
                                    throw new qp0("DynamiteLoaderV2 was not cached.");
                                }
                                j06Var2 = (j06) threadLocal.get();
                                if (j06Var2 != null) {
                                }
                                throw new qp0("No result cursor");
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(str.length() + 40 + String.valueOf(i2).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i2);
                        Log.i("DynamiteModule", sb9.toString());
                        q36VarM10097h = m10097h(context);
                        if (q36VarM10097h != null) {
                            throw new qp0("Failed to create IDynamiteLoader.");
                        }
                        Parcel parcelM7043Q2 = q36VarM10097h.m7043Q(q36VarM10097h.m7045S(), 6);
                        i3 = parcelM7043Q2.readInt();
                        parcelM7043Q2.recycle();
                        if (i3 >= 3) {
                            j06Var = (j06) threadLocal.get();
                            if (j06Var != null) {
                                throw new qp0("No cached result cursor holder");
                            }
                            yn1VarM9029V = q36VarM10097h.m9032Y(new o13(context), str, i2, new o13(j06Var.f8098a));
                        } else if (i3 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            yn1VarM9029V = q36VarM10097h.m9030W(new o13(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            yn1VarM9029V = q36VarM10097h.m9029V(new o13(context), str, i2);
                        }
                        objM7943U = o13.m7943U(yn1VarM9029V);
                        if (objM7943U != null) {
                            throw new qp0("Failed to load remote module.");
                        }
                        tp0Var = new tp0((Context) objM7943U);
                        if (jLongValue == 0) {
                            f16319k.remove();
                        } else {
                            f16319k.set(l);
                        }
                        cursor = j06Var4.f8098a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f16318j.set(j06Var3);
                        return tp0Var;
                    }
                }
            }
            int i7 = sp0VarM3144a.f15623a;
            int i8 = sp0VarM3144a.f15624b;
            StringBuilder sb10 = new StringBuilder(str.length() + 46 + String.valueOf(i7).length() + 23 + String.valueOf(i8).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i7);
            sb10.append(" and remote version is ");
            sb10.append(i8);
            sb10.append(".");
            throw new qp0(sb10.toString());
        } catch (Throwable th5) {
            if (jLongValue == 0) {
                f16319k.remove();
            } else {
                f16319k.set(l);
            }
            Cursor cursor4 = j06Var4.f8098a;
            if (cursor4 != null) {
                cursor4.close();
            }
            f16318j.set(j06Var3);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0191  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4 A[Catch: all -> 0x003b, TryCatch #12 {all -> 0x003b, blocks: (B:10:0x002b, B:12:0x0037, B:52:0x00bd, B:17:0x0040, B:19:0x0047, B:21:0x004d, B:26:0x0054, B:28:0x0058, B:31:0x0061, B:33:0x0069, B:36:0x0070, B:43:0x009c, B:44:0x00a4, B:39:0x0077, B:41:0x007d, B:42:0x008e, B:47:0x00a7, B:50:0x00aa, B:51:0x00b4, B:18:0x0043), top: B:150:0x002b, inners: #6 }] */
    /* JADX INFO: renamed from: d */
    public static int m10093d(Context context, String str, boolean z) {
        Throwable th;
        RemoteException remoteException;
        int i;
        Cursor cursor;
        try {
            synchronized (tp0.class) {
                Boolean bool = f16313e;
                boolean z2 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        m10096g(classLoader);
                                    } catch (qp0 unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!m10094e(context)) {
                                        return 0;
                                    }
                                    if (f16315g) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iM10095f = m10095f(context, str, z, true);
                                                String str2 = f16314f;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderM4198M = gk5.m4198M();
                                                    if (classLoaderM4198M == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            pp0.m8921b();
                                                            String str3 = f16314f;
                                                            lh0.m7228k(str3);
                                                            classLoaderM4198M = pp0.m8920a(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = f16314f;
                                                            lh0.m7228k(str4);
                                                            classLoaderM4198M = new kn5(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    m10096g(classLoaderM4198M);
                                                    declaredField.set(null, classLoaderM4198M);
                                                    f16313e = bool2;
                                                    return iM10095f;
                                                }
                                                return iM10095f;
                                            } catch (qp0 unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f16313e = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                        String string = e.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return m10095f(context, str, z, false);
                    } catch (qp0 e2) {
                        String message = e2.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                q36 q36VarM10097h = m10097h(context);
                try {
                    if (q36VarM10097h == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelM7043Q = q36VarM10097h.m7043Q(q36VarM10097h.m7045S(), 6);
                        int i2 = parcelM7043Q.readInt();
                        parcelM7043Q.recycle();
                        if (i2 >= 3) {
                            ThreadLocal threadLocal = f16318j;
                            j06 j06Var = (j06) threadLocal.get();
                            if (j06Var != null && (cursor = j06Var.f8098a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) o13.m7943U(q36VarM10097h.m9031X(new o13(context), str, z, ((Long) f16319k.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i = cursor3.getInt(0);
                                        if (i > 0) {
                                            j06 j06Var2 = (j06) threadLocal.get();
                                            if (j06Var2 == null || j06Var2.f8098a != null) {
                                                z2 = false;
                                            } else {
                                                j06Var2.f8098a = cursor3;
                                            }
                                            cursor2 = z2 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e3) {
                                    remoteException = e3;
                                    cursor2 = cursor3;
                                    String message2 = remoteException.getMessage();
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                    sb3.append("Failed to retrieve remote module version: ");
                                    sb3.append(message2);
                                    Log.w("DynamiteModule", sb3.toString());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i2 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            o13 o13Var = new o13(context);
                            Parcel parcelM7045S = q36VarM10097h.m7045S();
                            bm5.m1577b(parcelM7045S, o13Var);
                            parcelM7045S.writeString(str);
                            parcelM7045S.writeInt(z ? 1 : 0);
                            Parcel parcelM7043Q2 = q36VarM10097h.m7043Q(parcelM7045S, 5);
                            i = parcelM7043Q2.readInt();
                            parcelM7043Q2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            o13 o13Var2 = new o13(context);
                            Parcel parcelM7045S2 = q36VarM10097h.m7045S();
                            bm5.m1577b(parcelM7045S2, o13Var2);
                            parcelM7045S2.writeString(str);
                            parcelM7045S2.writeInt(z ? 1 : 0);
                            Parcel parcelM7043Q3 = q36VarM10097h.m7043Q(parcelM7045S2, 3);
                            i = parcelM7043Q3.readInt();
                            parcelM7043Q3.recycle();
                        }
                        return i;
                    } catch (RemoteException e4) {
                        remoteException = e4;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                lh0.m7228k(context);
                throw th5;
            } catch (Exception e5) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e5);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10094e(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f16317i)) {
            return true;
        }
        boolean z = false;
        if (f16317i == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", Build.VERSION.SDK_INT >= 29 ? 268435456 : 0);
            if (de1.f3609b.m3058c(context, AudioPlayer.ERROR_ABORT) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            f16317i = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & TsExtractor.TS_STREAM_TYPE_AC3) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f16315g = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x013a A[PHI: r3
  0x013a: PHI (r3v4 boolean) = (r3v3 boolean), (r3v6 boolean) binds: [B:58:0x00f1, B:83:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: f */
    public static int m10095f(Context context, String str, boolean z, boolean z2) throws Throwable {
        Exception exc;
        Throwable th;
        MatrixCursor matrixCursor;
        boolean z3;
        MatrixCursor matrixCursor2 = null;
        try {
            try {
                boolean z4 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f16319k.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z5 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr[i2] = null;
                                        } else if (type == 1) {
                                            objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (tp0.class) {
                                    try {
                                        f16314f = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f16316h = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z3 = matrixCursor.getInt(columnIndex2) != 0;
                                            f16315g = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                j06 j06Var = (j06) f16318j.get();
                                if (j06Var == null || j06Var.f8098a != null) {
                                    z4 = false;
                                } else {
                                    j06Var.f8098a = matrixCursor;
                                }
                                z5 = z3;
                                matrixCursor2 = z4 ? null : matrixCursor;
                            }
                            if (z2 && z5) {
                                throw new qp0("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor2 != null) {
                                matrixCursor2.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        exc = e;
                        if (exc instanceof qp0) {
                            throw exc;
                        }
                        String message = exc.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new qp0(sb.toString(), exc);
                    } catch (Throwable th6) {
                        th = th6;
                        matrixCursor2 = matrixCursor;
                        if (matrixCursor2 == null) {
                            throw th;
                        }
                        matrixCursor2.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new qp0("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m10096g(ClassLoader classLoader) throws qp0 {
        try {
            r46 r46Var = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                r46Var = iInterfaceQueryLocalInterface instanceof r46 ? (r46) iInterfaceQueryLocalInterface : new r46(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 3);
            }
            f16322n = r46Var;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new qp0("Failed to instantiate dynamite loader", e);
        }
    }

    /* JADX INFO: renamed from: h */
    public static q36 m10097h(Context context) {
        q36 q36Var;
        synchronized (tp0.class) {
            q36 q36Var2 = f16321m;
            if (q36Var2 != null) {
                return q36Var2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    q36Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    q36Var = iInterfaceQueryLocalInterface instanceof q36 ? (q36) iInterfaceQueryLocalInterface : new q36(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 3);
                }
                if (q36Var != null) {
                    f16321m = q36Var;
                    return q36Var;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final IBinder m10098b(String str) throws qp0 {
        try {
            return (IBinder) this.f16323a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new qp0("Failed to instantiate module class: ".concat(str), e);
        }
    }
}
