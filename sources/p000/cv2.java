package p000;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cv2 {
    /* JADX INFO: renamed from: a */
    public static Notification.Builder m2796a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    /* JADX INFO: renamed from: b */
    public static Parcelable m2797b(Person person) {
        return person;
    }
}
