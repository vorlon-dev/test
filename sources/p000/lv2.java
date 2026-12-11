package p000;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv2 {
    /* JADX INFO: renamed from: a */
    public static Parcelable m7306a(Person person) {
        return person;
    }

    /* JADX INFO: renamed from: b */
    public static Notification.MessagingStyle.Message m7307b(CharSequence charSequence, long j, Person person) {
        return new Notification.MessagingStyle.Message(charSequence, j, person);
    }
}
