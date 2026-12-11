package p000;

import androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wv0 {

    /* JADX INFO: renamed from: a */
    public static final wv0 f18561a = new wv0();

    private wv0() {
    }

    /* JADX INFO: renamed from: a */
    public static String m11094a(String str) {
        List listM8001v1 = o74.m8001v1(str, new String[]{ServerSentEventKt.COLON}, 0, 6);
        Object obj = null;
        if (listM8001v1.size() < 4 || !nz1.m7903b(listM8001v1.get(0), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || !nz1.m7903b(listM8001v1.get(2), "android")) {
            return null;
        }
        Object obj2 = listM8001v1.get(1);
        String str2 = (String) obj2;
        if (str2.length() > 0) {
            for (int i = 0; i < str2.length(); i++) {
                if (Character.isDigit(str2.charAt(i))) {
                }
            }
            obj = obj2;
        }
        return (String) obj;
    }

    /* JADX INFO: renamed from: b */
    public static void m11095b(Task task, String str) {
        try {
            Tasks.await(task);
            qd2.m9189d("FCM legacy token obtained through OneSignal's FirebaseApp because " + str + '.');
        } catch (ExecutionException e) {
            e = e;
            String strM1371j = ba0.m1371j('.', "FCM legacy token registration through OneSignal's FirebaseApp failed after ", str);
            Exception exception = task.getException();
            if (exception != null) {
                e = exception;
            }
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, strM1371j, e);
        }
    }
}
