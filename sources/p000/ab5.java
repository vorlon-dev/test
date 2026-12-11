package p000;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface ab5 {

    /* JADX INFO: renamed from: m */
    public static final zc2 f190m = new zc2("FirebaseAuth", "GetAuthDomainTaskResponseHandler");

    /* JADX INFO: renamed from: a */
    void mo312a(Status status);

    /* JADX INFO: renamed from: b */
    Uri.Builder mo313b(Intent intent, String str, String str2);

    /* JADX INFO: renamed from: c */
    HttpURLConnection mo314c(URL url);

    /* JADX INFO: renamed from: d */
    void mo315d(Uri uri, String str, uh3 uh3Var);

    Context zza();

    String zza(String str);
}
