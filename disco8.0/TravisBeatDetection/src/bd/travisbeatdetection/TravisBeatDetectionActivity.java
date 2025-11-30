package bd.travisbeatdetection;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Random;
//import java.io.File;
//import java.io.FileWriter;
//import java.io.BufferedWriter;
import java.io.OutputStreamWriter;

import org.puredata.android.io.PdAudio;
import org.puredata.android.service.PdPreferences;
import org.puredata.android.service.PdService;
import org.puredata.core.PdBase;
import org.puredata.core.utils.IoUtils;
import org.puredata.core.utils.PdDispatcher;
import org.puredata.core.utils.PdListener;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.PowerManager;
import android.preference.PreferenceManager;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.philips.lighting.hue.listener.PHLightListener;
import com.philips.lighting.hue.sdk.PHHueSDK;
import com.philips.lighting.model.PHBridge;
import com.philips.lighting.model.PHBridgeResource;
import com.philips.lighting.model.PHHueError;
import com.philips.lighting.model.PHLight;
import com.philips.lighting.model.PHLightState;

//import com.philips.lighting.quickstart.MyApplicationActivity;


public class TravisBeatDetectionActivity extends Activity implements SharedPreferences.OnSharedPreferenceChangeListener {

	private PHHueSDK phHueSDK;
    private static final int MAX_HUE=65535;   
	
	private static final String TAG = "Discoteque";
	private PowerManager.WakeLock mWakeLock;
	public TextView tv = null;
	private PdService pdService = null;
	private float tempo;
	Boolean waitingForGetTempo = false;
	Boolean mediaPlayerStopped = true;
	TravisAudioPlayback audioPlayback;
	//private BluetoothMidiService midiService = null;
	private Toast toast = null;
	
	//GUI listener methods
	public void buttonPressGetTempo(View v) {
		startAudio();
			waitingForGetTempo = Boolean.TRUE;
			PdBase.sendFloat("startAudio", 1);	
	}
	
	public void buttonPressStopSong(View v) {
		mediaPlayerStopped = Boolean.TRUE;
		PdAudio.stopAudio();
		Thread.currentThread();
		Thread.interrupted();
		cleanup();
		//finish();
						
	}
	
	private void toast(final String msg) {
		runOnUiThread(new Runnable() {
			@Override
			public void run() {
				if (toast == null) {
					toast = Toast.makeText(getApplicationContext(), "", Toast.LENGTH_SHORT);
				}
				toast.setText(TAG + ": " + msg);
				toast.show();
			}
		});
	}

	private void post(final String s) {
		runOnUiThread(new Runnable() {
			@Override
			public void run() {
		    tv.append(s + ((s.endsWith("\n")) ? "" : "\n"));
			}
		});
	}
	
	private final PdDispatcher myDispatcher = new PdDispatcher() {  
		  @Override  
		  public void print(String s) {  
		    Log.i("Pd print", s);  
		  }  
		};

