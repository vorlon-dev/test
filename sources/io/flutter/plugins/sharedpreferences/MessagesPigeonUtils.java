package io.flutter.plugins.sharedpreferences;

import android.util.Log;
import java.util.List;
import p000.i10;
import p000.jd1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class MessagesPigeonUtils {
    public static final MessagesPigeonUtils INSTANCE = new MessagesPigeonUtils();

    private MessagesPigeonUtils() {
    }

    public final List<Object> wrapError(Throwable th) {
        th.getClass();
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            return i10.m4763p0(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        return i10.m4763p0(th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    public final List<Object> wrapResult(Object obj) {
        return jd1.m6413S(obj);
    }
}
