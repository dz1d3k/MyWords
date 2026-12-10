package pl.widera.metalk;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import java.util.ArrayList;
import java.util.List;

/**
 * Tryb kiosku (Android Lock Task). Działa tylko, gdy MeTalk jest właścicielem urządzenia (Device Owner).
 *
 * Włączony kiosk:
 *  - MeTalk jest przypięty: nie działa przycisk Home ani „ostatnie aplikacje”, pasek powiadomień zablokowany;
 *    zostaje tylko menu przycisku zasilania (wyłącz / uruchom ponownie);
 *  - MeTalk jest ekranem głównym (launcherem), więc po restarcie telefonu startuje od razu;
 *  - bez ekranu blokady (jeśli telefon nie ma PIN-u) – po włączeniu ekranu od razu widać MeTalk;
 *  - wyjątek: systemowy wybór zdjęć (tryb edycji) może się otworzyć w kiosku.
 * Wyłączenie kiosku i zwolnienie telefonu są w aplikacji na ekranie logowania, za testem liczby
 * (tym samym co przy wylogowaniu). Po wyłączeniu wraca zwykły ekran główny telefonu.
 */
@CapacitorPlugin(name = "Kiosk")
public class KioskPlugin extends Plugin {

    private static final String PREFS = "metalk_kiosk";
    private static final String KEY_ENABLED = "enabled";

    /** Aplikacje systemowe, które mogą się otworzyć w kiosku (wybór zdjęcia w trybie edycji). */
    private static final String[] HELPERS = {
            "com.google.android.documentsui", "com.android.documentsui",
            "com.google.android.providers.media.module", "com.android.providers.media.module",
            "com.google.android.photopicker", "com.android.providers.media",
            "com.android.intentresolver", "android", // okno wyboru „otwórz za pomocą”
    };

    static boolean isOwner(Context c) {
        DevicePolicyManager dpm = c.getSystemService(DevicePolicyManager.class);
        return dpm != null && dpm.isDeviceOwnerApp(c.getPackageName());
    }

    static boolean isEnabled(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY_ENABLED, false);
    }

    private static void setEnabled(Context c, boolean on) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putBoolean(KEY_ENABLED, on).apply();
    }

    static boolean inLockTask(Context c) {
        ActivityManager am = c.getSystemService(ActivityManager.class);
        return am != null && am.getLockTaskModeState() != ActivityManager.LOCK_TASK_MODE_NONE;
    }

    /**
     * Wywoływane w MainActivity.onResume: jeśli kiosk ma być włączony, przypina MeTalk.
     * W kiosku działa tylko jedna kopia MeTalk – ta uruchomiona jako ekran główny (KioskHome).
     * Kopia otwarta z ikony przekazuje miejsce ekranowi głównemu i się zamyka, żeby przycisk Home
     * nie otwierał drugiego MeTalk (z czystym ekranem logowania).
     */
    static void applyIfEnabled(Activity a) {
        if (!isOwner(a) || !isEnabled(a)) return;
        if (!a.getComponentName().getClassName().endsWith(".KioskHome")) {
            try { if (inLockTask(a)) a.stopLockTask(); } catch (Exception ignored) { }
            Intent home = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
                    .setPackage(a.getPackageName()).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            a.startActivity(home);
            a.finish();
            return;
        }
        try { a.getSystemService(DevicePolicyManager.class).setKeyguardDisabled(admin(a), true); } catch (Exception ignored) { }
        if (inLockTask(a)) return;
        try { a.startLockTask(); } catch (Exception ignored) { /* np. aktywność nie na wierzchu */ }
    }

    private static ComponentName admin(Context c) { return new ComponentName(c, AdminReceiver.class); }

    private static ComponentName homeAlias(Context c) {
        return new ComponentName(c.getPackageName(), c.getPackageName() + ".KioskHome");
    }

    /** Ustawienia systemowe kiosku: dozwolone aplikacje, funkcje, MeTalk jako ekran główny. */
    private static void configure(Context c, boolean on) {
        DevicePolicyManager dpm = c.getSystemService(DevicePolicyManager.class);
        ComponentName adm = admin(c);
        PackageManager pm = c.getPackageManager();
        if (on) {
            List<String> pkgs = new ArrayList<>();
            pkgs.add(c.getPackageName());
            for (String h : HELPERS) pkgs.add(h);
            dpm.setLockTaskPackages(adm, pkgs.toArray(new String[0]));
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                dpm.setLockTaskFeatures(adm, DevicePolicyManager.LOCK_TASK_FEATURE_GLOBAL_ACTIONS);
            }
            pm.setComponentEnabledSetting(homeAlias(c), PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                    PackageManager.DONT_KILL_APP);
            IntentFilter home = new IntentFilter(Intent.ACTION_MAIN);
            home.addCategory(Intent.CATEGORY_HOME);
            home.addCategory(Intent.CATEGORY_DEFAULT);
            dpm.addPersistentPreferredActivity(adm, home, homeAlias(c));
            // Bez ekranu blokady „przesuń, aby odblokować” (działa tylko, gdy telefon nie ma PIN-u/hasła).
            try { dpm.setKeyguardDisabled(adm, true); } catch (Exception ignored) { }
        } else {
            try { dpm.setKeyguardDisabled(adm, false); } catch (Exception ignored) { }
            dpm.clearPackagePersistentPreferredActivities(adm, c.getPackageName());
            pm.setComponentEnabledSetting(homeAlias(c), PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP);
            dpm.setLockTaskPackages(adm, new String[0]);
        }
    }

    @PluginMethod
    public void status(PluginCall call) {
        JSObject r = new JSObject();
        r.put("owner", isOwner(getContext()));
        r.put("enabled", isEnabled(getContext()));
        r.put("locked", inLockTask(getContext()));
        call.resolve(r);
    }

    @PluginMethod
    public void enable(PluginCall call) {
        if (!isOwner(getContext())) { call.reject("MeTalk nie jest właścicielem urządzenia.", "NOT_OWNER"); return; }
        try {
            configure(getContext(), true);
            setEnabled(getContext(), true);
            getActivity().runOnUiThread(() -> {
                call.resolve();
                applyIfEnabled(getActivity());
            });
        } catch (Exception e) {
            call.reject("Nie udało się włączyć kiosku.", "KIOSK", e);
        }
    }

    @PluginMethod
    public void disable(PluginCall call) {
        if (!isOwner(getContext())) { call.reject("MeTalk nie jest właścicielem urządzenia.", "NOT_OWNER"); return; }
        setEnabled(getContext(), false);
        getActivity().runOnUiThread(() -> {
            try { getActivity().stopLockTask(); } catch (Exception ignored) { }
            try {
                call.resolve();
                configure(getContext(), false);
            } catch (Exception e) {
                call.reject("Nie udało się wyłączyć kiosku.", "KIOSK", e);
            }
        });
    }

    /** Wyłącza kiosk i oddaje telefon: MeTalk przestaje być właścicielem urządzenia (zwykły telefon). */
    @PluginMethod
    @SuppressWarnings("deprecation")
    public void release(PluginCall call) {
        if (!isOwner(getContext())) { call.resolve(); return; }
        setEnabled(getContext(), false);
        getActivity().runOnUiThread(() -> {
            try { getActivity().stopLockTask(); } catch (Exception ignored) { }
            try {
                call.resolve();
                configure(getContext(), false);
                getContext().getSystemService(DevicePolicyManager.class).clearDeviceOwnerApp(getContext().getPackageName());
            } catch (Exception e) {
                call.reject("Nie udało się zwolnić telefonu.", "KIOSK", e);
            }
        });
    }
}
