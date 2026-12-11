package io.flutter.embedding.engine.flags;

import android.content.Intent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface FlutterEngineFlagsProvider {
    List<String> getFlags(Intent intent);

    boolean isSoftwareRenderingEnabled(Intent intent);
}
