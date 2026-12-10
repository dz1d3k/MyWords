package pl.widera.metalk;

import android.app.admin.DeviceAdminReceiver;

/**
 * Odbiornik administratora urządzenia. Potrzebny, by MeTalk mógł zostać „właścicielem urządzenia”
 * (Device Owner) i włączać tryb kiosku (Lock Task). Ustawienie (jednorazowo, przez kabel, telefon bez kont):
 *   adb shell dpm set-device-owner pl.widera.metalk/.AdminReceiver
 */
public class AdminReceiver extends DeviceAdminReceiver {
}