		private final PdListener myListener = new PdListener() {  
	  @Override  
	  public void receiveMessage(String symbol, Object... args) {  
	    Log.i("receiveMessage symbol:", symbol);  
	    for (Object arg: args) {  
	      Log.i("receiveMessage atom:", arg.toString());  
	    }  
	  }
 
	    
	  @Override  
	  public void receiveList(final Object... args) {   
	      Log.i("receiveList atoms:", args[0].toString() + args[1].toString());  
	      
	      /*if(Float.valueOf(args[0].toString()) == -1.0) {
	    	  //play song
	    	  if(waitingForGetTempo.booleanValue()){
	    	  runOnUiThread(new Runnable() {
		  			@Override
		  			public void run() {
					try {
						Thread.sleep((long)(60/tempo * 1000 - 300));  //I deserve to be maimed for this.
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
		  			audioPlayback.playSong();
		  			tv.append("\nnow playing");
		  			mediaPlayerStopped = Boolean.FALSE;
		  			}
		  		});
	    	  waitingForGetTempo = false;
	    	  }
	    	  
	      }
	      else {*/
	      
	  	    runOnUiThread(new Runnable() {
	  			@Override
	  			public void run() {
	  			tempo = Float.valueOf(args[0].toString());
	  			//btw 75 & 150
	  			if(tempo < 70 || tempo == 70){
	  				tempo = tempo*2;
	  				}
	  			if(tempo > 70 && tempo < 90){
	  					int min = 50;
		  				int max = 60;
		  				int randVal =  min + (int) (Math.random() * ((1 + max) - min)); 	
		  				tempo = tempo + randVal;
	  				}
	  			if(tempo == 90 || (tempo > 90 && tempo < 110)){
  					int min = 10;
	  				int max = 20;
	  				int randVal =  min + (int) (Math.random() * ((1 + max) - min)); 	
	  				tempo = tempo + randVal;
  				}
	  			if(tempo > 155 || tempo == 155){
	  				int min = 10;
	  				int max = 20;
	  				int randVal =  min + (int) (Math.random() * ((1 + max) - min)); 	
	  				tempo = tempo - randVal;	  				
	  			}
	  			  			  			 	  	
	  			BPMLightsPlay(12);
	  			/*Intent returnIntent = new Intent();
	  			returnIntent.putExtra("result",tempo);
	  			setResult(RESULT_OK,returnIntent);	  */
	  			
	  			writeToFile(Float.toString(tempo));
	  			tv.setText("tempo: " + tempo + " real: " + args[0]);// args[0]*/
	  			//audioPlayback.chooseSongFromTempo(Float.valueOf(args[0].toString()));
	  			PdBase.sendFloat("startAudio", 0);
	  			//mediaPlayerStopped = Boolean.TRUE;
	  			
	  			BPMLightsPlay(tempo);
	  			}
	  		});
	     }
	  //}

	  
	  private void writeToFile(String data) {
		    try {
		        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(openFileOutput("bpmValue.txt", Context.MODE_PRIVATE));
		        outputStreamWriter.write(data);
		        outputStreamWriter.close();
		    }
		    catch (IOException e) {
		        Log.e("Exception", "File write failed: " + e.toString());
		    } 
		}
	  
	  
      /////////////////////////////////////////////////////////////////////////from MyApplicationActivity	  	 
	  
	  public void BPMLightsPlay(float _tempo) {
		  /*runOnUiThread(new Runnable() {
				@Override
		public void run() {	*/
		  PHBridge bridge = phHueSDK.getSelectedBridge();

	        List<PHLight> allLights = bridge.getResourceCache().getAllLights();
	        Random rand = new Random();
	        
	        //NB: fai lampeggi a seconda del numero di luci rilevate
	        try {
	            Thread.sleep(1000);                 
	        } catch(InterruptedException ex) {
	            Thread.currentThread().interrupt();
	        }
	        //TimeUnit.MILLISECONDS.sleep(1000);
	        
	        //regolare le luci secondo i BPM
	        
	        for (PHLight light : allLights) {
	            PHLightState lightState = new PHLightState();
	            lightState.setHue(rand.nextInt(MAX_HUE));
	            // To validate your lightstate is valid (before sending to the bridge) you can use:  
	            // String validState = lightState.validateState();
	            bridge.updateLightState(light, lightState, listener);
	            //  bridge.updateLightState(light, lightState);   // If no bridge response is required then use this simpler form.
	            }
			/*}
		  });*/
	    }
	    
		  // If you want to handle the response from the bridge, create a PHLightListener object.
	    PHLightListener listener = new PHLightListener() {	        
	        @Override
	        public void onSuccess() {  
	        }
	        
	        @Override
	        public void onStateUpdate(Map<String, String> arg0, List<PHHueError> arg1) {
	           Log.w(TAG, "Light has updated");
	        }
	        
	        @Override
	        public void onError(int arg0, String arg1) {}

	        @Override
	        public void onReceivingLightDetails(PHLight arg0) {}

	        @Override
	        public void onReceivingLights(List<PHBridgeResource> arg0) {}

	        @Override
	        public void onSearchComplete() {}
	    };
	    /////////////////////////////////////////////////////////////////////////from MyApplicationActivity	   
	  
	  
	  @Override public void receiveSymbol(String symbol) {  
	    Log.i("receiveSymbol", symbol);  
	  }  
	  
	  @Override public void receiveFloat(final float x) { 
	    Log.i("receiveFloat", String.valueOf(x));  
	  }  
	   
	  @Override public void receiveBang() {  
	    Log.i("receiveBang", "bang!");  
	  }  
	};

