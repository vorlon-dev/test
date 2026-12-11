package com.google.firebase.firestore.util;

import android.util.Log;
import com.google.protobuf.MessageLite;
import p000.C0522cg;
import p000.ba0;
import p000.n32;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class Logger {
    private static Level logLevel = Level.WARN;

    /* JADX INFO: renamed from: com.google.firebase.firestore.util.Logger$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C08251 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$util$Logger$Level;

        static {
            int[] iArr = new int[Level.values().length];
            $SwitchMap$com$google$firebase$firestore$util$Logger$Level = iArr;
            try {
                iArr[Level.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$util$Logger$Level[Level.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$util$Logger$Level[Level.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum Level {
        DEBUG,
        WARN,
        NONE
    }

    public static void debug(String str, String str2, Object... objArr) {
        doLog(Level.DEBUG, str, str2, objArr);
    }

    private static void doLog(Level level, String str, String str2, Object... objArr) {
        if (level.ordinal() >= logLevel.ordinal()) {
            String strM7633i = n32.m7633i("(26.6.0) [", str, "]: ");
            if (objArr.length > 0) {
                for (int i = 0; i < objArr.length; i++) {
                    Object obj = objArr[i];
                    if (obj != null) {
                        if (obj instanceof MessageLite) {
                            int serializedSize = ((MessageLite) obj).getSerializedSize();
                            if (serializedSize > 131072) {
                                objArr[i] = vc4.m10664q("<", obj.getClass().getSimpleName(), " truncated for logging (Size: ", serializedSize >= 1048576 ? String.format("%.2f MB", Double.valueOf(((double) serializedSize) / 1048576.0d)) : String.format("%.1f KB", Double.valueOf(((double) serializedSize) / 1024.0d)), ")>");
                            }
                        } else if (obj instanceof String) {
                            String str3 = (String) obj;
                            if (str3.length() > 4096) {
                                objArr[i] = str3.substring(0, 4096).concat("... <String truncated>");
                            }
                        }
                    }
                }
            }
            if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            String strM1374m = ba0.m1374m(strM7633i, str2);
            int i2 = C08251.$SwitchMap$com$google$firebase$firestore$util$Logger$Level[level.ordinal()];
            if (i2 == 1) {
                Log.i("Firestore", strM1374m);
            } else if (i2 == 2) {
                Log.w("Firestore", strM1374m);
            } else {
                if (i2 != 3) {
                    return;
                }
                C0522cg.m1953m("Trying to log something on level NONE");
            }
        }
    }

    public static boolean isDebugEnabled() {
        return logLevel.ordinal() >= Level.DEBUG.ordinal();
    }

    public static void setLogLevel(Level level) {
        logLevel = level;
    }

    public static void warn(String str, String str2, Object... objArr) {
        doLog(Level.WARN, str, str2, objArr);
    }
}
