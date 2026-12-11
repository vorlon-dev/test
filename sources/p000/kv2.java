package p000;

import android.app.Notification;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kv2 {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle.Message m6927a(CharSequence charSequence, long j, CharSequence charSequence2) {
        return new Notification.MessagingStyle.Message(charSequence, j, charSequence2);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle.Message m6928b(Notification.MessagingStyle.Message message, String str, Uri uri) {
        return message.setData(str, uri);
    }
}
