package p000;

import android.util.Base64;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.firebase.auth.internal.C0619a;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xq5 implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f19127a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IntegrityManager f19128b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0619a f19129c;

    public xq5(C0619a c0619a, String str, IntegrityManager integrityManager) {
        this.f19127a = str;
        this.f19128b = integrityManager;
        this.f19129c = c0619a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        if (task.isSuccessful()) {
            this.f19129c.f2688a = ((pe5) task.getResult()).f13391a;
            return this.f19128b.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(((pe5) task.getResult()).f13391a)).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.f19127a.getBytes(StandardCharsets.UTF_8)), 11))).build());
        }
        Log.e(CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Problem retrieving Play Integrity producer project:  " + task.getException().getMessage());
        return Tasks.forException(task.getException());
    }
}
