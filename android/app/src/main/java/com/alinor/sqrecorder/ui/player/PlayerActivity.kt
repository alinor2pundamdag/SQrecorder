package com.alinor.sqrecorder.ui.player
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
/** Legacy package bridge; canonical player is com.alinor.sqrecorder.ui.PlayerActivity. */
class PlayerActivity:Activity(){
 override fun onCreate(state:Bundle?){super.onCreate(state);startActivity(Intent(this,com.alinor.sqrecorder.ui.PlayerActivity::class.java).putExtras(intent));finish()}
 companion object{fun intent(c:Context,path:String,name:String)=com.alinor.sqrecorder.ui.PlayerActivity.intent(c,path,name)}
}