	private final ServiceConnection pdConnection = new ServiceConnection() {
		@Override
		public void onServiceConnected(ComponentName name, IBinder service) {
			pdService = ((PdService.PdBinder)service).getService();
			initPd();
		}

		@Override
		public void onServiceDisconnected(ComponentName name) {
			// this method will never be called
		}
	};

	
	 @Override //Questo metodo serve per iniziare il processing in automatico
	public void onWindowFocusChanged(boolean hasFocus) {
	    if(hasFocus){
	    	waitingForGetTempo = Boolean.TRUE;		
			PdBase.sendFloat("startAudio", 1);
	    }   
	} 
	
	
	
	@Override
	protected void onCreate(android.os.Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
		//this.mWakeLock = pm.newWakeLock(PowerManager.FULL_WAKE_LOCK, "My Tag");
        //this.mWakeLock.acquire();
		//mWakeLock = pm.newWakeLock(PowerManager.FLAG_KEEP_SCREEN_ON, "My Tag");//FULL_WAKE_LOCK
		//mWakeLock.acquire();
		PdPreferences.initPreferences(getApplicationContext());
		PreferenceManager.getDefaultSharedPreferences(getApplicationContext()).registerOnSharedPreferenceChangeListener(this);
		initGui();
		bindService(new Intent(this, PdService.class), pdConnection, BIND_AUTO_CREATE);	
		audioPlayback = new TravisAudioPlayback(this);
	};

	@Override
	protected void onDestroy() {
		System.exit(0);
		super.onDestroy();
		mWakeLock.release();
		cleanup();
	}

	@Override
	public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
		startAudio();
	}

	private void initGui() {
		setContentView(R.layout.main);
		tv = (TextView) findViewById(R.id.textview);
		tv.setMovementMethod(new ScrollingMovementMethod());
	}

	private void initPd() {
		Resources res = getResources();
		File patchFile = null;
		try {
			PdBase.setReceiver(myDispatcher);
			//make tempo the send I listen to
			myDispatcher.addListener("tempo", myListener);
			myDispatcher.addListener("testbang", myListener);
			PdBase.subscribe("android");
			File libDir = getFilesDir();
			try {
				IoUtils.extractZipResource(res.openRawResource(R.raw.externals), libDir, true);}
				catch (IOException e) {
					Log.e("Scene Player", e.toString());
				}
			PdBase.addToSearchPath(libDir.getAbsolutePath());
			InputStream in = res.openRawResource(R.raw.androidbeatdetection);
			patchFile = IoUtils.extractResource(in, "androidbeatdetection.pd", getCacheDir());
			PdBase.openPatch(patchFile);
			startAudio();
			//PdBase.sendFloat("startAudio", 0);
		} catch (IOException e) {
			Log.e(TAG, e.toString());
			finish();
		} finally {
			if (patchFile != null) patchFile.delete();
		}
	}

	private void startAudio() {
		String name = getResources().getString(R.string.app_name);
		try {
			pdService.initAudio(-1, -1, -1, -1);   // negative values will be replaced with defaults/preferences
			pdService.startAudio(new Intent(this, TravisBeatDetectionActivity.class), R.drawable.icon, name, "Return to " + name + ".");
		} catch (IOException e) {
			toast(e.toString());
		}
	}

	private void cleanup() {
		PdBase.release();
		try {
			unbindService(pdConnection);
		} catch (IllegalArgumentException e) {
			// already unbound
			pdService = null;
		}
		audioPlayback.stopSong();
	}

	@Override
	public void finish() {
		cleanup();
		super.finish();
	}

}