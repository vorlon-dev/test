package p000;

import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j54 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f8192a = 0;

    static {
        Object objM1370i;
        Object objM1370i2;
        Exception exc = new Exception();
        String simpleName = i15.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM1370i = Result.m12273constructorimpl(AbstractC2620on.class.getCanonicalName());
        } catch (Throwable th) {
            objM1370i = ba0.m1370i(th);
        }
        if (Result.m12276exceptionOrNullimpl(objM1370i) != null) {
            objM1370i = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM1370i2 = Result.m12273constructorimpl(j54.class.getCanonicalName());
        } catch (Throwable th2) {
            objM1370i2 = ba0.m1370i(th2);
        }
        if (Result.m12276exceptionOrNullimpl(objM1370i2) != null) {
            objM1370i2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
