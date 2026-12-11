package p000;

import android.app.Notification;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hv2 {
    /* JADX INFO: renamed from: a */
    public static Notification.MessagingStyle m4723a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
        return messagingStyle.addMessage(message);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle m4724b(CharSequence charSequence) {
        return new Notification.MessagingStyle(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.MessagingStyle m4725c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
        return messagingStyle.setConversationTitle(charSequence);
    }
}
