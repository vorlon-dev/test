package p000;

import ai.onnxruntime.TensorInfo;
import android.util.JsonReader;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib0 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7106a;

    public /* synthetic */ ib0(int i) {
        this.f7106a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7106a) {
            case 0:
                String name = ((File) obj).getName();
                name.getClass();
                if (name.equals("trigger-type-anomaly")) {
                    return 8;
                }
                return !name.equals("trigger-type-oom") ? 0 : 7;
            case 1:
                File file = (File) obj;
                try {
                    zc0 zc0Var = ad0.f204g;
                    String strM327f = ad0.m327f(file);
                    zc0Var.getClass();
                    try {
                        JsonReader jsonReader = new JsonReader(new StringReader(strM327f));
                        try {
                            C2875uj c2875ujM11946h = zc0.m11946h(jsonReader);
                            jsonReader.close();
                            return Optional.of(c2875ujM11946h);
                        } catch (Throwable th) {
                            try {
                                jsonReader.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IllegalStateException e) {
                        throw new IOException(e);
                    }
                } catch (IOException e2) {
                    Log.w("FirebaseCrashlytics", "Unable to read the Profiling Manager file ", e2);
                    return Optional.empty();
                }
            case 2:
                yt2 yt2Var = (yt2) obj;
                if (yt2Var instanceof wc4) {
                    return ((wc4) yt2Var).m6322D();
                }
                return yt2Var.m11747o("br") ? "\n" : "";
            case 3:
                return Collections.unmodifiableList((List) obj);
            case 4:
                return ((yt2) obj).mo10402u();
            case 5:
                i74 i74Var = (i74) obj;
                String strM6352k = j74.m6352k(i74Var.f7032a);
                i74Var.f7032a = null;
                return strM6352k;
            case 6:
                return new WeakHashMap();
            case 7:
                return new HashMap();
            default:
                return TensorInfo.lambda$toString$0((String) obj);
        }
    }
}
