package hu.horton100.abc;

import android.app.ActivityManager;
import android.content.Context;

import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Gyerekzár és szülői ellenőrzés.
 *  - pin / unpin : az app kitűzése (Android képernyő-rögzítés), így a gyerek nem lép ki és nem vált appot
 *  - auth        : a telefon saját zárolása (ujjlenyomat, arc, PIN, minta) a szülő azonosításához
 *  - status      : ki van-e tűzve az app, és van-e használható képernyőzár
 */
@CapacitorPlugin(name = "KidLock")
public class KidLockPlugin extends Plugin {

    private static final int AUTHENTICATORS =
            BiometricManager.Authenticators.BIOMETRIC_WEAK
                    | BiometricManager.Authenticators.DEVICE_CREDENTIAL;

    @PluginMethod
    public void pin(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            try {
                getActivity().startLockTask();
                call.resolve();
            } catch (Exception e) {
                call.reject("A kitűzés nem sikerült: " + e.getMessage());
            }
        });
    }

    @PluginMethod
    public void unpin(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            try {
                getActivity().stopLockTask();
                call.resolve();
            } catch (Exception e) {
                call.reject("A kitűzés feloldása nem sikerült: " + e.getMessage());
            }
        });
    }

    @PluginMethod
    public void status(PluginCall call) {
        boolean pinned = false;
        ActivityManager am = (ActivityManager) getContext().getSystemService(Context.ACTIVITY_SERVICE);
        if (am != null) {
            pinned = am.getLockTaskModeState() != ActivityManager.LOCK_TASK_MODE_NONE;
        }
        JSObject result = new JSObject();
        result.put("pinned", pinned);
        result.put("canAuth", canAuthenticate());
        call.resolve(result);
    }

    @PluginMethod
    public void auth(PluginCall call) {
        if (!canAuthenticate()) {
            JSObject result = new JSObject();
            result.put("ok", false);
            result.put("reason", "unavailable");
            call.resolve(result);
            return;
        }
        final String title = call.getString("title", "Szülői ellenőrzés");
        final String subtitle = call.getString("subtitle", "Ujjlenyomat, arc vagy a telefon PIN-kódja");
        getActivity().runOnUiThread(() -> {
            BiometricPrompt prompt = new BiometricPrompt(
                    getActivity(),
                    ContextCompat.getMainExecutor(getContext()),
                    new BiometricPrompt.AuthenticationCallback() {
                        @Override
                        public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authResult) {
                            JSObject result = new JSObject();
                            result.put("ok", true);
                            call.resolve(result);
                        }

                        @Override
                        public void onAuthenticationError(int errorCode, CharSequence errString) {
                            JSObject result = new JSObject();
                            result.put("ok", false);
                            result.put("reason", String.valueOf(errString));
                            call.resolve(result);
                        }
                    });
            BiometricPrompt.PromptInfo info = new BiometricPrompt.PromptInfo.Builder()
                    .setTitle(title)
                    .setSubtitle(subtitle)
                    .setAllowedAuthenticators(AUTHENTICATORS)
                    .build();
            prompt.authenticate(info);
        });
    }

    private boolean canAuthenticate() {
        return BiometricManager.from(getContext()).canAuthenticate(AUTHENTICATORS)
                == BiometricManager.BIOMETRIC_SUCCESS;
    }
}
