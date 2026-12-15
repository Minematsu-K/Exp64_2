
public class MusicPlayer {
	private static int volume;
	
	public static void setVolume(int newVolume) {
		if(newVolume<0 || 100<newVolume) {
			throw new IllegalArgumentException();
		}
		volume=newVolume;
	}
	
	public static void showVolume() {
		System.out.println("音量："+volume);
	}
}
