package com.alinor.sqrecorder.ui
import android.app.Activity
import android.content.Intent
import android.os.Bundle
/** Compatibility entry point; canonical settings fragment/view-model live in ui.settings. */
class SettingsActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);startActivity(Intent(this,com.alinor.sqrecorder.ui.settings.SettingsActivity::class.java));finish()}
}