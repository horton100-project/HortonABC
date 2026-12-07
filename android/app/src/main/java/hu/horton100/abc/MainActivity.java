package hu.horton100.abc;

import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        // A saját gyerekzár / szülői ellenőrzés bővítmény regisztrálása
        registerPlugin(KidLockPlugin.class);
        super.onCreate(savedInstanceState);
        // A telefon rendszerszintű betűméret-beállítása ne nagyítsa/kicsinyítse az app szövegét:
        // különben az írott betűk lecsúsznak a vonalpárról. Az app betűi eleve nagyok,
        // és a képernyőmérethez igazodnak.
        if (getBridge() != null && getBridge().getWebView() != null) {
            getBridge().getWebView().getSettings().setTextZoom(100);
        }
    }
}
