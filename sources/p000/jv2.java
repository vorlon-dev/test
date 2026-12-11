package p000;

import android.app.Notification;
import android.app.Person;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jv2 {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle m6601a(Person person) {
        return new Notification.MessagingStyle(person);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle m6602b(Notification.MessagingStyle messagingStyle, boolean z) {
        return messagingStyle.setGroupConversation(z);
    }
}
