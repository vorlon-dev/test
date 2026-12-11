package io.flutter.plugins.firebase.core;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p000.e41;
import p000.z31;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterFirebasePluginRegistry {
    private static final Map<String, FlutterFirebasePlugin> registeredPlugins = new WeakHashMap();

    public static Task<Void> didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new z31(4, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public static Task<Map<String, Object>> getPluginConstantsForFirebaseApp(C0618a c0618a) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new e41(c0618a, taskCompletionSource, 1));
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$didReinitializeFirebaseCore$1(TaskCompletionSource taskCompletionSource) {
        HashMap map;
        try {
            Map<String, FlutterFirebasePlugin> map2 = registeredPlugins;
            synchronized (map2) {
                map = new HashMap(map2);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Tasks.await(((FlutterFirebasePlugin) ((Map.Entry) it.next()).getValue()).didReinitializeFirebaseCore());
            }
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(C0618a c0618a, TaskCompletionSource taskCompletionSource) {
        HashMap map;
        try {
            Map<String, FlutterFirebasePlugin> map2 = registeredPlugins;
            synchronized (map2) {
                map = new HashMap(map2);
            }
            HashMap map3 = new HashMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                map3.put((String) entry.getKey(), Tasks.await(((FlutterFirebasePlugin) entry.getValue()).getPluginConstantsForFirebaseApp(c0618a)));
            }
            taskCompletionSource.setResult(map3);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    public static void registerPlugin(String str, FlutterFirebasePlugin flutterFirebasePlugin) {
        Map<String, FlutterFirebasePlugin> map = registeredPlugins;
        synchronized (map) {
            map.put(str, flutterFirebasePlugin);
        }
    }
}
