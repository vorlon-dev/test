package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dv2 {
    /* JADX INFO: renamed from: a */
    public static Notification.CallStyle m3198a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
    }

    /* JADX INFO: renamed from: b */
    public static Notification.CallStyle m3199b(Person person, PendingIntent pendingIntent) {
        return Notification.CallStyle.forOngoingCall(person, pendingIntent);
    }

    /* JADX INFO: renamed from: c */
    public static Notification.CallStyle m3200c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
    }

    /* JADX INFO: renamed from: d */
    public static Notification.CallStyle m3201d(Notification.CallStyle callStyle, int i) {
        return callStyle.setAnswerButtonColorHint(i);
    }

    /* JADX INFO: renamed from: e */
    public static Notification.CallStyle m3202e(Notification.CallStyle callStyle, int i) {
        return callStyle.setDeclineButtonColorHint(i);
    }

    /* JADX INFO: renamed from: f */
    public static Notification.CallStyle m3203f(Notification.CallStyle callStyle, boolean z) {
        return callStyle.setIsVideo(z);
    }

    /* JADX INFO: renamed from: g */
    public static Notification.CallStyle m3204g(Notification.CallStyle callStyle, Icon icon) {
        return callStyle.setVerificationIcon(icon);
    }

    /* JADX INFO: renamed from: h */
    public static Notification.CallStyle m3205h(Notification.CallStyle callStyle, CharSequence charSequence) {
        return callStyle.setVerificationText(charSequence);
    }
}
