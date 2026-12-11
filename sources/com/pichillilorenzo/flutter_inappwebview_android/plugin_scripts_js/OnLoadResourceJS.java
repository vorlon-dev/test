package com.pichillilorenzo.flutter_inappwebview_android.plugin_scripts_js;

import com.pichillilorenzo.flutter_inappwebview_android.types.PluginScript;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserScriptInjectionTime;
import java.util.Set;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class OnLoadResourceJS {
    public static final String ON_LOAD_RESOURCE_JS_PLUGIN_SCRIPT_GROUP_NAME = "IN_APP_WEBVIEW_ON_LOAD_RESOURCE_JS_PLUGIN_SCRIPT";

    public static String FLAG_VARIABLE_FOR_ON_LOAD_RESOURCE_JS_SOURCE() {
        return yk3.m11641b("._useOnLoadResource", new StringBuilder());
    }

    public static PluginScript ON_LOAD_RESOURCE_JS_PLUGIN_SCRIPT(Set<String> set, boolean z) {
        return new PluginScript(ON_LOAD_RESOURCE_JS_PLUGIN_SCRIPT_GROUP_NAME, ON_LOAD_RESOURCE_JS_SOURCE(), UserScriptInjectionTime.AT_DOCUMENT_START, null, false, set, z);
    }

    public static String ON_LOAD_RESOURCE_JS_SOURCE() {
        StringBuilder sb = new StringBuilder("window.");
        sb.append(FLAG_VARIABLE_FOR_ON_LOAD_RESOURCE_JS_SOURCE());
        sb.append(" = true;(function() {   var observer = new PerformanceObserver(function(list) {       list.getEntries().forEach(function(entry) {         if (");
        sb.append(FLAG_VARIABLE_FOR_ON_LOAD_RESOURCE_JS_SOURCE());
        sb.append(" == null || ");
        sb.append(FLAG_VARIABLE_FOR_ON_LOAD_RESOURCE_JS_SOURCE());
        sb.append(" == true) {           var resource = {             'url': entry.name,             'initiatorType': entry.initiatorType,             'startTime': entry.startTime,             'duration': entry.duration           };           window.");
        return yk3.m11641b(".callHandler('onLoadResource', resource);         }       });   });   observer.observe({entryTypes: ['resource']});})();", sb);
    }
}
