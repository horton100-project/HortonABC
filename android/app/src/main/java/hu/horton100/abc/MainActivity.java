package hu.horton100.abc;

import android.os.Bundle;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        // A saját gyerekzár / szülői ellenőrzés bővítmény regisztrálása
        registerPlugin(KidLockPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
