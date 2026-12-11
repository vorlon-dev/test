package io.flutter.plugins.firebase.firestore;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Collections;
import java.util.List;
import p000.p40;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterFirebaseFirestoreRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p40> getComponents() {
        return Collections.singletonList(ym4.m11693h(BuildConfig.LIBRARY_NAME, BuildConfig.LIBRARY_VERSION));
    }
}
