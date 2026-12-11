package io.flutter.plugins.firebase.firestore.utils;

import com.google.firebase.firestore.DocumentSnapshot;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ServerTimestampBehaviorConverter {
    public static DocumentSnapshot.ServerTimestampBehavior toServerTimestampBehavior(String str) {
        if (str == null) {
            return DocumentSnapshot.ServerTimestampBehavior.NONE;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1959779032) {
            if (iHashCode != -1273775369) {
                if (iHashCode == 3387192) {
                    str.equals("none");
                }
            } else if (str.equals("previous")) {
                return DocumentSnapshot.ServerTimestampBehavior.PREVIOUS;
            }
        } else if (str.equals("estimate")) {
            return DocumentSnapshot.ServerTimestampBehavior.ESTIMATE;
        }
        return DocumentSnapshot.ServerTimestampBehavior.NONE;
    }
}
